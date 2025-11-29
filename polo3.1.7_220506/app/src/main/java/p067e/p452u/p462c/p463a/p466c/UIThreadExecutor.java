package p067e.p452u.p462c.p463a.p466c;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: e.u.c.a.c.a */
/* loaded from: classes2.dex */
public final class UIThreadExecutor implements Executor {

    /* renamed from: a */
    public final Handler f20408a = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f20408a.post(runnable);
    }
}
