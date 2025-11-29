package tencent.p306j3;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: tencent.j3.f */
/* loaded from: classes.dex */
public class HttpProxyCacheDebuger {
    /* renamed from: a */
    public static void m7885a(String str, Exception exc) {
        if (!TextUtils.isEmpty(str)) {
            Log.e("HttpProxyCacheDebuger", str);
        }
        exc.printStackTrace();
    }

    /* renamed from: b */
    public static void m7884b(String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            Log.i("HttpProxyCacheDebuger", str);
        }
    }

    /* renamed from: c */
    public static void m7883c(String str, String str2) {
        if (str2 != null && !TextUtils.isEmpty(str2)) {
            Log.w(str, str2);
        }
    }
}
