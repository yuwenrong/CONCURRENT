package com.concurren.concurrent;

import com.concurren.concurrent.demo.MyCallable;
import com.concurren.concurrent.demo.MyTaskCallables;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * @author ycd0075
 * @date 2023-04-23 11:21
 *
 * https://www.bbsmax.com/A/QW5YqDxq5m/
 *
 * Java线程池并发执行多个任务
 * 1 ExecutorCompletionService  一个一个提交
 *
 * 2 executeService.invokeAll 一次性提交
 *
 */
public class ExecutorTest {

    ExecutorService executor = new ThreadPoolExecutor(
            5,
            10,
            60,
            TimeUnit.MINUTES,
            new LinkedBlockingDeque<>(100),
            Executors.defaultThreadFactory(),
            new ThreadPoolExecutor.AbortPolicy());

    @Test
    public void testMutilTask() throws InterruptedException {

        List<MyTaskCallables> collection= new ArrayList<>();
        MyTaskCallables task1 = new MyTaskCallables();
        MyTaskCallables task2 = new MyTaskCallables();

        collection.add(task1);
        collection.add(task2);

        List<Future<String>> list = executor.invokeAll(collection, 3000L, TimeUnit.MILLISECONDS);

        list.forEach(it->{
            try {
                System.out.println(it.get(5, TimeUnit.SECONDS));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            } catch (TimeoutException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
