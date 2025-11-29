package com.download.library;

import android.os.AsyncTask;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: com.download.library.v */
/* loaded from: classes.dex */
public class ExecutorC4117v implements Executor {

    /* renamed from: a */
    static final Executor f15313a = AsyncTask.THREAD_POOL_EXECUTOR;

    /* renamed from: b */
    final ArrayDeque<Runnable> f15314b = new ArrayDeque<>();

    /* renamed from: c */
    Runnable f15315c;

    /* renamed from: com.download.library.v$a */
    /* loaded from: classes.dex */
    class RunnableC4118a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Runnable f15316a;

        RunnableC4118a(Runnable runnable) {
            this.f15316a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f15316a.run();
            } finally {
                ExecutorC4117v.this.m13609a();
            }
        }
    }

    /* renamed from: a */
    protected synchronized void m13609a() {
        Runnable poll = this.f15314b.poll();
        this.f15315c = poll;
        if (poll != null) {
            f15313a.execute(poll);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f15314b.offer(new RunnableC4118a(runnable));
        if (this.f15315c == null) {
            m13609a();
        }
    }
}
