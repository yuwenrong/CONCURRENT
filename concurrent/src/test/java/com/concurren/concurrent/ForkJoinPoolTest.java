package com.concurren.concurrent;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.RecursiveTask;

/**
 * @author ycd0075
 * @date 2023-04-21 15:59
 * https://blog.csdn.net/tianzhonghaoqing/article/details/116465479
 * <p>
 * https://www.cnblogs.com/fox2said/p/14669509.html
 * <p>
 * https://juejin.cn/post/6881092364530614280
 */
public class ForkJoinPoolTest {

    class ForkJoin extends RecursiveTask<Integer> {
        private final Integer VALUE = 10; //最大区间值
        private int begin; //开始值
        private int end; //结束值
        private int result; //返回值

        ForkJoin(int begin, int end) { //构造器
            this.begin = begin;
            this.end = end;
        }

        @Override
        protected Integer compute() {//重写RecursiveTask 的方法

            if (end - begin <= VALUE) { //如果起止值间隔小于等于最大区间则开始处理。
                for (int i = begin; i <= end; i++) {
                    result += i;
                }
            } else {//否则继续拆分处理
                ForkJoin join1 = new ForkJoin(begin, ((end - begin) / 2) + begin);
                ForkJoin join2 = new ForkJoin(((end - begin) / 2) + begin + 1, end);
                join1.fork();
                join2.fork();
                result = join1.join() + join2.join(); //将最终结果合并 返回
            }
            return result;
        }
    }


    @Test
    public void test() throws ExecutionException, InterruptedException {

        ForkJoin join = new ForkJoin(1, 1000);
        ForkJoinPool pool = new ForkJoinPool();
        ForkJoinTask<Integer> submit = pool.submit(join);
        System.out.println(submit.get());
        pool.shutdown();
    }
}
