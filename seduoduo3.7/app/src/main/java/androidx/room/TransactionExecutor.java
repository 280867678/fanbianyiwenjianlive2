package androidx.room;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class TransactionExecutor implements Executor {

    /* renamed from: a */
    public final Executor f5722a;

    /* renamed from: b */
    public final ArrayDeque<Runnable> f5723b = new ArrayDeque<>();

    /* renamed from: c */
    public Runnable f5724c;

    public TransactionExecutor(@NonNull Executor executor) {
        this.f5722a = executor;
    }

    /* renamed from: a */
    public synchronized void m36832a() {
        Runnable poll = this.f5723b.poll();
        this.f5724c = poll;
        if (poll != null) {
            this.f5722a.execute(this.f5724c);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(final Runnable runnable) {
        this.f5723b.offer(new Runnable() { // from class: androidx.room.TransactionExecutor.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } finally {
                    TransactionExecutor.this.m36832a();
                }
            }
        });
        if (this.f5724c == null) {
            m36832a();
        }
    }
}
