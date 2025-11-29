package tencent.p740x3;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: tencent.x3.l1 */
/* loaded from: classes.dex */
public final class C6483l1 {

    /* renamed from: a */
    public static boolean f24386a = false;

    /* renamed from: b */
    public static int f24387b = 5;

    /* renamed from: a */
    public static void m1574a(int i, String str, String str2) {
        if (!f24386a && f24387b <= i) {
            m1572c(i, str, str2);
        }
    }

    /* renamed from: b */
    public static void m1573b(String str, String str2, Throwable th) {
        m1574a(6, str, str2 + '\n' + Log.getStackTraceString(th));
    }

    /* renamed from: c */
    public static void m1572c(int i, String str, String str2) {
        int i2 = 0;
        int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
        while (i2 < length) {
            int i3 = 4000 > length - i2 ? length : i2 + 4000;
            if (Log.println(i, "FlurryAgent", str2.substring(i2, i3)) > 0) {
                i2 = i3;
            } else {
                return;
            }
        }
    }
}
