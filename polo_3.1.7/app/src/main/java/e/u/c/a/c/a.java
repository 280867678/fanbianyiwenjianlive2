package e.u.c.a.c;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: UIThreadExecutor.java */
/* loaded from: classes2.dex */
public final class a implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final Handler f14147a = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f14147a.post(runnable);
    }
}
