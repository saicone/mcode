package com.saicone.mcode.module.task;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.TimeUnit;

public class TaskExecutor implements com.saicone.delivery4j.util.TaskExecutor<Object> {

    public static final TaskExecutor INSTANCE = new TaskExecutor();

    @Override
    public @NotNull Object run(@NotNull Runnable command) {
        return Task.runAsync(command);
    }

    @Override
    public @NotNull Object runLater(@NotNull Runnable command, long delay, @NotNull TimeUnit unit) {
        return Task.laterAsync(command, delay, unit);
    }

    @Override
    public @NotNull Object runTimer(@NotNull Runnable command, long delay, long period, @NotNull TimeUnit unit) {
        return Task.timerAsync(command, delay, period, unit);
    }

    @Override
    public void cancel(@NotNull Object object) {
        Task.stop(object);
    }
}
