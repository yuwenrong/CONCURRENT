package com.concurren.concurrent;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * @author ycd0075
 * @date 2023-07-06 14:12
 */
public class SortTaskTest {

    @Test
    public void testSortTask() throws ExecutionException, InterruptedException {


        List<String> rules = new ArrayList<>();

        CompletableFuture<String> queryFuture = CompletableFuture.supplyAsync(() -> {
            System.out.println("queryFuture");
            return "queryFuture";
        });

        CompletableFuture<String> queryFuture2 = CompletableFuture.supplyAsync(() -> {
            System.out.println("queryFuture2");
            return "queryFuture2";
        });

        List<CompletableFuture> futures = Arrays.asList(queryFuture,queryFuture2);

        CompletableFuture<Void> allFuture = CompletableFuture.allOf(futures.toArray(new CompletableFuture[futures.size()]))

                .whenComplete((t,v)->{

                    rules.add("rule");
                });


        allFuture.get();

        System.out.println(rules);
    }
}
