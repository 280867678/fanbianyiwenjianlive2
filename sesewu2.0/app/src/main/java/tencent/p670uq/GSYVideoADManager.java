package tencent.p670uq;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import tencent.p670uq.GSYVideoBaseManager;

/* renamed from: tencent.uq.a */
/* loaded from: classes.dex */
public class GSYVideoADManager extends GSYVideoBaseManager {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: p */
    public static GSYVideoADManager f21548p;

    public GSYVideoADManager() {
        this.f21550b = new GSYVideoBaseManager.HandlerC5658i(Looper.getMainLooper());
        this.f21551c = new Handler();
    }

    /* renamed from: b */
    public static synchronized GSYVideoADManager m3007b() {
        GSYVideoADManager aVar;
        synchronized (GSYVideoADManager.class) {
            if (f21548p == null) {
                f21548p = new GSYVideoADManager();
            }
            aVar = f21548p;
        }
        return aVar;
    }
}
