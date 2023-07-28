package com.concurren.concurrent;

import cn.hutool.core.collection.CollUtil;
import com.concurren.concurrent.demo.TaskLoader;
import com.concurren.concurrent.demo.TaskLoaderImpl;
import org.apache.commons.collections4.CollectionUtils;
import org.assertj.core.util.Lists;
import org.junit.Test;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author ycd0075
 * @date 2023-07-28 17:14
 */
public class MutilThreadTest {

    ExecutorService executor = new ThreadPoolExecutor(
            5,
            10,
            60,
            TimeUnit.MINUTES,
            new LinkedBlockingDeque<>(100),
            Executors.defaultThreadFactory(),
            new ThreadPoolExecutor.AbortPolicy());


    public List<String> sendAsyncBatch(List<String> list, Executor executor, TaskLoader<String, String> loader) {

        List<String> resultList = Collections.synchronizedList(Lists.newArrayList());
        if (CollectionUtils.isNotEmpty(list)) {
            Executor finalExecutor = executor;
            // 将任务拆分分成每50个为一个任务
            CollUtil.split(list, 5)
                    .forEach(tempList -> {
                        CompletableFuture[] completableFutures = tempList.stream()
                                .map(p -> CompletableFuture.supplyAsync(() -> {
                                            try {
                                                return loader.load(p);
                                            } catch (InterruptedException e) {
                                                e.printStackTrace();
                                            }
                                            return null;
                                        }, finalExecutor).handle((result, throwable) -> {
                                            if (Objects.nonNull(throwable)) {
                                                //log.error("async error:{}", throwable.getMessage());
                                            } else if (Objects.nonNull(result)) {
                                                //log.info("async success:{}", result);
                                            } else {
                                                //log.error("async result is null");
                                            }
                                            return result;
                                        }).whenComplete((r, ex) -> {
                                            if (Objects.nonNull(r)) {
                                                resultList.add((String) r);
                                            }
                                        })
                                ).toArray(CompletableFuture[]::new);
                        CompletableFuture.allOf(completableFutures).join();
                    });
        }
        return resultList;
    }


    @Test
    public void testMutil() {
        TaskLoaderImpl impl = new TaskLoaderImpl();
        List<String> list = Stream.of("1", "2", "3", "4", "5", "6", "7", "8", "9").collect(Collectors.toList());
        System.out.println(sendAsyncBatch(list, executor, impl).size());
    }
}
