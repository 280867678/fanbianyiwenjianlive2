package defpackage;

import android.os.Handler;
import android.os.Looper;

/* renamed from: t8  reason: default package */
/* loaded from: classes.dex */
public class t8 extends Handler {
    private static volatile t8 a;

    private t8() {
        super(Looper.getMainLooper());
    }

    public static t8 a() {
        if (a == null) {
            synchronized (t8.class) {
                if (a == null) {
                    a = new t8();
                }
            }
        }
        return a;
    }
}
