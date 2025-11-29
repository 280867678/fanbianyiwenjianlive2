package com.alipay.apmobilesecuritysdk.p187f;

import android.content.Context;
import android.os.Environment;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.p188b.p189a.p190a.p191a.p192a.C1834c;
import com.alipay.p188b.p189a.p190a.p194c.C1841b;
import com.alipay.p188b.p189a.p190a.p194c.C1842c;
import com.alipay.p188b.p189a.p190a.p194c.C1844e;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.f.a */
/* loaded from: classes.dex */
public class C1826a {
    /* renamed from: a */
    public static String m16632a(Context context, String str, String str2) {
        String a;
        if (context == null || C1831a.m16621a(str)) {
            return null;
        }
        if (!C1831a.m16621a(str2)) {
            try {
                a = C1844e.m16525a(context, str, str2, "");
                if (C1831a.m16621a(a)) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return C1834c.m16602b(C1834c.m16608a(), a);
    }

    /* renamed from: a */
    public static String m16630a(String str, String str2) {
        synchronized (C1826a.class) {
            if (C1831a.m16621a(str) || C1831a.m16621a(str2)) {
                return null;
            }
            try {
                String a = C1841b.m16529a(str);
                if (C1831a.m16621a(a)) {
                    return null;
                }
                String string = new JSONObject(a).getString(str2);
                if (C1831a.m16621a(string)) {
                    return null;
                }
                return C1834c.m16602b(C1834c.m16608a(), string);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* renamed from: a */
    public static void m16631a(Context context, String str, String str2, String str3) {
        if (!C1831a.m16621a(str) && !C1831a.m16621a(str2) && context != null) {
            try {
                String a = C1834c.m16606a(C1834c.m16608a(), str3);
                HashMap hashMap = new HashMap();
                hashMap.put(str2, a);
                C1844e.m16524a(context, str, hashMap);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m16629a(String str, String str2, String str3) {
        synchronized (C1826a.class) {
            if (!C1831a.m16621a(str) && !C1831a.m16621a(str2)) {
                try {
                    String a = C1841b.m16529a(str);
                    JSONObject jSONObject = new JSONObject();
                    if (C1831a.m16617b(a)) {
                        try {
                            jSONObject = new JSONObject(a);
                        } catch (Exception unused) {
                            jSONObject = new JSONObject();
                        }
                    }
                    jSONObject.put(str2, C1834c.m16606a(C1834c.m16608a(), str3));
                    jSONObject.toString();
                    try {
                        System.clearProperty(str);
                    } catch (Throwable unused2) {
                    }
                    if (C1842c.m16528a()) {
                        String str4 = ".SystemConfig" + File.separator + str;
                        if (C1842c.m16528a()) {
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
