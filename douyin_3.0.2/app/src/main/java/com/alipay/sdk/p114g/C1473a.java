package com.alipay.sdk.p114g;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p108b.C1446a;
import com.alipay.sdk.util.C1487e;
import com.alipay.sdk.util.C1498l;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.g.a */
/* loaded from: classes.dex */
public class C1473a {

    /* renamed from: a */
    public static final String f9907a = "\"&";

    /* renamed from: b */
    public static final String f9908b = "&";

    /* renamed from: c */
    public static final String f9909c = "bizcontext=\"";

    /* renamed from: d */
    public static final String f9910d = "bizcontext=";

    /* renamed from: e */
    public static final String f9911e = "\"";

    /* renamed from: f */
    public static final String f9912f = "appkey";

    /* renamed from: g */
    public static final String f9913g = "ty";

    /* renamed from: h */
    public static final String f9914h = "sv";

    /* renamed from: i */
    public static final String f9915i = "an";

    /* renamed from: j */
    public static final String f9916j = "setting";

    /* renamed from: k */
    public static final String f9917k = "av";

    /* renamed from: l */
    public static final String f9918l = "sdk_start_time";

    /* renamed from: m */
    public static final String f9919m = "extInfo";

    /* renamed from: n */
    public static final String f9920n = "ap_link_token";

    /* renamed from: o */
    public static final String f9921o = "act_info";

    /* renamed from: p */
    public static final String f9922p = "UTF-8";

    /* renamed from: q */
    public final String f9923q;

    /* renamed from: r */
    public final long f9924r = SystemClock.elapsedRealtime();

    /* renamed from: s */
    public final int f9925s = C1498l.m28620d();

    /* renamed from: t */
    public final String f9926t;

    /* renamed from: u */
    public final C1442b f9927u;

    /* renamed from: v */
    private String f9928v;

    /* renamed from: w */
    private String f9929w;

    /* renamed from: x */
    private Context f9930x;

    /* renamed from: y */
    private final ActivityInfo f9931y;

    /* renamed from: a */
    public static C1473a m28787a() {
        return null;
    }

    /* renamed from: com.alipay.sdk.g.a$a */
    /* loaded from: classes.dex */
    public static final class C1474a {

        /* renamed from: a */
        private static final HashMap<UUID, C1473a> f9932a = new HashMap<>();

        /* renamed from: b */
        private static final HashMap<String, C1473a> f9933b = new HashMap<>();

        /* renamed from: c */
        private static final String f9934c = "i_uuid_b_c";

        /* renamed from: a */
        public static void m28771a(C1473a aVar, Intent intent) {
            if (aVar != null && intent != null) {
                UUID randomUUID = UUID.randomUUID();
                f9932a.put(randomUUID, aVar);
                intent.putExtra(f9934c, randomUUID);
            }
        }

        /* renamed from: a */
        public static C1473a m28772a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra(f9934c);
            if (serializableExtra instanceof UUID) {
                return f9932a.remove((UUID) serializableExtra);
            }
            return null;
        }

        /* renamed from: a */
        public static void m28770a(C1473a aVar, String str) {
            if (aVar != null && !TextUtils.isEmpty(str)) {
                f9933b.put(str, aVar);
            }
        }

        /* renamed from: a */
        public static C1473a m28769a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return f9933b.remove(str);
        }
    }

    public C1473a(Context context, String str, String str2) {
        String str3;
        this.f9928v = "";
        this.f9929w = "";
        this.f9930x = null;
        boolean isEmpty = TextUtils.isEmpty(str2);
        this.f9927u = new C1442b(context, isEmpty);
        this.f9923q = m28776c(str, this.f9929w);
        this.f9931y = C1498l.m28610h(context);
        this.f9926t = str2;
        if (!isEmpty) {
            C1436a.m28937b(this, C1442b.f9735b, "eptyp", str2 + "|" + this.f9923q);
            if (this.f9931y != null) {
                str3 = this.f9931y.name + "|" + this.f9931y.launchMode;
            } else {
                str3 = "null";
            }
            C1436a.m28937b(this, C1442b.f9735b, "actInfo", str3);
            C1436a.m28937b(this, C1442b.f9735b, NotificationCompat.f2841an, C1498l.m28643a(this));
        }
        try {
            this.f9930x = context.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f9928v = packageInfo.versionName;
            this.f9929w = packageInfo.packageName;
        } catch (Exception e) {
            C1487e.m28689a(e);
        }
        if (!isEmpty) {
            C1436a.m28943a(this, C1442b.f9735b, "u" + C1498l.m28620d());
            C1436a.m28937b(this, C1442b.f9735b, C1442b.f9698K, "" + SystemClock.elapsedRealtime());
            C1436a.m28944a(context, this, str, this.f9923q);
        }
        if (!isEmpty && C1446a.m28867p().m28869n()) {
            C1446a.m28867p().m28886a(this, this.f9930x);
        }
    }

    /* renamed from: b */
    public String m28781b() {
        return this.f9929w;
    }

    /* renamed from: c */
    public String m28778c() {
        return this.f9928v;
    }

    /* renamed from: d */
    public Context m28775d() {
        return this.f9930x;
    }

    /* renamed from: a */
    public String m28785a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) {
            return str;
        }
        if (m28780b(str)) {
            return m28777c(str);
        }
        return m28774d(str);
    }

    /* renamed from: b */
    private boolean m28780b(String str) {
        return !str.contains(f9907a);
    }

    /* renamed from: c */
    private String m28777c(String str) {
        try {
            String a = m28783a(str, f9908b, f9910d);
            if (TextUtils.isEmpty(a)) {
                str = str + f9908b + m28779b(f9910d, "");
            } else {
                int indexOf = str.indexOf(a);
                str = str.substring(0, indexOf) + m28782a(a, f9910d, "", true) + str.substring(indexOf + a.length());
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    /* renamed from: d */
    private String m28774d(String str) {
        try {
            String a = m28783a(str, f9907a, f9909c);
            if (TextUtils.isEmpty(a)) {
                return str + f9908b + m28779b(f9909c, "\"");
            }
            if (!a.endsWith("\"")) {
                a = a + "\"";
            }
            int indexOf = str.indexOf(a);
            return str.substring(0, indexOf) + m28782a(a, f9909c, "\"", false) + str.substring(indexOf + a.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: a */
    private String m28783a(String str, String str2, String str3) {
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
    private String m28779b(String str, String str2) throws JSONException, UnsupportedEncodingException {
        String a = m28784a("", "");
        return str + a + str2;
    }

    /* renamed from: a */
    public String m28784a(String str, String str2) {
        String str3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(f9912f, C1422a.f9569f);
            jSONObject.put(f9913g, "and_lite");
            jSONObject.put(f9914h, "h.a.3.7.7");
            if (!this.f9929w.contains(f9916j) || !C1498l.m28629b(this.f9930x)) {
                jSONObject.put(f9915i, this.f9929w);
            }
            jSONObject.put(f9917k, this.f9928v);
            jSONObject.put(f9918l, System.currentTimeMillis());
            jSONObject.put(f9919m, m28773e());
            if (this.f9931y != null) {
                str3 = this.f9931y.name + "|" + this.f9931y.launchMode;
            } else {
                str3 = "null";
            }
            jSONObject.put(f9921o, str3);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(str, str2);
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            C1487e.m28689a(th);
            return "";
        }
    }

    /* renamed from: a */
    private String m28782a(String str, String str2, String str3, boolean z) throws JSONException, UnsupportedEncodingException {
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
        if (!jSONObject.has(f9912f)) {
            jSONObject.put(f9912f, C1422a.f9569f);
        }
        if (!jSONObject.has(f9913g)) {
            jSONObject.put(f9913g, "and_lite");
        }
        if (!jSONObject.has(f9914h)) {
            jSONObject.put(f9914h, "h.a.3.7.7");
        }
        if (!jSONObject.has(f9915i) && (!this.f9929w.contains(f9916j) || !C1498l.m28629b(this.f9930x))) {
            jSONObject.put(f9915i, this.f9929w);
        }
        if (!jSONObject.has(f9917k)) {
            jSONObject.put(f9917k, this.f9928v);
        }
        if (!jSONObject.has(f9918l)) {
            jSONObject.put(f9918l, System.currentTimeMillis());
        }
        if (!jSONObject.has(f9919m)) {
            jSONObject.put(f9919m, m28773e());
        }
        String jSONObject2 = jSONObject.toString();
        if (z2) {
            jSONObject2 = "\"" + jSONObject2 + "\"";
        }
        return str2 + jSONObject2 + str3;
    }

    /* renamed from: e */
    private JSONObject m28773e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(f9920n, this.f9923q);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: c */
    private static String m28776c(String str, String str2) {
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
            return String.format("EP%s%s_%s", "1", C1498l.m28612f(String.format(locale, "%s%s%d%s", objArr)), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return "-";
        }
    }

    /* renamed from: a */
    public static HashMap<String, String> m28786a(C1473a aVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (aVar != null) {
            hashMap.put("sdk_ver", "15.7.7");
            hashMap.put("app_name", aVar.f9929w);
            hashMap.put("token", aVar.f9923q);
            hashMap.put("call_type", aVar.f9926t);
            hashMap.put("ts_api_invoke", String.valueOf(aVar.f9924r));
        }
        return hashMap;
    }
}
