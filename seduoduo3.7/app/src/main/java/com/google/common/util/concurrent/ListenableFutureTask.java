package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

@GwtIncompatible
/* loaded from: classes2.dex */
public class ListenableFutureTask<V> extends FutureTask<V> implements ListenableFuture<V> {

    /* renamed from: a */
    public final ExecutionList f26592a = new ExecutionList();

    public ListenableFutureTask(Callable<V> callable) {
        super(callable);
    }

    /* renamed from: a */
    public static <V> ListenableFutureTask<V> m16791a(Callable<V> callable) {
        return new ListenableFutureTask<>(callable);
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        this.f26592a.m16817a();
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    /* renamed from: a */
    public void mo16792a(Runnable runnable, Executor executor) {
        this.f26592a.m16816a(runnable, executor);
    }
}
