package androidx.room;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: TransactionExecutor.java */
/* loaded from: classes.dex */
class z1 implements Executor {
    private final Executor o0;
    private final ArrayDeque<Runnable> p0 = new ArrayDeque<>();
    private Runnable q0;

    /* compiled from: TransactionExecutor.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ Runnable o0;

        a(Runnable runnable) {
            this.o0 = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.o0.run();
            } finally {
                z1.this.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z1(@NonNull Executor executor) {
        this.o0 = executor;
    }

    synchronized void a() {
        Runnable poll = this.p0.poll();
        this.q0 = poll;
        if (poll != null) {
            this.o0.execute(this.q0);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.p0.offer(new a(runnable));
        if (this.q0 == null) {
            a();
        }
    }
}
