package androidx.work.impl.utils.t;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.i;
import java.util.concurrent.Executor;

/* compiled from: WorkManagerTaskExecutor.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b implements androidx.work.impl.utils.t.a {

    /* renamed from: a  reason: collision with root package name */
    private final i f2399a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f2400b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private final Executor f2401c = new a();

    /* compiled from: WorkManagerTaskExecutor.java */
    /* loaded from: classes.dex */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            b.this.a(runnable);
        }
    }

    public b(@NonNull Executor executor) {
        this.f2399a = new i(executor);
    }

    @Override // androidx.work.impl.utils.t.a
    public void a(Runnable runnable) {
        this.f2400b.post(runnable);
    }

    @Override // androidx.work.impl.utils.t.a
    public void b(Runnable runnable) {
        this.f2399a.execute(runnable);
    }

    @Override // androidx.work.impl.utils.t.a
    public Executor a() {
        return this.f2401c;
    }

    @Override // androidx.work.impl.utils.t.a
    @NonNull
    public i b() {
        return this.f2399a;
    }
}
