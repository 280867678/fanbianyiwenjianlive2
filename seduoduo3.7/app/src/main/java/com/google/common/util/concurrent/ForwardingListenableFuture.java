package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingListenableFuture<V> extends ForwardingFuture<V> implements ListenableFuture<V> {
    @Override // com.google.common.util.concurrent.ListenableFuture
    /* renamed from: a */
    public void mo16792a(Runnable runnable, Executor executor) {
        mo16793q().mo16792a(runnable, executor);
    }

    @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract ListenableFuture<? extends V> mo16793q();

    /* loaded from: classes2.dex */
    public static abstract class SimpleForwardingListenableFuture<V> extends ForwardingListenableFuture<V> {

        /* renamed from: a */
        public final ListenableFuture<V> f26552a;

        public SimpleForwardingListenableFuture(ListenableFuture<V> listenableFuture) {
            Preconditions.m19035a(listenableFuture);
            this.f26552a = listenableFuture;
        }

        @Override // com.google.common.util.concurrent.ForwardingListenableFuture, com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public final ListenableFuture<V> mo16793q() {
            return this.f26552a;
        }
    }
}
