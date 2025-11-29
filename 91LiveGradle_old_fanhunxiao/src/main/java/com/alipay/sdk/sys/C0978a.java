package com.alipay.sdk.sys;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.app.statistic.C0950c;
import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.util.C0998n;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.sys.a */
public class C0978a {

    /* renamed from: p */
    public final String f1026p;

    /* renamed from: q */
    public final long f1027q;

    /* renamed from: r */
    public final String f1028r;

    /* renamed from: s */
    public final C0950c f1029s;

    /* renamed from: t */
    private String f1030t = "";

    /* renamed from: u */
    private String f1031u = "";

    /* renamed from: v */
    private Context f1032v = null;

    /* renamed from: a */
    public static C0978a m1258a() {
        return null;
    }

    /* renamed from: com.alipay.sdk.sys.a$a */
    public static final class C0979a {

        /* renamed from: a */
        private static final HashMap<UUID, C0978a> f1033a = new HashMap<>();

        /* renamed from: b */
        private static final HashMap<String, C0978a> f1034b = new HashMap<>();

        /* renamed from: a */
        public static void m1273a(C0978a aVar, Intent intent) {
            if (aVar != null && intent != null) {
                UUID randomUUID = UUID.randomUUID();
                f1033a.put(randomUUID, aVar);
                intent.putExtra("i_uuid_b_c", randomUUID);
            }
        }

        /* renamed from: a */
        public static C0978a m1271a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra("i_uuid_b_c");
            if (serializableExtra instanceof UUID) {
                return f1033a.remove((UUID) serializableExtra);
            }
            return null;
        }

        /* renamed from: a */
        public static void m1274a(C0978a aVar, String str) {
            if (aVar != null && !TextUtils.isEmpty(str)) {
                f1034b.put(str, aVar);
            }
        }

        /* renamed from: a */
        public static C0978a m1272a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return f1034b.remove(str);
        }
    }

    public C0978a(Context context, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        this.f1029s = new C0950c(context, isEmpty);
        this.f1026p = m1265c(str, this.f1031u);
        this.f1027q = SystemClock.elapsedRealtime();
        this.f1028r = str2;
        if (!isEmpty) {
            C0944a.m1112b(this, "biz", "eptyp", str2 + "|" + this.f1026p);
        }
        try {
            this.f1032v = context.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f1030t = packageInfo.versionName;
            this.f1031u = packageInfo.packageName;
        } catch (Exception e) {
            C0986c.m1317a(e);
        }
        if (!isEmpty) {
            C0944a.m1112b(this, "biz", "PgApiInvoke", "" + SystemClock.elapsedRealtime());
            C0944a.m1105a(context, this, str, this.f1026p);
        }
    }

    /* renamed from: b */
    public Context mo12713b() {
        return this.f1032v;
    }

    /* renamed from: a */
    public String mo12711a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) {
            return str;
        }
        if (m1263b(str)) {
            return m1264c(str);
        }
        return m1267d(str);
    }

    /* renamed from: b */
    private boolean m1263b(String str) {
        return !str.contains("\"&");
    }

    /* renamed from: c */
    private String m1264c(String str) {
        try {
            String a = m1259a(str, "&", "bizcontext=");
            if (TextUtils.isEmpty(a)) {
                return str + "&" + m1262b("bizcontext=", "");
            }
            int indexOf = str.indexOf(a);
            String substring = str.substring(0, indexOf);
            String substring2 = str.substring(indexOf + a.length());
            return substring + m1260a(a, "bizcontext=", "", true) + substring2;
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: d */
    private String m1267d(String str) {
        try {
            String a = m1259a(str, "\"&", "bizcontext=\"");
            if (TextUtils.isEmpty(a)) {
                return str + "&" + m1262b("bizcontext=\"", "\"");
            }
            if (!a.endsWith("\"")) {
                a = a + "\"";
            }
            int indexOf = str.indexOf(a);
            return str.substring(0, indexOf) + m1260a(a, "bizcontext=\"", "\"", false) + str.substring(indexOf + a.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: a */
    private String m1259a(String str, String str2, String str3) {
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
    private String m1262b(String str, String str2) throws JSONException, UnsupportedEncodingException {
        String a = mo12712a("", "");
        return str + a + str2;
    }

    /* renamed from: a */
    public String mo12712a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", "2014052600006128");
            jSONObject.put("ty", "and_lite");
            jSONObject.put("sv", "h.a.3.7.4");
            if (!this.f1031u.contains("setting") || !C0998n.m1376b(this.f1032v)) {
                jSONObject.put("an", this.f1031u);
            }
            jSONObject.put("av", this.f1030t);
            jSONObject.put("sdk_start_time", System.currentTimeMillis());
            jSONObject.put("extInfo", m1266c());
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(str, str2);
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            C0986c.m1317a(th);
            return "";
        }
    }

    /* renamed from: a */
    private String m1260a(String str, String str2, String str3, boolean z) throws JSONException, UnsupportedEncodingException {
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
            jSONObject.put("sv", "h.a.3.7.4");
        }
        if (!jSONObject.has("an") && (!this.f1031u.contains("setting") || !C0998n.m1376b(this.f1032v))) {
            jSONObject.put("an", this.f1031u);
        }
        if (!jSONObject.has("av")) {
            jSONObject.put("av", this.f1030t);
        }
        if (!jSONObject.has("sdk_start_time")) {
            jSONObject.put("sdk_start_time", System.currentTimeMillis());
        }
        if (!jSONObject.has("extInfo")) {
            jSONObject.put("extInfo", m1266c());
        }
        String jSONObject2 = jSONObject.toString();
        if (z2) {
            jSONObject2 = "\"" + jSONObject2 + "\"";
        }
        return str2 + jSONObject2 + str3;
    }

    /* renamed from: c */
    private JSONObject m1266c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ap_link_token", this.f1026p);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: c */
    private static String m1265c(String str, String str2) {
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
            return String.format("EP%s%s_%s", "1", C0998n.m1387f(String.format(locale, "%s%s%d%s", objArr)), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return "-";
        }
    }

    /* renamed from: a */
    public static HashMap<String, String> m1261a(C0978a aVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (aVar != null) {
            hashMap.put("sdk_ver", "15.7.4");
            hashMap.put("app_name", aVar.f1031u);
            hashMap.put("token", aVar.f1026p);
            hashMap.put("call_type", aVar.f1028r);
            hashMap.put("ts_api_invoke", String.valueOf(aVar.f1027q));
        }
        return hashMap;
    }
}
