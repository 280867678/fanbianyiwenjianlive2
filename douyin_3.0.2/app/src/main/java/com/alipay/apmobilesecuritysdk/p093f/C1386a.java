package com.alipay.apmobilesecuritysdk.p093f;

import android.content.Context;
import android.os.Environment;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.p094b.p095a.p096a.p097a.p098a.C1394c;
import com.alipay.p094b.p095a.p096a.p100c.C1401b;
import com.alipay.p094b.p095a.p096a.p100c.C1402c;
import com.alipay.p094b.p095a.p096a.p100c.C1404e;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.f.a */
/* loaded from: classes.dex */
public class C1386a {
    /* renamed from: a */
    public static String m29125a(Context context, String str, String str2) {
        String a;
        if (context == null || C1391a.m29114a(str)) {
            return null;
        }
        if (!C1391a.m29114a(str2)) {
            try {
                a = C1404e.m29024a(context, str, str2, "");
                if (C1391a.m29114a(a)) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return C1394c.m29096b(C1394c.m29101a(), a);
    }

    /* renamed from: a */
    public static String m29123a(String str, String str2) {
        synchronized (C1386a.class) {
            if (C1391a.m29114a(str) || C1391a.m29114a(str2)) {
                return null;
            }
            String a = C1401b.m29028a(str);
            if (C1391a.m29114a(a)) {
                return null;
            }
            String string = new JSONObject(a).getString(str2);
            if (C1391a.m29114a(string)) {
                return null;
            }
            return C1394c.m29096b(C1394c.m29101a(), string);
        }
    }

    /* renamed from: a */
    public static void m29124a(Context context, String str, String str2, String str3) {
        if (!C1391a.m29114a(str) && !C1391a.m29114a(str2) && context != null) {
            try {
                String a = C1394c.m29099a(C1394c.m29101a(), str3);
                HashMap hashMap = new HashMap();
                hashMap.put(str2, a);
                C1404e.m29023a(context, str, hashMap);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m29122a(String str, String str2, String str3) {
        synchronized (C1386a.class) {
            if (!C1391a.m29114a(str) && !C1391a.m29114a(str2)) {
                try {
                    String a = C1401b.m29028a(str);
                    JSONObject jSONObject = new JSONObject();
                    if (C1391a.m29110b(a)) {
                        try {
                            jSONObject = new JSONObject(a);
                        } catch (Exception unused) {
                            jSONObject = new JSONObject();
                        }
                    }
                    jSONObject.put(str2, C1394c.m29099a(C1394c.m29101a(), str3));
                    jSONObject.toString();
                    try {
                        System.clearProperty(str);
                    } catch (Throwable unused2) {
                    }
                    if (C1402c.m29027a()) {
                        String str4 = ".SystemConfig" + File.separator + str;
                        if (C1402c.m29027a()) {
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
