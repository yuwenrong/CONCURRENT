package com.concurren.concurrent;

import java.util.concurrent.*;

/**
 * @author ycd0075
 * @date 2023-03-24 14:07
 *
 *
 * 默认情况下，创建完线程池后并不会立即创建线程, 而是等到有任务提交时才会创建线程来进行处理。（除非调用prestartCoreThread或prestartAllCoreThreads方法）
 * 当线程数小于核心线程数时，每提交一个任务就创建一个线程来执行，即使当前有线程处于空闲状态，直到当前线程数达到核心线程数。
 * 当前线程数达到核心线程数时，如果这个时候还提交任务，这些任务会被放到工作队列里，等到线程处理完了手头的任务后，会来工作队列中取任务处理。
 * 当前线程数达到核心线程数并且工作队列也满了，如果这个时候还提交任务，则会继续创建线程来处理，直到线程数达到最大线程数。
 * 当前线程数达到最大线程数并且队列也满了，如果这个时候还提交任务，则会触发饱和策略。
 * 如果某个线程的控线时间超过了keepAliveTime，那么将被标记为可回收的，并且当前线程池的当前大小超过了核心线程数时，这个线程将被终止。
 *
 *
 *
 *
 *
 * 工作队列
 * 如果新请求的到达速率超过了线程池的处理速率，那么新到来的请求将累积起来。在线程池中，这些请求会在一个由Executor管理的Runnable队列中等待，
 * 而不会像线程那样去竞争CPU资源。常见的工作队列有以下几种，前三种用的最多。
 *
 * ArrayBlockingQueue：列表形式的工作队列，必须要有初始队列大小，有界队列，先进先出。
 * LinkedBlockingQueue：链表形式的工作队列，可以选择设置初始队列大小，有界/无界队列，先进先出。
 * SynchronousQueue：SynchronousQueue不是一个真正的队列，而是一种在线程之间移交的机制。要将一个元素放入SynchronousQueue中, 必须有另一个线程正
 * 在等待接受这个元素. 如果没有线程等待，并且线程池的当前大小小于最大值，那么ThreadPoolExecutor将创建 一个线程,
 * 否则根据饱和策略，这个任务将被拒绝。使用直接移交将更高效，因为任务会直接移交 给执行它的线程，而不是被首先放在队列中, 然后由工作者线程从队列中提取任务.
 * 只有当线程池是无解的或者可以拒绝任务时，SynchronousQueue才有实际价值.
 * PriorityBlockingQueue：优先级队列，有界队列，根据优先级来安排任务，任务的优先级是通过自然顺序或Comparator（如果任务实现了Comparator）来定义的。
 * DelayedWorkQueue：延迟的工作队列，无界队列。
 *
 *
 *
 *
 * 饱和策略（拒绝策略）
 * 当有界队列被填满后，饱和策略开始发挥作用。ThreadPoolExecutor的饱和策略可以通过调用setRejectedExecutionHandler来修改。（如果某个任务被提交到
 * 一个已被关闭的Executor时，也会用到饱和策略）。饱和策略有以下四种，一般使用默认的AbortPolicy。
 *
 * AbortPolicy：中止策略。默认的饱和策略，抛出未检查的RejectedExecutionException。调用者可以捕获这个异常，然后根据需求编写自己的处理代码。
 * DiscardPolicy：抛弃策略。当新提交的任务无法保存到队列中等待执行时，该策略会悄悄抛弃该任务。
 * DiscardOldestPolicy：抛弃最旧的策略。当新提交的任务无法保存到队列中等待执行时，则会抛弃下一个将被执行的任务，然后尝试重新提交新的任务。（如果工作队列是
 * 一个优先队列，那么“抛弃最旧的”策略将导致抛弃优先级最高的任务，因此最好不要将“抛弃最旧的”策略和优先级队列放在一起使用）。
 * CallerRunsPolicy：调用者运行策略。该策略实现了一种调节机制，该策略既不会抛弃任务，也不会抛出异常，而是将某些任务回退到调用者（调用线程池执行任务的主线程），
 * 从而降低新任务的流程。它不会在线程池的某个线程中执行新提交的任务，而是在一个调用了execute
 * 的线程中执行该任务。当线程池的所有线程都被占用，并且工作队列被填满后，下一个任务会在调用execute时在主线程中执行（调用线程池执行任务的主线程）。由于执行任务需要
 * 一定时间，因此主线程至少在一段时间内不能提交任务，从而使得工作者线程有时间来处理完正在执行的任务。在这期间，主线程不会调用accept，因此到达的请求将被保存在
 * TCP层的队列中。如果持续过载，那么TCP
 * 层将最终发现它的请求队列被填满，因此同样会开始抛弃请求。当服务器过载后，这种过载情况会逐渐向外蔓延开来——从线程池到工作队列到应用程序再到TCP层，最终达到客户端，
 * 导致服务器在高负载下实现一种平缓的性能降低
 *
 *
 * 线程工厂
 * 每当线程池需要创建一个线程时，都是通过线程工厂方法来完成的。在ThreadFactory中只定义了一个方法newThread，每当线程池需要创建一个新线程时都会调用这个方法。
 * Executors提供的线程工厂有两种，一般使用默认的，当然如果有特殊需求，也可以自己定制。
 *
 * DefaultThreadFactory：默认线程工厂，创建一个新的、非守护的线程，并且不包含特殊的配置信息。
 * PrivilegedThreadFactory：通过这种方式创建出来的线程，将与创建privilegedThreadFactory的线程拥有相同的访问权限、 AccessControlContext、
 * ContextClassLoader。如果不使用privilegedThreadFactory，
 * 线程池创建的线程将从在需要新线程时调用execute或submit的客户程序中继承访问权限。
 * 自定义线程工厂：可以自己实现ThreadFactory接口来定制自己的线程工厂方法。
 */
public class PoolTest {


    public void test_pool_1(){
        Executor executor = new ThreadPoolExecutor(
                5,
                10,
                60,
                TimeUnit.MINUTES,
                new LinkedBlockingDeque<>(100),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy());

    }
}
