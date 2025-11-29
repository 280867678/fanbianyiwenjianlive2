package p007b.p023c.p024a.p030e.p033c;

import android.os.Handler;
import android.os.Looper;

/* renamed from: b.c.a.e.c.a */
public class HandlerC0780a extends Handler {

    /* renamed from: a */
    public static volatile HandlerC0780a f616a;

    public HandlerC0780a() {
        super(Looper.getMainLooper());
    }

    /* renamed from: a */
    public static HandlerC0780a m702a() {
        if (f616a == null) {
            synchronized (HandlerC0780a.class) {
                if (f616a == null) {
                    f616a = new HandlerC0780a();
                }
            }
        }
        return f616a;
    }
}
