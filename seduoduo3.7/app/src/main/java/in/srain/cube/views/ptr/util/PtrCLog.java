package in.srain.cube.views.ptr.util;

import android.util.Log;

/* loaded from: classes2.dex */
public class PtrCLog {

    /* renamed from: a */
    public static int f35502a;

    /* renamed from: a */
    public static void m5766a(String str, String str2) {
        if (f35502a <= 1) {
            Log.d(str, str2);
        }
    }

    /* renamed from: b */
    public static void m5763b(String str, String str2, Object... objArr) {
        if (f35502a <= 2) {
            if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            Log.i(str, str2);
        }
    }

    /* renamed from: c */
    public static void m5761c(String str, String str2, Object... objArr) {
        if (f35502a <= 0) {
            if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            Log.v(str, str2);
        }
    }

    /* renamed from: a */
    public static void m5765a(String str, String str2, Object... objArr) {
        if (f35502a <= 1) {
            if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            Log.d(str, str2);
        }
    }

    /* renamed from: b */
    public static void m5764b(String str, String str2) {
        if (f35502a <= 4) {
            Log.e(str, str2);
        }
    }

    /* renamed from: c */
    public static void m5762c(String str, String str2) {
        if (f35502a <= 2) {
            Log.i(str, str2);
        }
    }
}
