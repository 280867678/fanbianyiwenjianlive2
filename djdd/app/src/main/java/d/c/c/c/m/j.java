package d.c.c.c.m;

import android.util.Log;
import d.c.c.c.o;

/* compiled from: NpthLog.java */
/* loaded from: classes.dex */
public final class j {
    public static void a(String str) {
        if (o.e().d()) {
            Log.i("npth", str);
        }
    }

    public static void b(Throwable th) {
        if (o.e().d()) {
            Log.w("npth", "NPTH Catch Error", th);
        }
    }

    public static void a(Throwable th) {
        if (o.e().d()) {
            Log.e("npth", "NPTH Catch Error", th);
        }
    }
}
