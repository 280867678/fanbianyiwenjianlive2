package com.download.library;

import android.os.AsyncTask;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: com.download.library.v */
/* loaded from: classes.dex */
public class ExecutorC4044v implements Executor {

    /* renamed from: a */
    static final Executor f15140a = AsyncTask.THREAD_POOL_EXECUTOR;

    /* renamed from: b */
    final ArrayDeque<Runnable> f15141b = new ArrayDeque<>();

    /* renamed from: c */
    Runnable f15142c;

    /* renamed from: com.download.library.v$a */
    /* loaded from: classes.dex */
    class RunnableC4045a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Runnable f15143a;

        RunnableC4045a(Runnable runnable) {
            this.f15143a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f15143a.run();
            } finally {
                ExecutorC4044v.this.m12698a();
            }
        }
    }

    /* renamed from: a */
    protected synchronized void m12698a() {
        Runnable poll = this.f15141b.poll();
        this.f15142c = poll;
        if (poll != null) {
            f15140a.execute(poll);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f15141b.offer(new RunnableC4045a(runnable));
        if (this.f15142c == null) {
            m12698a();
        }
    }
}
