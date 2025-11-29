package com.alipay.apmobilesecuritysdk.p324f;

import android.content.Context;
import android.os.Environment;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.alipay.security.mobile.module.p325a.p326a.C2657c;
import com.alipay.security.mobile.module.p328c.C2664b;
import com.alipay.security.mobile.module.p328c.C2665c;
import com.alipay.security.mobile.module.p328c.C2667e;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.f.a */
/* loaded from: classes.dex */
public class C2549a {
    /* renamed from: a */
    public static String m35732a(Context context, String str, String str2) {
        String a;
        if (context == null || C2654a.m35321a(str)) {
            return null;
        }
        if (!C2654a.m35321a(str2)) {
            try {
                a = C2667e.m35231a(context, str, str2, "");
                if (C2654a.m35321a(a)) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return C2657c.m35303b(C2657c.m35308a(), a);
    }

    /* renamed from: a */
    public static String m35730a(String str, String str2) {
        synchronized (C2549a.class) {
            if (C2654a.m35321a(str) || C2654a.m35321a(str2)) {
                return null;
            }
            String a = C2664b.m35235a(str);
            if (C2654a.m35321a(a)) {
                return null;
            }
            String string = new JSONObject(a).getString(str2);
            if (C2654a.m35321a(string)) {
                return null;
            }
            return C2657c.m35303b(C2657c.m35308a(), string);
        }
    }

    /* renamed from: a */
    public static void m35731a(Context context, String str, String str2, String str3) {
        if (!C2654a.m35321a(str) && !C2654a.m35321a(str2) && context != null) {
            try {
                String a = C2657c.m35306a(C2657c.m35308a(), str3);
                HashMap hashMap = new HashMap();
                hashMap.put(str2, a);
                C2667e.m35230a(context, str, hashMap);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m35729a(String str, String str2, String str3) {
        synchronized (C2549a.class) {
            if (!C2654a.m35321a(str) && !C2654a.m35321a(str2)) {
                try {
                    String a = C2664b.m35235a(str);
                    JSONObject jSONObject = new JSONObject();
                    if (C2654a.m35317b(a)) {
                        try {
                            jSONObject = new JSONObject(a);
                        } catch (Exception unused) {
                            jSONObject = new JSONObject();
                        }
                    }
                    jSONObject.put(str2, C2657c.m35306a(C2657c.m35308a(), str3));
                    jSONObject.toString();
                    try {
                        System.clearProperty(str);
                    } catch (Throwable unused2) {
                    }
                    if (C2665c.m35234a()) {
                        String str4 = ".SystemConfig" + File.separator + str;
                        if (C2665c.m35234a()) {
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
