package com.alipay.apmobilesecuritysdk.p100f;

import android.content.Context;
import android.os.Environment;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.p101b.p102a.p103a.p104a.p105a.C1606c;
import com.alipay.p101b.p102a.p103a.p107c.C1613b;
import com.alipay.p101b.p102a.p103a.p107c.C1614c;
import com.alipay.p101b.p102a.p103a.p107c.C1616e;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.f.a */
/* loaded from: classes.dex */
public class C1598a {
    /* renamed from: a */
    public static String m32969a(Context context, String str, String str2) {
        String a;
        if (context == null || C1603a.m32958a(str)) {
            return null;
        }
        if (!C1603a.m32958a(str2)) {
            try {
                a = C1616e.m32868a(context, str, str2, "");
                if (C1603a.m32958a(a)) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return C1606c.m32940b(C1606c.m32945a(), a);
    }

    /* renamed from: a */
    public static String m32967a(String str, String str2) {
        synchronized (C1598a.class) {
            if (C1603a.m32958a(str) || C1603a.m32958a(str2)) {
                return null;
            }
            String a = C1613b.m32872a(str);
            if (C1603a.m32958a(a)) {
                return null;
            }
            String string = new JSONObject(a).getString(str2);
            if (C1603a.m32958a(string)) {
                return null;
            }
            return C1606c.m32940b(C1606c.m32945a(), string);
        }
    }

    /* renamed from: a */
    public static void m32968a(Context context, String str, String str2, String str3) {
        if (!C1603a.m32958a(str) && !C1603a.m32958a(str2) && context != null) {
            try {
                String a = C1606c.m32943a(C1606c.m32945a(), str3);
                HashMap hashMap = new HashMap();
                hashMap.put(str2, a);
                C1616e.m32867a(context, str, hashMap);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m32966a(String str, String str2, String str3) {
        synchronized (C1598a.class) {
            if (!C1603a.m32958a(str) && !C1603a.m32958a(str2)) {
                try {
                    String a = C1613b.m32872a(str);
                    JSONObject jSONObject = new JSONObject();
                    if (C1603a.m32954b(a)) {
                        try {
                            jSONObject = new JSONObject(a);
                        } catch (Exception unused) {
                            jSONObject = new JSONObject();
                        }
                    }
                    jSONObject.put(str2, C1606c.m32943a(C1606c.m32945a(), str3));
                    jSONObject.toString();
                    try {
                        System.clearProperty(str);
                    } catch (Throwable unused2) {
                    }
                    if (C1614c.m32871a()) {
                        String str4 = ".SystemConfig" + File.separator + str;
                        if (C1614c.m32871a()) {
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
