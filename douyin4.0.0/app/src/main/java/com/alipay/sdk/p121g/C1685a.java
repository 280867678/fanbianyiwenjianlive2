package com.alipay.sdk.p121g;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p115b.C1658a;
import com.alipay.sdk.util.C1699e;
import com.alipay.sdk.util.C1710l;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.g.a */
/* loaded from: classes.dex */
public class C1685a {

    /* renamed from: a */
    public static final String f11437a = "\"&";

    /* renamed from: b */
    public static final String f11438b = "&";

    /* renamed from: c */
    public static final String f11439c = "bizcontext=\"";

    /* renamed from: d */
    public static final String f11440d = "bizcontext=";

    /* renamed from: e */
    public static final String f11441e = "\"";

    /* renamed from: f */
    public static final String f11442f = "appkey";

    /* renamed from: g */
    public static final String f11443g = "ty";

    /* renamed from: h */
    public static final String f11444h = "sv";

    /* renamed from: i */
    public static final String f11445i = "an";

    /* renamed from: j */
    public static final String f11446j = "setting";

    /* renamed from: k */
    public static final String f11447k = "av";

    /* renamed from: l */
    public static final String f11448l = "sdk_start_time";

    /* renamed from: m */
    public static final String f11449m = "extInfo";

    /* renamed from: n */
    public static final String f11450n = "ap_link_token";

    /* renamed from: o */
    public static final String f11451o = "act_info";

    /* renamed from: p */
    public static final String f11452p = "UTF-8";

    /* renamed from: q */
    public final String f11453q;

    /* renamed from: r */
    public final long f11454r = SystemClock.elapsedRealtime();

    /* renamed from: s */
    public final int f11455s = C1710l.m32464d();

    /* renamed from: t */
    public final String f11456t;

    /* renamed from: u */
    public final C1654b f11457u;

    /* renamed from: v */
    private String f11458v;

    /* renamed from: w */
    private String f11459w;

    /* renamed from: x */
    private Context f11460x;

    /* renamed from: y */
    private final ActivityInfo f11461y;

    /* renamed from: a */
    public static C1685a m32631a() {
        return null;
    }

    /* renamed from: com.alipay.sdk.g.a$a */
    /* loaded from: classes.dex */
    public static final class C1686a {

        /* renamed from: a */
        private static final HashMap<UUID, C1685a> f11462a = new HashMap<>();

        /* renamed from: b */
        private static final HashMap<String, C1685a> f11463b = new HashMap<>();

        /* renamed from: c */
        private static final String f11464c = "i_uuid_b_c";

        /* renamed from: a */
        public static void m32615a(C1685a aVar, Intent intent) {
            if (aVar != null && intent != null) {
                UUID randomUUID = UUID.randomUUID();
                f11462a.put(randomUUID, aVar);
                intent.putExtra(f11464c, randomUUID);
            }
        }

        /* renamed from: a */
        public static C1685a m32616a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra(f11464c);
            if (serializableExtra instanceof UUID) {
                return f11462a.remove((UUID) serializableExtra);
            }
            return null;
        }

        /* renamed from: a */
        public static void m32614a(C1685a aVar, String str) {
            if (aVar != null && !TextUtils.isEmpty(str)) {
                f11463b.put(str, aVar);
            }
        }

        /* renamed from: a */
        public static C1685a m32613a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return f11463b.remove(str);
        }
    }

    public C1685a(Context context, String str, String str2) {
        String str3;
        this.f11458v = "";
        this.f11459w = "";
        this.f11460x = null;
        boolean isEmpty = TextUtils.isEmpty(str2);
        this.f11457u = new C1654b(context, isEmpty);
        this.f11453q = m32620c(str, this.f11459w);
        this.f11461y = C1710l.m32454h(context);
        this.f11456t = str2;
        if (!isEmpty) {
            C1648a.m32781b(this, C1654b.f11265b, "eptyp", str2 + "|" + this.f11453q);
            if (this.f11461y != null) {
                str3 = this.f11461y.name + "|" + this.f11461y.launchMode;
            } else {
                str3 = "null";
            }
            C1648a.m32781b(this, C1654b.f11265b, "actInfo", str3);
            C1648a.m32781b(this, C1654b.f11265b, NotificationCompat.f4172ap, C1710l.m32487a(this));
        }
        try {
            this.f11460x = context.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f11458v = packageInfo.versionName;
            this.f11459w = packageInfo.packageName;
        } catch (Exception e) {
            C1699e.m32533a(e);
        }
        if (!isEmpty) {
            C1648a.m32787a(this, C1654b.f11265b, "u" + C1710l.m32464d());
            C1648a.m32781b(this, C1654b.f11265b, C1654b.f11228K, "" + SystemClock.elapsedRealtime());
            C1648a.m32788a(context, this, str, this.f11453q);
        }
        if (!isEmpty && C1658a.m32711p().m32713n()) {
            C1658a.m32711p().m32730a(this, this.f11460x);
        }
    }

    /* renamed from: b */
    public String m32625b() {
        return this.f11459w;
    }

    /* renamed from: c */
    public String m32622c() {
        return this.f11458v;
    }

    /* renamed from: d */
    public Context m32619d() {
        return this.f11460x;
    }

    /* renamed from: a */
    public String m32629a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) {
            return str;
        }
        if (m32624b(str)) {
            return m32621c(str);
        }
        return m32618d(str);
    }

    /* renamed from: b */
    private boolean m32624b(String str) {
        return !str.contains(f11437a);
    }

    /* renamed from: c */
    private String m32621c(String str) {
        try {
            String a = m32627a(str, f11438b, f11440d);
            if (TextUtils.isEmpty(a)) {
                str = str + f11438b + m32623b(f11440d, "");
            } else {
                int indexOf = str.indexOf(a);
                str = str.substring(0, indexOf) + m32626a(a, f11440d, "", true) + str.substring(indexOf + a.length());
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    /* renamed from: d */
    private String m32618d(String str) {
        try {
            String a = m32627a(str, f11437a, f11439c);
            if (TextUtils.isEmpty(a)) {
                return str + f11438b + m32623b(f11439c, "\"");
            }
            if (!a.endsWith("\"")) {
                a = a + "\"";
            }
            int indexOf = str.indexOf(a);
            return str.substring(0, indexOf) + m32626a(a, f11439c, "\"", false) + str.substring(indexOf + a.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: a */
    private String m32627a(String str, String str2, String str3) {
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
    private String m32623b(String str, String str2) throws JSONException, UnsupportedEncodingException {
        String a = m32628a("", "");
        return str + a + str2;
    }

    /* renamed from: a */
    public String m32628a(String str, String str2) {
        String str3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(f11442f, C1634a.f11099f);
            jSONObject.put(f11443g, "and_lite");
            jSONObject.put(f11444h, "h.a.3.7.7");
            if (!this.f11459w.contains(f11446j) || !C1710l.m32473b(this.f11460x)) {
                jSONObject.put(f11445i, this.f11459w);
            }
            jSONObject.put(f11447k, this.f11458v);
            jSONObject.put(f11448l, System.currentTimeMillis());
            jSONObject.put(f11449m, m32617e());
            if (this.f11461y != null) {
                str3 = this.f11461y.name + "|" + this.f11461y.launchMode;
            } else {
                str3 = "null";
            }
            jSONObject.put(f11451o, str3);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(str, str2);
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            C1699e.m32533a(th);
            return "";
        }
    }

    /* renamed from: a */
    private String m32626a(String str, String str2, String str3, boolean z) throws JSONException, UnsupportedEncodingException {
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
        if (!jSONObject.has(f11442f)) {
            jSONObject.put(f11442f, C1634a.f11099f);
        }
        if (!jSONObject.has(f11443g)) {
            jSONObject.put(f11443g, "and_lite");
        }
        if (!jSONObject.has(f11444h)) {
            jSONObject.put(f11444h, "h.a.3.7.7");
        }
        if (!jSONObject.has(f11445i) && (!this.f11459w.contains(f11446j) || !C1710l.m32473b(this.f11460x))) {
            jSONObject.put(f11445i, this.f11459w);
        }
        if (!jSONObject.has(f11447k)) {
            jSONObject.put(f11447k, this.f11458v);
        }
        if (!jSONObject.has(f11448l)) {
            jSONObject.put(f11448l, System.currentTimeMillis());
        }
        if (!jSONObject.has(f11449m)) {
            jSONObject.put(f11449m, m32617e());
        }
        String jSONObject2 = jSONObject.toString();
        if (z2) {
            jSONObject2 = "\"" + jSONObject2 + "\"";
        }
        return str2 + jSONObject2 + str3;
    }

    /* renamed from: e */
    private JSONObject m32617e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(f11450n, this.f11453q);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: c */
    private static String m32620c(String str, String str2) {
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
            return String.format("EP%s%s_%s", "1", C1710l.m32456f(String.format(locale, "%s%s%d%s", objArr)), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return "-";
        }
    }

    /* renamed from: a */
    public static HashMap<String, String> m32630a(C1685a aVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (aVar != null) {
            hashMap.put("sdk_ver", "15.7.7");
            hashMap.put("app_name", aVar.f11459w);
            hashMap.put("token", aVar.f11453q);
            hashMap.put("call_type", aVar.f11456t);
            hashMap.put("ts_api_invoke", String.valueOf(aVar.f11454r));
        }
        return hashMap;
    }
}
