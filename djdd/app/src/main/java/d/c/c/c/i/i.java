package d.c.c.c.i;

import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: NpthHandlerThread.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private static volatile HandlerThread f7621a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile Handler f7622b;

    /* renamed from: c  reason: collision with root package name */
    private static volatile Handler f7623c;

    public static HandlerThread a() {
        if (f7621a == null) {
            synchronized (i.class) {
                if (f7621a == null) {
                    f7621a = new HandlerThread("default_npth_thread");
                    f7621a.start();
                    f7622b = new Handler(f7621a.getLooper());
                }
            }
        }
        return f7621a;
    }

    public static Handler b() {
        if (f7622b == null) {
            a();
        }
        return f7622b;
    }
}
