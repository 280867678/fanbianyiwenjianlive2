package tencent.p620t7;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import tencent.p496p7.HandlerC4299a;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.c0 */
/* loaded from: classes.dex */
public final class ExecutorC5408c0 implements Executor {

    /* renamed from: a */
    public final Handler f20524a = new HandlerC4299a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f20524a.post(runnable);
    }
}
