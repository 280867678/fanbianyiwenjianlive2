package com.alipay.apmobilesecuritysdk.p065f;

import android.content.Context;
import android.os.Environment;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.p066b.p067a.p068a.p069a.p070a.C2691c;
import com.alipay.p066b.p067a.p068a.p072c.C2698b;
import com.alipay.p066b.p067a.p068a.p072c.C2699c;
import com.alipay.p066b.p067a.p068a.p072c.C2701e;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.f.a */
/* loaded from: classes2.dex */
public class C2683a {
    /* renamed from: a */
    public static String m67015a(Context context, String str, String str2) {
        String a;
        if (context == null || C2688a.m67004a(str)) {
            return null;
        }
        if (!C2688a.m67004a(str2)) {
            try {
                a = C2701e.m66914a(context, str, str2, "");
                if (C2688a.m67004a(a)) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return C2691c.m66986b(C2691c.m66991a(), a);
    }

    /* renamed from: a */
    public static String m67013a(String str, String str2) {
        synchronized (C2683a.class) {
            if (C2688a.m67004a(str) || C2688a.m67004a(str2)) {
                return null;
            }
            String a = C2698b.m66918a(str);
            if (C2688a.m67004a(a)) {
                return null;
            }
            String string = new JSONObject(a).getString(str2);
            if (C2688a.m67004a(string)) {
                return null;
            }
            return C2691c.m66986b(C2691c.m66991a(), string);
        }
    }

    /* renamed from: a */
    public static void m67014a(Context context, String str, String str2, String str3) {
        if (!C2688a.m67004a(str) && !C2688a.m67004a(str2) && context != null) {
            try {
                String a = C2691c.m66989a(C2691c.m66991a(), str3);
                HashMap hashMap = new HashMap();
                hashMap.put(str2, a);
                C2701e.m66913a(context, str, hashMap);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m67012a(String str, String str2, String str3) {
        synchronized (C2683a.class) {
            if (!C2688a.m67004a(str) && !C2688a.m67004a(str2)) {
                try {
                    String a = C2698b.m66918a(str);
                    JSONObject jSONObject = new JSONObject();
                    if (C2688a.m67000b(a)) {
                        try {
                            jSONObject = new JSONObject(a);
                        } catch (Exception unused) {
                            jSONObject = new JSONObject();
                        }
                    }
                    jSONObject.put(str2, C2691c.m66989a(C2691c.m66991a(), str3));
                    jSONObject.toString();
                    try {
                        System.clearProperty(str);
                    } catch (Throwable unused2) {
                    }
                    if (C2699c.m66917a()) {
                        String str4 = ".SystemConfig" + File.separator + str;
                        if (C2699c.m66917a()) {
                            File file = new File(Environment.getExternalStorageDirectory(), str4);
                            if (file.exists() && file.isFile()) {
                                file.delete();
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
            }
        }
    }
}
