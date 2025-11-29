package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ⁱ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0216 {

    /* renamed from: ʼ  reason: contains not printable characters */
    public static final String[] f625 = {"/data/local/", "/data/local/bin/", "/data/local/xbin/", "/sbin/", "/su/bin/", "/system/bin/", "/system/bin/.ext/", "/system/bin/failsafe/", "/system/sd/xbin/", "/system/usr/we-need-root/", "/system/xbin/", "/cache/", "/data/", "/dev/"};

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f626;

    public C0216(Context context) {
        this.f626 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private boolean m2270(List<String> list) {
        PackageManager packageManager = this.f626.getPackageManager();
        for (String str : list) {
            try {
                packageManager.getPackageInfo(str, 0);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private String[] m2271(String[] strArr) {
        String str;
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        try {
            str = System.getenv("PATH");
        } catch (Exception unused) {
        }
        if (str == null || "".equals(str)) {
            return (String[]) arrayList.toArray(new String[0]);
        }
        String[] split = str.split(":");
        int length = split.length;
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            if (!str2.endsWith("/")) {
                str2 = str2 + '/';
            }
            if (!arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: ˏ  reason: contains not printable characters */
    public static boolean m2272() {
        String m2168;
        try {
            m2168 = C0204.m2168("ro.build.display.id");
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(m2168)) {
            return false;
        }
        if (m2168.contains("flyme")) {
            return true;
        }
        return m2168.toLowerCase().contains("flyme");
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m2273() {
        try {
            for (String str : m2271(C0224.f722)) {
                if (new File(str, C0224.f720).exists()) {
                    return 1;
                }
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m2274(String str) {
        try {
            return C0199.m2138().m2140(str).replace("\n", "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m2275() {
        String[] strArr;
        for (String str : f625) {
            if (new File(str, "magisk").exists()) {
                return str + "magisk";
            }
        }
        return "";
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public String m2276() {
        String[] strArr;
        for (String str : f625) {
            if (new File(str, C0224.f720).exists()) {
                return str + C0224.f720;
            }
        }
        return "";
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public int m2277() {
        return new File("/system/app/Superuser.apk").exists() ? 1 : 0;
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public boolean m2278() {
        ArrayList arrayList = new ArrayList(Arrays.asList(C0224.f721));
        if (arrayList.size() > 0) {
            return m2270(arrayList);
        }
        return false;
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public String m2279() {
        try {
            if (m2272() && Build.VERSION.SDK_INT > 29) {
                return null;
            }
            return C0199.m2138().m2140("su -v").replace("\n", "");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ˈ  reason: contains not printable characters */
    public String m2280() {
        StackTraceElement[] stackTrace;
        try {
            throw new Exception("");
        } catch (Exception e) {
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().equals("com.android.internal.os.ZygoteInit") || stackTraceElement.getMethodName().equals("invoked") || stackTraceElement.getMethodName().equals("main") || stackTraceElement.getMethodName().equals("handleHookedMethod")) {
                    return stackTraceElement.getClassName();
                }
            }
            return "";
        }
    }

    /* renamed from: ˉ  reason: contains not printable characters */
    public int m2281() {
        String m2141 = C0199.m2138().m2141("ro.adb.secure");
        return (m2141 != null && "0".equals(m2141)) ? 0 : 1;
    }

    /* renamed from: ˊ  reason: contains not printable characters */
    public int m2282() {
        String m2141 = C0199.m2138().m2141("ro.debuggable");
        return (m2141 != null && "0".equals(m2141)) ? 0 : 1;
    }

    /* renamed from: ˋ  reason: contains not printable characters */
    public int m2283() {
        String m2141 = C0199.m2138().m2141("ro.secure");
        return (m2141 != null && "0".equals(m2141)) ? 0 : 1;
    }

    /* renamed from: ˎ  reason: contains not printable characters */
    public JSONObject m2284() {
        try {
            JSONObject jSONObject = new JSONObject();
            String m2274 = m2274(" which su ");
            if (TextUtils.isEmpty(m2274) || m2274.length() <= 2) {
                jSONObject.put("0", 0);
            } else {
                jSONObject.put("0", 1);
                jSONObject.put("0-p", m2274);
            }
            String m22742 = m2274(" id ");
            if (!TextUtils.isEmpty(m22742)) {
                if (m22742.toLowerCase().contains("uid=0")) {
                    jSONObject.put("1", 1);
                } else {
                    jSONObject.put("1", 0);
                }
            }
            String m22743 = m2274(" busybox df ");
            if (!TextUtils.isEmpty(m22743) && !m22743.contains("not found")) {
                if (m22743.length() > 30) {
                    jSONObject.put("2", 1);
                } else {
                    jSONObject.put("2", 0);
                }
            }
            if (jSONObject.length() <= 0) {
                return null;
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
