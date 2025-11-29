package cn.jpush.android.p149i;

import android.util.Log;
import cn.jpush.android.p146f.C1362c;

/* renamed from: cn.jpush.android.i.a */
/* loaded from: classes.dex */
public final class C1385a {
    /* renamed from: a */
    public static void m18316a(String str, String str2, int i, String str3) {
        try {
            if (C1362c.f6757d || i >= 5) {
                if (i >= 3) {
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
            }
        } catch (Throwable unused) {
        }
    }
}
