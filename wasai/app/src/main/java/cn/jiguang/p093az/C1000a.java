package cn.jiguang.p093az;

import android.util.Log;
import cn.jiguang.p095ba.C1021f;

/* renamed from: cn.jiguang.az.a */
/* loaded from: classes.dex */
public class C1000a {
    /* renamed from: a */
    public static void m20550a(String str, String str2, boolean z, int i, String str3, Throwable th) {
        try {
            if (!C1021f.m20443d() && i < 5) {
                return;
            }
            if ((C1021f.m20444c() || !z || i >= 6) && m20551a(i)) {
                switch (i) {
                    case 2:
                        Log.v("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        break;
                    case 3:
                        Log.d("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        break;
                    case 4:
                        Log.i("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        break;
                    case 5:
                        Log.w("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        break;
                    case 6:
                        Log.e("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        break;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static boolean m20551a(int i) {
        return i >= 2;
    }
}
