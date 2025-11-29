package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: SerialExecutor.java */
/* loaded from: classes.dex */
public class i implements Executor {
    private final Executor p0;
    private volatile Runnable r0;
    private final ArrayDeque<a> o0 = new ArrayDeque<>();
    private final Object q0 = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SerialExecutor.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {
        final i o0;
        final Runnable p0;

        a(@NonNull i iVar, @NonNull Runnable runnable) {
            this.o0 = iVar;
            this.p0 = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.p0.run();
            } finally {
                this.o0.c();
            }
        }
    }

    public i(@NonNull Executor executor) {
        this.p0 = executor;
    }

    @NonNull
    @VisibleForTesting
    public Executor a() {
        return this.p0;
    }

    public boolean b() {
        boolean z;
        synchronized (this.q0) {
            z = !this.o0.isEmpty();
        }
        return z;
    }

    void c() {
        synchronized (this.q0) {
            a poll = this.o0.poll();
            this.r0 = poll;
            if (poll != null) {
                this.p0.execute(this.r0);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        synchronized (this.q0) {
            this.o0.add(new a(this, runnable));
            if (this.r0 == null) {
                c();
            }
        }
    }
}
