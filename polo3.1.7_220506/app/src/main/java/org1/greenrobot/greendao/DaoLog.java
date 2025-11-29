package org1.greenrobot.greendao;

import android.util.Log;

/* renamed from: h.a.b.d */
/* loaded from: classes2.dex */
public class DaoLog {
    /* renamed from: a */
    public static int m238a(String str) {
        return Log.d("greenDAO", str);
    }

    /* renamed from: b */
    public static int m236b(String str) {
        return Log.w("greenDAO", str);
    }

    /* renamed from: a */
    public static int m237a(String str, Throwable th) {
        return Log.e("greenDAO", str, th);
    }
}
