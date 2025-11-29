package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* loaded from: classes6.dex */
public abstract class ForwardingListeningExecutorService extends ForwardingExecutorService implements ListeningExecutorService {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.util.concurrent.ForwardingExecutorService, com.google.common.collect.ForwardingObject
    /* renamed from: delegate */
    public abstract ListeningExecutorService mo1315delegate();

    @Override // com.google.common.util.concurrent.ForwardingExecutorService, java.util.concurrent.ExecutorService
    /* renamed from: submit  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Future mo1312submit(Runnable runnable, Object obj) {
        return mo1312submit(runnable, (Runnable) obj);
    }

    protected ForwardingListeningExecutorService() {
    }

    @Override // com.google.common.util.concurrent.ForwardingExecutorService, java.util.concurrent.ExecutorService
    /* renamed from: submit */
    public <T> ListenableFuture<T> mo1313submit(Callable<T> callable) {
        return mo1315delegate().mo1290submit((Callable) callable);
    }

    @Override // com.google.common.util.concurrent.ForwardingExecutorService, java.util.concurrent.ExecutorService
    /* renamed from: submit */
    public ListenableFuture<?> mo1311submit(Runnable runnable) {
        return mo1315delegate().mo1288submit(runnable);
    }

    @Override // com.google.common.util.concurrent.ForwardingExecutorService, java.util.concurrent.ExecutorService
    /* renamed from: submit */
    public <T> ListenableFuture<T> mo1312submit(Runnable runnable, T t) {
        return mo1315delegate().mo1289submit(runnable, (Runnable) t);
    }
}
