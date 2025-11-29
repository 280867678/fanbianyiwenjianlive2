package com.alipay.sdk.p086g;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.util.C2799o;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.g.a */
/* loaded from: classes2.dex */
public class C2773a {

    /* renamed from: a */
    public static final String f5663a = "\"&";

    /* renamed from: b */
    public static final String f5664b = "&";

    /* renamed from: c */
    public static final String f5665c = "bizcontext=\"";

    /* renamed from: d */
    public static final String f5666d = "bizcontext=";

    /* renamed from: e */
    public static final String f5667e = "\"";

    /* renamed from: f */
    public static final String f5668f = "appkey";

    /* renamed from: g */
    public static final String f5669g = "ty";

    /* renamed from: h */
    public static final String f5670h = "sv";

    /* renamed from: i */
    public static final String f5671i = "an";

    /* renamed from: j */
    public static final String f5672j = "setting";

    /* renamed from: k */
    public static final String f5673k = "av";

    /* renamed from: l */
    public static final String f5674l = "sdk_start_time";

    /* renamed from: m */
    public static final String f5675m = "extInfo";

    /* renamed from: n */
    public static final String f5676n = "ap_link_token";

    /* renamed from: o */
    public static final String f5677o = "UTF-8";

    /* renamed from: p */
    public final String f5678p;

    /* renamed from: q */
    public final long f5679q = SystemClock.elapsedRealtime();

    /* renamed from: r */
    public final String f5680r;

    /* renamed from: s */
    public final C2734c f5681s;

    /* renamed from: t */
    private String f5682t;

    /* renamed from: u */
    private String f5683u;

    /* renamed from: v */
    private Context f5684v;

    /* renamed from: a */
    public static C2773a m66679a() {
        return null;
    }

    /* renamed from: com.alipay.sdk.g.a$a */
    /* loaded from: classes2.dex */
    public static final class C2774a {

        /* renamed from: a */
        private static final HashMap<UUID, C2773a> f5685a = new HashMap<>();

        /* renamed from: b */
        private static final HashMap<String, C2773a> f5686b = new HashMap<>();

        /* renamed from: c */
        private static final String f5687c = "i_uuid_b_c";

        /* renamed from: a */
        public static void m66665a(C2773a aVar, Intent intent) {
            if (aVar != null && intent != null) {
                UUID randomUUID = UUID.randomUUID();
                f5685a.put(randomUUID, aVar);
                intent.putExtra(f5687c, randomUUID);
            }
        }

        /* renamed from: a */
        public static C2773a m66666a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra(f5687c);
            if (serializableExtra instanceof UUID) {
                return f5685a.remove((UUID) serializableExtra);
            }
            return null;
        }

        /* renamed from: a */
        public static void m66664a(C2773a aVar, String str) {
            if (aVar != null && !TextUtils.isEmpty(str)) {
                f5686b.put(str, aVar);
            }
        }

        /* renamed from: a */
        public static C2773a m66663a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return f5686b.remove(str);
        }
    }

    public C2773a(Context context, String str, String str2) {
        this.f5682t = "";
        this.f5683u = "";
        this.f5684v = null;
        boolean isEmpty = TextUtils.isEmpty(str2);
        this.f5681s = new C2734c(context, isEmpty);
        this.f5678p = m66668c(str, this.f5683u);
        this.f5680r = str2;
        if (!isEmpty) {
            C2728a.m66831b(this, C2734c.f5493b, "eptyp", str2 + "|" + this.f5678p);
        }
        try {
            this.f5684v = context.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f5682t = packageInfo.versionName;
            this.f5683u = packageInfo.packageName;
        } catch (Exception e) {
            C2788e.m66577a(e);
        }
        if (!isEmpty) {
            C2728a.m66831b(this, C2734c.f5493b, C2734c.f5457J, "" + SystemClock.elapsedRealtime());
            C2728a.m66838a(context, this, str, this.f5678p);
        }
    }

    /* renamed from: b */
    public Context m66673b() {
        return this.f5684v;
    }

    /* renamed from: a */
    public String m66677a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) {
            return str;
        }
        if (m66672b(str)) {
            return m66669c(str);
        }
        return m66667d(str);
    }

    /* renamed from: b */
    private boolean m66672b(String str) {
        return !str.contains(f5663a);
    }

    /* renamed from: c */
    private String m66669c(String str) {
        try {
            String a = m66675a(str, f5664b, f5666d);
            if (TextUtils.isEmpty(a)) {
                str = str + f5664b + m66671b(f5666d, "");
            } else {
                int indexOf = str.indexOf(a);
                str = str.substring(0, indexOf) + m66674a(a, f5666d, "", true) + str.substring(indexOf + a.length());
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    /* renamed from: d */
    private String m66667d(String str) {
        try {
            String a = m66675a(str, f5663a, f5665c);
            if (TextUtils.isEmpty(a)) {
                return str + f5664b + m66671b(f5665c, "\"");
            }
            if (!a.endsWith("\"")) {
                a = a + "\"";
            }
            int indexOf = str.indexOf(a);
            return str.substring(0, indexOf) + m66674a(a, f5665c, "\"", false) + str.substring(indexOf + a.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: a */
    private String m66675a(String str, String str2, String str3) {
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
    private String m66671b(String str, String str2) throws JSONException, UnsupportedEncodingException {
        String a = m66676a("", "");
        return str + a + str2;
    }

    /* renamed from: a */
    public String m66676a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", C2719a.f5341f);
            jSONObject.put(f5669g, "and_lite");
            jSONObject.put(f5670h, "h.a.3.7.4");
            if (!this.f5683u.contains(f5672j) || !C2799o.m66521b(this.f5684v)) {
                jSONObject.put(f5671i, this.f5683u);
            }
            jSONObject.put(f5673k, this.f5682t);
            jSONObject.put(f5674l, System.currentTimeMillis());
            jSONObject.put(f5675m, m66670c());
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(str, str2);
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            C2788e.m66577a(th);
            return "";
        }
    }

    /* renamed from: a */
    private String m66674a(String str, String str2, String str3, boolean z) throws JSONException, UnsupportedEncodingException {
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
            jSONObject.put("appkey", C2719a.f5341f);
        }
        if (!jSONObject.has(f5669g)) {
            jSONObject.put(f5669g, "and_lite");
        }
        if (!jSONObject.has(f5670h)) {
            jSONObject.put(f5670h, "h.a.3.7.4");
        }
        if (!jSONObject.has(f5671i) && (!this.f5683u.contains(f5672j) || !C2799o.m66521b(this.f5684v))) {
            jSONObject.put(f5671i, this.f5683u);
        }
        if (!jSONObject.has(f5673k)) {
            jSONObject.put(f5673k, this.f5682t);
        }
        if (!jSONObject.has(f5674l)) {
            jSONObject.put(f5674l, System.currentTimeMillis());
        }
        if (!jSONObject.has(f5675m)) {
            jSONObject.put(f5675m, m66670c());
        }
        String jSONObject2 = jSONObject.toString();
        if (z2) {
            jSONObject2 = "\"" + jSONObject2 + "\"";
        }
        return str2 + jSONObject2 + str3;
    }

    /* renamed from: c */
    private JSONObject m66670c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(f5676n, this.f5678p);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: c */
    private static String m66668c(String str, String str2) {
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
            return String.format("EP%s%s_%s", "1", C2799o.m66507f(String.format(locale, "%s%s%d%s", objArr)), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return C16737c.f52603s;
        }
    }

    /* renamed from: a */
    public static HashMap<String, String> m66678a(C2773a aVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (aVar != null) {
            hashMap.put("sdk_ver", "15.7.4");
            hashMap.put("app_name", aVar.f5683u);
            hashMap.put("token", aVar.f5678p);
            hashMap.put("call_type", aVar.f5680r);
            hashMap.put("ts_api_invoke", String.valueOf(aVar.f5679q));
        }
        return hashMap;
    }
}
