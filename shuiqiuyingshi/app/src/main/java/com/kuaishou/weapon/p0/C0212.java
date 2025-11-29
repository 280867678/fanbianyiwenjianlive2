package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.lang.reflect.Proxy;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ᵔ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0212 {

    /* renamed from: ʿ  reason: contains not printable characters */
    public static final String f617 = "YW5kcm9pZC5hcHAuQWN0aXZpdHlUaHJlYWQ=";

    /* renamed from: ʻ  reason: contains not printable characters */
    public final String f618 = "YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2Vy";

    /* renamed from: ʼ  reason: contains not printable characters */
    public final String f619 = "YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2VyTmF0aXZl";

    /* renamed from: ʽ  reason: contains not printable characters */
    public final String f620 = "YW5kcm9pZC5hcHAuQWN0aXZpdHlUYXNrTWFuYWdlcg==";

    /* renamed from: ʾ  reason: contains not printable characters */
    public final String f621 = "SUFjdGl2aXR5VGFza01hbmFnZXJTaW5nbGV0b24=";

    /* renamed from: ʻ  reason: contains not printable characters */
    private void m2255(JSONObject jSONObject, int i) {
        Object m1745;
        try {
            Object m1746 = Build.VERSION.SDK_INT >= 26 ? C0147.m1746(new String(C0217.m2288("YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2Vy".getBytes(), 2)), "IActivityManagerSingleton") : C0147.m1746(new String(C0217.m2288("YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2VyTmF0aXZl".getBytes(), 2)), "gDefault");
            if (m1746 == null || (m1745 = C0147.m1745("android.util.Singleton", m1746, "get", new Object[0])) == null) {
                return;
            }
            m2256(m1745, jSONObject, i);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* renamed from: ʻ  reason: contains not printable characters */
    private boolean m2256(Object obj, JSONObject jSONObject, int i) {
        StringBuilder sb;
        if (jSONObject != 0) {
            try {
                ?? isProxyClass = Proxy.isProxyClass(obj.getClass());
                String name = obj.getClass().getName();
                if (isProxyClass == 0) {
                    if (i == 3 && !name.contains("Instrumentation")) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i);
                        jSONObject.put(sb2.toString(), isProxyClass == true ? 1 : 0);
                        sb = new StringBuilder();
                        sb.append(i);
                        sb.append("-c");
                    }
                    return isProxyClass;
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(i);
                jSONObject.put(sb3.toString(), (int) isProxyClass);
                sb = new StringBuilder();
                sb.append(i);
                sb.append("-c");
                jSONObject.put(sb.toString(), name);
                return isProxyClass;
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    private void m2257(JSONObject jSONObject, int i) {
        Object m1746;
        Object m1745;
        try {
            if (Build.VERSION.SDK_INT < 29 || (m1746 = C0147.m1746(new String(C0217.m2288("YW5kcm9pZC5hcHAuQWN0aXZpdHlUYXNrTWFuYWdlcg==".getBytes(), 2)), new String(C0217.m2288("SUFjdGl2aXR5VGFza01hbmFnZXJTaW5nbGV0b24=".getBytes(), 2)))) == null || (m1745 = C0147.m1745("android.util.Singleton", m1746, "get", new Object[0])) == null) {
                return;
            }
            m2256(m1745, jSONObject, i);
        } catch (Exception unused) {
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    private void m2258(JSONObject jSONObject, int i) {
        Object m1743;
        try {
            Object m1745 = C0147.m1745(new String(C0217.m2288(f617.getBytes(), 2)), (Object) null, "currentActivityThread", new Object[0]);
            if (m1745 == null || (m1743 = C0147.m1743(m1745.getClass(), m1745, "mInstrumentation")) == null) {
                return;
            }
            m2256(m1743, jSONObject, i);
        } catch (Exception unused) {
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    private void m2259(JSONObject jSONObject, int i) {
        try {
            Object m1745 = C0147.m1745(new String(C0217.m2288(f617.getBytes(), 2)), (Object) null, "getPackageManager", new Object[0]);
            if (m1745 == null) {
                return;
            }
            m2256(m1745, jSONObject, i);
        } catch (Exception unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m2260() {
        try {
            JSONObject jSONObject = new JSONObject();
            m2259(jSONObject, 0);
            m2255(jSONObject, 1);
            m2257(jSONObject, 2);
            m2258(jSONObject, 3);
            if (jSONObject.length() <= 0) {
                return null;
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m2261(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            PackageManager packageManager = context.getPackageManager();
            Object m1743 = C0147.m1743(packageManager.getClass(), packageManager, "mPM");
            if (m1743 == null) {
                return null;
            }
            if (!m2256(m1743, jSONObject, 0)) {
                return null;
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
