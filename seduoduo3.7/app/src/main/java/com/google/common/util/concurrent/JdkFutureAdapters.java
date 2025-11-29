package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public final class JdkFutureAdapters {

    /* loaded from: classes2.dex */
    private static class ListenableFutureAdapter<V> extends ForwardingFuture<V> implements ListenableFuture<V> {

        /* renamed from: a */
        public static final ThreadFactory f26586a = new ThreadFactoryBuilder().m16718a(true).m16720a("ListenableFutureAdapter-thread-%d").m16722a();

        /* renamed from: b */
        public static final Executor f26587b = Executors.newCachedThreadPool(f26586a);

        /* renamed from: c */
        public final Executor f26588c;

        /* renamed from: d */
        public final ExecutionList f26589d;

        /* renamed from: e */
        public final AtomicBoolean f26590e;

        /* renamed from: f */
        public final Future<V> f26591f;

        @Override // com.google.common.util.concurrent.ListenableFuture
        /* renamed from: a */
        public void mo16792a(Runnable runnable, Executor executor) {
            this.f26589d.m16816a(runnable, executor);
            if (!this.f26590e.compareAndSet(false, true)) {
                return;
            }
            if (this.f26591f.isDone()) {
                this.f26589d.m16817a();
            } else {
                this.f26588c.execute(new Runnable() { // from class: com.google.common.util.concurrent.JdkFutureAdapters.ListenableFutureAdapter.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Uninterruptibles.m16704a(ListenableFutureAdapter.this.f26591f);
                        } catch (Throwable unused) {
                        }
                        ListenableFutureAdapter.this.f26589d.m16817a();
                    }
                });
            }
        }

        @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Future<V> mo16793q() {
            return this.f26591f;
        }
    }
}
