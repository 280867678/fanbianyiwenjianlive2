package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class Callables {

    /* renamed from: com.google.common.util.concurrent.Callables$1 */
    /* loaded from: classes2.dex */
    public final class CallableC38991 implements Callable<T> {

        /* renamed from: a */
        public final /* synthetic */ Object f26493a;

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Object] */
        @Override // java.util.concurrent.Callable
        public T call() {
            return this.f26493a;
        }
    }

    /* renamed from: com.google.common.util.concurrent.Callables$2 */
    /* loaded from: classes2.dex */
    public final class C39002 implements AsyncCallable<T> {

        /* renamed from: a */
        public final /* synthetic */ ListeningExecutorService f26494a;

        /* renamed from: b */
        public final /* synthetic */ Callable f26495b;

        @Override // com.google.common.util.concurrent.AsyncCallable
        public ListenableFuture<T> call() throws Exception {
            return this.f26494a.submit(this.f26495b);
        }
    }

    @GwtIncompatible
    /* renamed from: b */
    public static boolean m16839b(String str, Thread thread) {
        try {
            thread.setName(str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    @GwtIncompatible
    /* renamed from: a */
    public static <T> Callable<T> m16840a(final Callable<T> callable, final Supplier<String> supplier) {
        Preconditions.m19035a(supplier);
        Preconditions.m19035a(callable);
        return new Callable<T>() { // from class: com.google.common.util.concurrent.Callables.3
            /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Object] */
            @Override // java.util.concurrent.Callable
            public T call() throws Exception {
                Thread currentThread = Thread.currentThread();
                String name = currentThread.getName();
                boolean b = Callables.m16839b((String) Supplier.this.get(), currentThread);
                try {
                    return callable.call();
                } finally {
                    if (b) {
                        Callables.m16839b(name, currentThread);
                    }
                }
            }
        };
    }

    @GwtIncompatible
    /* renamed from: a */
    public static Runnable m16842a(final Runnable runnable, final Supplier<String> supplier) {
        Preconditions.m19035a(supplier);
        Preconditions.m19035a(runnable);
        return new Runnable() { // from class: com.google.common.util.concurrent.Callables.4
            @Override // java.lang.Runnable
            public void run() {
                Thread currentThread = Thread.currentThread();
                String name = currentThread.getName();
                boolean b = Callables.m16839b((String) Supplier.this.get(), currentThread);
                try {
                    runnable.run();
                } finally {
                    if (b) {
                        Callables.m16839b(name, currentThread);
                    }
                }
            }
        };
    }
}
