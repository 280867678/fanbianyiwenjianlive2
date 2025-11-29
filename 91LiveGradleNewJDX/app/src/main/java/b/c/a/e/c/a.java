package b.c.a.e.c;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes2.dex */
public class a extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public static volatile a f206a;

    public a() {
        super(Looper.getMainLooper());
    }

    public static a a() {
        if (f206a == null) {
            synchronized (a.class) {
                if (f206a == null) {
                    f206a = new a();
                }
            }
        }
        return f206a;
    }
}
