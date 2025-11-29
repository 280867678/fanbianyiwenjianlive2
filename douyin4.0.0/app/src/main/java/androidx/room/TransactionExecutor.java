package androidx.room;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: androidx.room.s */
/* loaded from: classes.dex */
class TransactionExecutor implements Executor {

    /* renamed from: a */
    private final Executor f8324a;

    /* renamed from: b */
    private final ArrayDeque<Runnable> f8325b = new ArrayDeque<>();

    /* renamed from: c */
    private Runnable f8326c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TransactionExecutor(@NonNull Executor executor) {
        this.f8324a = executor;
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(final Runnable runnable) {
        this.f8325b.offer(new Runnable() { // from class: androidx.room.s.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } finally {
                    TransactionExecutor.this.m35857a();
                }
            }
        });
        if (this.f8326c == null) {
            m35857a();
        }
    }

    /* renamed from: a */
    synchronized void m35857a() {
        Runnable poll = this.f8325b.poll();
        this.f8326c = poll;
        if (poll != null) {
            this.f8324a.execute(this.f8326c);
        }
    }
}
