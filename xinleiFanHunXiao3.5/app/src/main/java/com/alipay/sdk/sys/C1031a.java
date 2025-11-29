package com.alipay.sdk.sys;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1052n;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.apache.commons.cli.HelpFormatter;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.sys.a */
/* loaded from: classes.dex */
public class C1031a {

    /* renamed from: a */
    public static final String f564a = "\"&";

    /* renamed from: b */
    public static final String f565b = "&";

    /* renamed from: c */
    public static final String f566c = "bizcontext=\"";

    /* renamed from: d */
    public static final String f567d = "bizcontext=";

    /* renamed from: e */
    public static final String f568e = "\"";

    /* renamed from: f */
    public static final String f569f = "appkey";

    /* renamed from: g */
    public static final String f570g = "ty";

    /* renamed from: h */
    public static final String f571h = "sv";

    /* renamed from: i */
    public static final String f572i = "an";

    /* renamed from: j */
    public static final String f573j = "setting";

    /* renamed from: k */
    public static final String f574k = "av";

    /* renamed from: l */
    public static final String f575l = "sdk_start_time";

    /* renamed from: m */
    public static final String f576m = "extInfo";

    /* renamed from: n */
    public static final String f577n = "ap_link_token";

    /* renamed from: o */
    public static final String f578o = "UTF-8";

    /* renamed from: p */
    public final String f579p;

    /* renamed from: q */
    public final long f580q = SystemClock.elapsedRealtime();

    /* renamed from: r */
    public final String f581r;

    /* renamed from: s */
    public final C1000c f582s;

    /* renamed from: t */
    private String f583t;

    /* renamed from: u */
    private String f584u;

    /* renamed from: v */
    private Context f585v;

    /* renamed from: a */
    public static C1031a m2104a() {
        return null;
    }

    /* renamed from: com.alipay.sdk.sys.a$a */
    /* loaded from: classes.dex */
    public static final class C1032a {

        /* renamed from: a */
        private static final HashMap<UUID, C1031a> f586a = new HashMap<>();

        /* renamed from: b */
        private static final HashMap<String, C1031a> f587b = new HashMap<>();

        /* renamed from: c */
        private static final String f588c = "i_uuid_b_c";

        /* renamed from: a */
        public static void m2090a(C1031a aVar, Intent intent) {
            if (aVar != null && intent != null) {
                UUID randomUUID = UUID.randomUUID();
                f586a.put(randomUUID, aVar);
                intent.putExtra(f588c, randomUUID);
            }
        }

        /* renamed from: a */
        public static C1031a m2091a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra(f588c);
            if (serializableExtra instanceof UUID) {
                return f586a.remove((UUID) serializableExtra);
            }
            return null;
        }

        /* renamed from: a */
        public static void m2089a(C1031a aVar, String str) {
            if (aVar != null && !TextUtils.isEmpty(str)) {
                f587b.put(str, aVar);
            }
        }

        /* renamed from: a */
        public static C1031a m2088a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return f587b.remove(str);
        }
    }

    public C1031a(Context context, String str, String str2) {
        this.f583t = "";
        this.f584u = "";
        this.f585v = null;
        boolean isEmpty = TextUtils.isEmpty(str2);
        this.f582s = new C1000c(context, isEmpty);
        this.f579p = m2093c(str, this.f584u);
        this.f581r = str2;
        if (!isEmpty) {
            C0994a.m2242b(this, C1000c.f373b, "eptyp", str2 + "|" + this.f579p);
        }
        try {
            this.f585v = context.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f583t = packageInfo.versionName;
            this.f584u = packageInfo.packageName;
        } catch (Exception e) {
            C1040c.m2031a(e);
        }
        if (!isEmpty) {
            C0994a.m2242b(this, C1000c.f373b, C1000c.f337J, "" + SystemClock.elapsedRealtime());
            C0994a.m2249a(context, this, str, this.f579p);
        }
    }

    /* renamed from: b */
    public Context m2098b() {
        return this.f585v;
    }

    /* renamed from: a */
    public String m2102a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) {
            return str;
        }
        if (m2097b(str)) {
            return m2094c(str);
        }
        return m2092d(str);
    }

    /* renamed from: b */
    private boolean m2097b(String str) {
        return !str.contains(f564a);
    }

    /* renamed from: c */
    private String m2094c(String str) {
        try {
            String a = m2100a(str, f565b, f567d);
            if (TextUtils.isEmpty(a)) {
                str = str + f565b + m2096b(f567d, "");
            } else {
                int indexOf = str.indexOf(a);
                str = str.substring(0, indexOf) + m2099a(a, f567d, "", true) + str.substring(indexOf + a.length());
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    /* renamed from: d */
    private String m2092d(String str) {
        try {
            String a = m2100a(str, f564a, f566c);
            if (TextUtils.isEmpty(a)) {
                return str + f565b + m2096b(f566c, "\"");
            }
            if (!a.endsWith("\"")) {
                a = a + "\"";
            }
            int indexOf = str.indexOf(a);
            return str.substring(0, indexOf) + m2099a(a, f566c, "\"", false) + str.substring(indexOf + a.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: a */
    private String m2100a(String str, String str2, String str3) {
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
    private String m2096b(String str, String str2) throws JSONException, UnsupportedEncodingException {
        String a = m2101a("", "");
        return str + a + str2;
    }

    /* renamed from: a */
    public String m2101a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(f569f, C1001a.f413f);
            jSONObject.put(f570g, "and_lite");
            jSONObject.put(f571h, "h.a.3.7.4");
            if (!this.f584u.contains(f573j) || !C1052n.m1972b(this.f585v)) {
                jSONObject.put(f572i, this.f584u);
            }
            jSONObject.put(f574k, this.f583t);
            jSONObject.put(f575l, System.currentTimeMillis());
            jSONObject.put(f576m, m2095c());
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(str, str2);
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            C1040c.m2031a(th);
            return "";
        }
    }

    /* renamed from: a */
    private String m2099a(String str, String str2, String str3, boolean z) throws JSONException, UnsupportedEncodingException {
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
        if (!jSONObject.has(f569f)) {
            jSONObject.put(f569f, C1001a.f413f);
        }
        if (!jSONObject.has(f570g)) {
            jSONObject.put(f570g, "and_lite");
        }
        if (!jSONObject.has(f571h)) {
            jSONObject.put(f571h, "h.a.3.7.4");
        }
        if (!jSONObject.has(f572i) && (!this.f584u.contains(f573j) || !C1052n.m1972b(this.f585v))) {
            jSONObject.put(f572i, this.f584u);
        }
        if (!jSONObject.has(f574k)) {
            jSONObject.put(f574k, this.f583t);
        }
        if (!jSONObject.has(f575l)) {
            jSONObject.put(f575l, System.currentTimeMillis());
        }
        if (!jSONObject.has(f576m)) {
            jSONObject.put(f576m, m2095c());
        }
        String jSONObject2 = jSONObject.toString();
        if (z2) {
            jSONObject2 = "\"" + jSONObject2 + "\"";
        }
        return str2 + jSONObject2 + str3;
    }

    /* renamed from: c */
    private JSONObject m2095c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(f577n, this.f579p);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: c */
    private static String m2093c(String str, String str2) {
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
            return String.format("EP%s%s_%s", "1", C1052n.m1958f(String.format(locale, "%s%s%d%s", objArr)), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return HelpFormatter.DEFAULT_OPT_PREFIX;
        }
    }

    /* renamed from: a */
    public static HashMap<String, String> m2103a(C1031a aVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (aVar != null) {
            hashMap.put("sdk_ver", "15.7.4");
            hashMap.put("app_name", aVar.f584u);
            hashMap.put("token", aVar.f579p);
            hashMap.put("call_type", aVar.f581r);
            hashMap.put("ts_api_invoke", String.valueOf(aVar.f580q));
        }
        return hashMap;
    }
}
