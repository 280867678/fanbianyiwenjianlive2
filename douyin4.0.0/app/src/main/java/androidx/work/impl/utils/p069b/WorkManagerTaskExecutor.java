package androidx.work.impl.utils.p069b;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.SerialExecutor;
import java.util.concurrent.Executor;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.b.b */
/* loaded from: classes.dex */
public class WorkManagerTaskExecutor implements AbstractC1391a {

    /* renamed from: a */
    private final SerialExecutor f9959a;

    /* renamed from: b */
    private final Handler f9960b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    private final Executor f9961c = new Executor() { // from class: androidx.work.impl.utils.b.b.1
        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            WorkManagerTaskExecutor.this.mo34480a(runnable);
        }
    };

    public WorkManagerTaskExecutor(@NonNull Executor executor) {
        this.f9959a = new SerialExecutor(executor);
    }

    @Override // androidx.work.impl.utils.p069b.AbstractC1391a
    /* renamed from: a */
    public void mo34480a(Runnable runnable) {
        this.f9960b.post(runnable);
    }

    @Override // androidx.work.impl.utils.p069b.AbstractC1391a
    /* renamed from: a */
    public Executor mo34481a() {
        return this.f9961c;
    }

    @Override // androidx.work.impl.utils.p069b.AbstractC1391a
    /* renamed from: b */
    public void mo34478b(Runnable runnable) {
        this.f9959a.execute(runnable);
    }

    @Override // androidx.work.impl.utils.p069b.AbstractC1391a
    @NonNull
    /* renamed from: b */
    public SerialExecutor mo34479b() {
        return this.f9959a;
    }
}
