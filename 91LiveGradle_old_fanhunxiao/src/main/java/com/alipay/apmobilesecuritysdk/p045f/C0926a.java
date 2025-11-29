package com.alipay.apmobilesecuritysdk.p045f;

import android.content.Context;
import android.os.Environment;
import com.alipay.security.mobile.module.p046a.C1027a;
import com.alipay.security.mobile.module.p046a.p047a.C1030c;
import com.alipay.security.mobile.module.p049c.C1037b;
import com.alipay.security.mobile.module.p049c.C1038c;
import com.alipay.security.mobile.module.p049c.C1040e;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.f.a */
public class C0926a {
    /* renamed from: a */
    public static String m1031a(Context context, String str, String str2) {
        if (context == null || C1027a.m1466a(str) || C1027a.m1466a(str2)) {
            return null;
        }
        try {
            String a = C1040e.m1554a(context, str, str2, "");
            if (C1027a.m1466a(a)) {
                return null;
            }
            return C1030c.m1481b(C1030c.m1477a(), a);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m1032a(String str, String str2) {
        synchronized (C0926a.class) {
            if (C1027a.m1466a(str) || C1027a.m1466a(str2)) {
                return null;
            }
            try {
                String a = C1037b.m1550a(str);
                if (C1027a.m1466a(a)) {
                    return null;
                }
                String string = new JSONObject(a).getString(str2);
                if (C1027a.m1466a(string)) {
                    return null;
                }
                return C1030c.m1481b(C1030c.m1477a(), string);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* renamed from: a */
    public static void m1033a(Context context, String str, String str2, String str3) {
        if (!C1027a.m1466a(str) && !C1027a.m1466a(str2) && context != null) {
            try {
                String a = C1030c.m1478a(C1030c.m1477a(), str3);
                HashMap hashMap = new HashMap();
                hashMap.put(str2, a);
                C1040e.m1555a(context, str, hashMap);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m1034a(String str, String str2, String str3) {
        synchronized (C0926a.class) {
            if (!C1027a.m1466a(str) && !C1027a.m1466a(str2)) {
                String a = C1037b.m1550a(str);
                JSONObject jSONObject = new JSONObject();
                if (C1027a.m1469b(a)) {
                    try {
                        jSONObject = new JSONObject(a);
                    } catch (Exception unused) {
                        jSONObject = new JSONObject();
                    }
                }
                jSONObject.put(str2, C1030c.m1478a(C1030c.m1477a(), str3));
                jSONObject.toString();
                try {
                    System.clearProperty(str);
                } catch (Throwable unused2) {
                }
                if (C1038c.m1552a()) {
                    String str4 = ".SystemConfig" + File.separator + str;
                    try {
                        if (C1038c.m1552a()) {
                            File file = new File(Environment.getExternalStorageDirectory(), str4);
                            if (file.exists() && file.isFile()) {
                                file.delete();
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                }
            }
        }
    }
}
