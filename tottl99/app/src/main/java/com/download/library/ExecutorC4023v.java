package com.download.library;

import android.os.AsyncTask;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: com.download.library.v */
/* loaded from: classes.dex */
public class ExecutorC4023v implements Executor {

    /* renamed from: a */
    static final Executor f15129a = AsyncTask.THREAD_POOL_EXECUTOR;

    /* renamed from: b */
    final ArrayDeque<Runnable> f15130b = new ArrayDeque<>();

    /* renamed from: c */
    Runnable f15131c;

    /* renamed from: com.download.library.v$a */
    /* loaded from: classes.dex */
    class RunnableC4024a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Runnable f15132a;

        RunnableC4024a(Runnable runnable) {
            this.f15132a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f15132a.run();
            } finally {
                ExecutorC4023v.this.mo14377a();
            }
        }
    }

    /* renamed from: a */
    protected synchronized void mo14377a() {
        Runnable poll = this.f15130b.poll();
        this.f15131c = poll;
        if (poll != null) {
            f15129a.execute(poll);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f15130b.offer(new RunnableC4024a(runnable));
        if (this.f15131c == null) {
            mo14377a();
        }
    }
}
