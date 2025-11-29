package h.a.b;

import android.util.Log;

/* compiled from: DaoLog.java */
/* loaded from: classes2.dex */
public class d {
    public static int a(String str) {
        return Log.d("greenDAO", str);
    }

    public static int b(String str) {
        return Log.w("greenDAO", str);
    }

    public static int a(String str, Throwable th) {
        return Log.e("greenDAO", str, th);
    }
}
