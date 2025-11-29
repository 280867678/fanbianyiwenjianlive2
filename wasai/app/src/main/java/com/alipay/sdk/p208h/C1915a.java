package com.alipay.sdk.p208h;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.alipay.sdk.p210j.C1930k;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.h.a */
/* loaded from: classes.dex */
public final class C1915a {

    /* renamed from: a */
    private String f8289a;

    /* renamed from: b */
    private String f8290b;

    /* renamed from: c */
    private Context f8291c;

    public C1915a(Context context) {
        this.f8289a = "";
        this.f8290b = "";
        this.f8291c = null;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f8289a = packageInfo.versionName;
            this.f8290b = packageInfo.packageName;
            this.f8291c = context.getApplicationContext();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final String m16410a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) {
            return str;
        }
        if (!str.contains("\"&")) {
            return m16407b(str);
        }
        return m16404c(str);
    }

    /* renamed from: b */
    private String m16407b(String str) {
        try {
            String a = m16408a(str, ContainerUtils.FIELD_DELIMITER, "bizcontext=");
            if (TextUtils.isEmpty(a)) {
                str = str + ContainerUtils.FIELD_DELIMITER + m16406b("bizcontext=", "");
            } else {
                int indexOf = str.indexOf(a);
                str = str.substring(0, indexOf) + m16405b(a, "bizcontext=", "") + str.substring(indexOf + a.length());
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    /* renamed from: c */
    private String m16404c(String str) {
        try {
            String a = m16408a(str, "\"&", "bizcontext=\"");
            if (TextUtils.isEmpty(a)) {
                return str + ContainerUtils.FIELD_DELIMITER + m16406b("bizcontext=\"", "\"");
            }
            if (!a.endsWith("\"")) {
                a = a + "\"";
            }
            int indexOf = str.indexOf(a);
            return str.substring(0, indexOf) + m16405b(a, "bizcontext=\"", "\"") + str.substring(indexOf + a.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: a */
    private static String m16408a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(str2);
        for (int i = 0; i < split.length; i++) {
            if (!TextUtils.isEmpty(split[i]) && split[i].startsWith(str3)) {
                return split[i];
            }
        }
        return null;
    }

    /* renamed from: b */
    private String m16406b(String str, String str2) throws JSONException, UnsupportedEncodingException {
        String a = m16409a("", "");
        return str + a + str2;
    }

    /* renamed from: a */
    public final String m16409a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", "2014052600006128");
            jSONObject.put("ty", "and_lite");
            jSONObject.put("sv", "h.a.3.5.5");
            if (!this.f8290b.contains("setting") || !C1930k.m16346e(this.f8291c)) {
                jSONObject.put("an", this.f8290b);
            }
            jSONObject.put("av", this.f8289a);
            jSONObject.put("sdk_start_time", System.currentTimeMillis());
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(str, str2);
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private String m16405b(String str, String str2, String str3) throws JSONException, UnsupportedEncodingException {
        String substring = str.substring(str2.length());
        JSONObject jSONObject = new JSONObject(substring.substring(0, substring.length() - str3.length()));
        if (!jSONObject.has("appkey")) {
            jSONObject.put("appkey", "2014052600006128");
        }
        if (!jSONObject.has("ty")) {
            jSONObject.put("ty", "and_lite");
        }
        if (!jSONObject.has("sv")) {
            jSONObject.put("sv", "h.a.3.5.5");
        }
        if (!jSONObject.has("an") && (!this.f8290b.contains("setting") || !C1930k.m16346e(this.f8291c))) {
            jSONObject.put("an", this.f8290b);
        }
        if (!jSONObject.has("av")) {
            jSONObject.put("av", this.f8289a);
        }
        if (!jSONObject.has("sdk_start_time")) {
            jSONObject.put("sdk_start_time", System.currentTimeMillis());
        }
        String jSONObject2 = jSONObject.toString();
        return str2 + jSONObject2 + str3;
    }
}
