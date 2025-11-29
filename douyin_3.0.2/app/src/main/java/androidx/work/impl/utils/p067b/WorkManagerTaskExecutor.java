package androidx.work.impl.utils.p067b;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.b.b */
/* loaded from: classes.dex */
public class WorkManagerTaskExecutor implements AbstractC1201a {

    /* renamed from: a */
    volatile Thread f8480a;

    /* renamed from: b */
    private final Handler f8481b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    private final Executor f8482c = new Executor() { // from class: androidx.work.impl.utils.b.b.1
        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            WorkManagerTaskExecutor.this.mo30569a(runnable);
        }
    };

    /* renamed from: d */
    private final ThreadFactory f8483d = new ThreadFactory() { // from class: androidx.work.impl.utils.b.b.2

        /* renamed from: b */
        private int f8487b = 0;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName("WorkManager-WorkManagerTaskExecutor-thread-" + this.f8487b);
            this.f8487b = this.f8487b + 1;
            WorkManagerTaskExecutor.this.f8480a = newThread;
            return newThread;
        }
    };

    /* renamed from: e */
    private final ExecutorService f8484e = Executors.newSingleThreadExecutor(this.f8483d);

    @Override // androidx.work.impl.utils.p067b.AbstractC1201a
    /* renamed from: a */
    public void mo30569a(Runnable runnable) {
        this.f8481b.post(runnable);
    }

    @Override // androidx.work.impl.utils.p067b.AbstractC1201a
    /* renamed from: a */
    public Executor mo30570a() {
        return this.f8482c;
    }

    @Override // androidx.work.impl.utils.p067b.AbstractC1201a
    /* renamed from: b */
    public void mo30567b(Runnable runnable) {
        this.f8484e.execute(runnable);
    }

    @Override // androidx.work.impl.utils.p067b.AbstractC1201a
    /* renamed from: c */
    public Executor mo30566c() {
        return this.f8484e;
    }

    @Override // androidx.work.impl.utils.p067b.AbstractC1201a
    @NonNull
    /* renamed from: b */
    public Thread mo30568b() {
        return this.f8480a;
    }
}
