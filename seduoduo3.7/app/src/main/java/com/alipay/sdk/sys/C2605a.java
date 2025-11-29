package com.alipay.sdk.sys;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.app.statistic.C2574b;
import com.alipay.sdk.data.C2578a;
import com.alipay.sdk.util.C2613c;
import com.alipay.sdk.util.C2625k;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.sys.a */
/* loaded from: classes.dex */
public class C2605a {

    /* renamed from: a */
    public String f8914a;

    /* renamed from: b */
    public String f8915b;

    /* renamed from: c */
    public Context f8916c;

    /* renamed from: d */
    public final String f8917d;

    /* renamed from: e */
    public final long f8918e = SystemClock.elapsedRealtime();

    /* renamed from: f */
    public final int f8919f = C2625k.m35399d();

    /* renamed from: g */
    public final String f8920g;

    /* renamed from: h */
    public final ActivityInfo f8921h;

    /* renamed from: i */
    public final C2574b f8922i;

    public C2605a(Context context, String str, String str2) {
        String str3;
        this.f8914a = "";
        this.f8915b = "";
        this.f8916c = null;
        boolean isEmpty = TextUtils.isEmpty(str2);
        this.f8922i = new C2574b(context, isEmpty);
        this.f8917d = m35511c(str, this.f8915b);
        this.f8921h = C2625k.m35389h(context);
        this.f8920g = str2;
        if (!isEmpty) {
            C2568a.m35660b(this, "biz", "eptyp", str2 + "|" + this.f8917d);
            if (this.f8921h != null) {
                str3 = this.f8921h.name + "|" + this.f8921h.launchMode;
            } else {
                str3 = "null";
            }
            C2568a.m35660b(this, "biz", "actInfo", str3);
            C2568a.m35660b(this, "biz", "sys", C2625k.m35420a(this));
        }
        try {
            this.f8916c = context.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f8914a = packageInfo.versionName;
            this.f8915b = packageInfo.packageName;
        } catch (Exception e) {
            C2613c.m35466a(e);
        }
        if (!isEmpty) {
            C2568a.m35666a(this, "biz", "u" + C2625k.m35399d());
            C2568a.m35660b(this, "biz", "PgApiInvoke", "" + SystemClock.elapsedRealtime());
            C2568a.m35667a(context, this, str, this.f8917d);
        }
        if (!isEmpty && C2578a.m35606p().m35608n()) {
            C2578a.m35606p().m35624a(this, this.f8916c);
        }
    }

    /* renamed from: a */
    public static C2605a m35522a() {
        return null;
    }

    /* renamed from: a */
    public String m35520a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) {
            return str;
        }
        if (m35515b(str)) {
            return m35512c(str);
        }
        return m35509d(str);
    }

    /* renamed from: b */
    public String m35516b() {
        return this.f8915b;
    }

    /* renamed from: c */
    public String m35513c() {
        return this.f8914a;
    }

    /* renamed from: d */
    public Context m35510d() {
        return this.f8916c;
    }

    /* renamed from: e */
    public final JSONObject m35508e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ap_link_token", this.f8917d);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: b */
    public final boolean m35515b(String str) {
        return !str.contains("\"&");
    }

    /* renamed from: c */
    public final String m35512c(String str) {
        try {
            String a = m35518a(str, "&", "bizcontext=");
            if (TextUtils.isEmpty(a)) {
                str = str + "&" + m35514b("bizcontext=", "");
            } else {
                int indexOf = str.indexOf(a);
                str = str.substring(0, indexOf) + m35517a(a, "bizcontext=", "", true) + str.substring(indexOf + a.length());
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    /* renamed from: d */
    public final String m35509d(String str) {
        try {
            String a = m35518a(str, "\"&", "bizcontext=\"");
            if (TextUtils.isEmpty(a)) {
                return str + "&" + m35514b("bizcontext=\"", "\"");
            }
            if (!a.endsWith("\"")) {
                a = a + "\"";
            }
            int indexOf = str.indexOf(a);
            return str.substring(0, indexOf) + m35517a(a, "bizcontext=\"", "\"", false) + str.substring(indexOf + a.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: com.alipay.sdk.sys.a$a */
    /* loaded from: classes.dex */
    public static final class C2606a {

        /* renamed from: a */
        public static final HashMap<UUID, C2605a> f8923a = new HashMap<>();

        /* renamed from: b */
        public static final HashMap<String, C2605a> f8924b = new HashMap<>();

        /* renamed from: a */
        public static void m35506a(C2605a aVar, Intent intent) {
            if (aVar != null && intent != null) {
                UUID randomUUID = UUID.randomUUID();
                f8923a.put(randomUUID, aVar);
                intent.putExtra("i_uuid_b_c", randomUUID);
            }
        }

        /* renamed from: a */
        public static C2605a m35507a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra("i_uuid_b_c");
            if (serializableExtra instanceof UUID) {
                return f8923a.remove((UUID) serializableExtra);
            }
            return null;
        }

        /* renamed from: a */
        public static void m35505a(C2605a aVar, String str) {
            if (aVar != null && !TextUtils.isEmpty(str)) {
                f8924b.put(str, aVar);
            }
        }

        /* renamed from: a */
        public static C2605a m35504a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return f8924b.remove(str);
        }
    }

    /* renamed from: b */
    public final String m35514b(String str, String str2) throws JSONException, UnsupportedEncodingException {
        String a = m35519a("", "");
        return str + a + str2;
    }

    /* renamed from: a */
    public final String m35518a(String str, String str2, String str3) {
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

    /* renamed from: c */
    public static String m35511c(String str, String str2) {
        try {
            Locale locale = Locale.getDefault();
            Object[] objArr = new Object[4];
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            if (str2 == null) {
                str2 = "";
            }
            objArr[1] = str2;
            objArr[2] = Long.valueOf(System.currentTimeMillis());
            objArr[3] = UUID.randomUUID().toString();
            return String.format("EP%s%s_%s", "1", C2625k.m35391f(String.format(locale, "%s%s%d%s", objArr)), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return "-";
        }
    }

    /* renamed from: a */
    public String m35519a(String str, String str2) {
        String str3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", "2014052600006128");
            jSONObject.put("ty", "and_lite");
            jSONObject.put("sv", "h.a.3.7.6");
            if (!this.f8915b.contains("setting") || !C2625k.m35408b(this.f8916c)) {
                jSONObject.put("an", this.f8915b);
            }
            jSONObject.put("av", this.f8914a);
            jSONObject.put("sdk_start_time", System.currentTimeMillis());
            jSONObject.put("extInfo", m35508e());
            if (this.f8921h != null) {
                str3 = this.f8921h.name + "|" + this.f8921h.launchMode;
            } else {
                str3 = "null";
            }
            jSONObject.put("act_info", str3);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(str, str2);
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            C2613c.m35466a(th);
            return "";
        }
    }

    /* renamed from: a */
    public final String m35517a(String str, String str2, String str3, boolean z) throws JSONException, UnsupportedEncodingException {
        JSONObject jSONObject;
        String substring = str.substring(str2.length());
        boolean z2 = false;
        String substring2 = substring.substring(0, substring.length() - str3.length());
        if (substring2.length() < 2 || !substring2.startsWith("\"") || !substring2.endsWith("\"")) {
            jSONObject = new JSONObject(substring2);
        } else {
            jSONObject = new JSONObject(substring2.substring(1, substring2.length() - 1));
            z2 = true;
        }
        if (!jSONObject.has("appkey")) {
            jSONObject.put("appkey", "2014052600006128");
        }
        if (!jSONObject.has("ty")) {
            jSONObject.put("ty", "and_lite");
        }
        if (!jSONObject.has("sv")) {
            jSONObject.put("sv", "h.a.3.7.6");
        }
        if (!jSONObject.has("an") && (!this.f8915b.contains("setting") || !C2625k.m35408b(this.f8916c))) {
            jSONObject.put("an", this.f8915b);
        }
        if (!jSONObject.has("av")) {
            jSONObject.put("av", this.f8914a);
        }
        if (!jSONObject.has("sdk_start_time")) {
            jSONObject.put("sdk_start_time", System.currentTimeMillis());
        }
        if (!jSONObject.has("extInfo")) {
            jSONObject.put("extInfo", m35508e());
        }
        String jSONObject2 = jSONObject.toString();
        if (z2) {
            jSONObject2 = "\"" + jSONObject2 + "\"";
        }
        return str2 + jSONObject2 + str3;
    }

    /* renamed from: a */
    public static HashMap<String, String> m35521a(C2605a aVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (aVar != null) {
            hashMap.put("sdk_ver", "15.7.6");
            hashMap.put("app_name", aVar.f8915b);
            hashMap.put("token", aVar.f8917d);
            hashMap.put("call_type", aVar.f8920g);
            hashMap.put("ts_api_invoke", String.valueOf(aVar.f8918e));
        }
        return hashMap;
    }
}
