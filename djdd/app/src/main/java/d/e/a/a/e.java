package d.e.a.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* compiled from: ThreadMessageHandler.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private HandlerThread f7784a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f7785b;

    public e() {
        this.f7784a = null;
        this.f7785b = null;
        this.f7784a = new HandlerThread("core.ThreadMessageHandler");
        this.f7784a.start();
        this.f7785b = new Handler(this.f7784a.getLooper());
    }

    public Handler a() {
        return this.f7785b;
    }

    public e(Looper looper) {
        this.f7784a = null;
        this.f7785b = null;
        this.f7785b = new Handler(looper);
    }
}
