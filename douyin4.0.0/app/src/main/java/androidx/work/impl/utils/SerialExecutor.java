package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: androidx.work.impl.utils.i */
/* loaded from: classes.dex */
public class SerialExecutor implements Executor {

    /* renamed from: b */
    private final Executor f9984b;

    /* renamed from: d */
    private volatile Runnable f9986d;

    /* renamed from: a */
    private final ArrayDeque<RunnableC1397a> f9983a = new ArrayDeque<>();

    /* renamed from: c */
    private final Object f9985c = new Object();

    public SerialExecutor(@NonNull Executor executor) {
        this.f9984b = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        synchronized (this.f9985c) {
            this.f9983a.add(new RunnableC1397a(this, runnable));
            if (this.f9986d == null) {
                m34457a();
            }
        }
    }

    /* renamed from: a */
    void m34457a() {
        synchronized (this.f9985c) {
            RunnableC1397a poll = this.f9983a.poll();
            this.f9986d = poll;
            if (poll != null) {
                this.f9984b.execute(this.f9986d);
            }
        }
    }

    /* renamed from: b */
    public boolean m34456b() {
        boolean z;
        synchronized (this.f9985c) {
            z = !this.f9983a.isEmpty();
        }
        return z;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: c */
    public Executor m34455c() {
        return this.f9984b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SerialExecutor.java */
    /* renamed from: androidx.work.impl.utils.i$a */
    /* loaded from: classes.dex */
    public static class RunnableC1397a implements Runnable {

        /* renamed from: a */
        final SerialExecutor f9987a;

        /* renamed from: b */
        final Runnable f9988b;

        RunnableC1397a(@NonNull SerialExecutor iVar, @NonNull Runnable runnable) {
            this.f9987a = iVar;
            this.f9988b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f9988b.run();
            } finally {
                this.f9987a.m34457a();
            }
        }
    }
}
