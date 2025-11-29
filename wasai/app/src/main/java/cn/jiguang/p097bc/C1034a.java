package cn.jiguang.p097bc;

import android.util.Log;
import cn.jiguang.internal.JConstants;
import com.tencent.qcloud.core.http.HttpConstants;

/* renamed from: cn.jiguang.bc.a */
/* loaded from: classes.dex */
public class C1034a {
    /* renamed from: a */
    public static void m20356a(String str, String str2, boolean z, int i, String str3, Throwable th) {
        String str4;
        try {
            if (!JConstants.DEBUG_MODE && i < 5) {
                return;
            }
            if ((JConstants.INTERNAL_USE || !z || i >= 6) && m20357a(i)) {
                switch (i) {
                    case 2:
                        Log.v("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        str4 = HttpConstants.RequestMethod.TRACE;
                        break;
                    case 3:
                        Log.d("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        str4 = "DEBUG";
                        break;
                    case 4:
                        Log.i("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        str4 = "INFO";
                        break;
                    case 5:
                        Log.w("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        str4 = "WARN";
                        break;
                    case 6:
                        Log.e("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        str4 = "ERROR";
                        break;
                    default:
                        return;
                }
                C1035b.m20353a(str4, str2, str3, null);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static boolean m20357a(int i) {
        return i >= 2;
    }
}
