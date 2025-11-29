package cc.shinichi.library.p029b.p030a;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: cc.shinichi.library.b.a.c */
/* loaded from: classes2.dex */
public class C1020c {
    /* renamed from: a */
    public static void m70277a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "shinichi.cc";
        }
        if (str2 == null || "".equals(str2)) {
            Log.e(str, "msg == null");
            return;
        }
        int length = str2.length();
        int i = 0;
        int i2 = 2000;
        int i3 = 0;
        while (i < 100) {
            if (length > i2) {
                Log.d(str + i, str2.substring(i3, i2));
                i2 += 2000;
                i++;
                i3 = i2;
            } else {
                Log.d(str, str2.substring(i3, length));
                return;
            }
        }
    }
}
