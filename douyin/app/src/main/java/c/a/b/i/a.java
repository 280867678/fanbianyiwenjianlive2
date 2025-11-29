package c.a.b.i;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.app.c.b;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.l;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a {
    public static final String j = "\"&";
    public static final String k = "&";
    public static final String l = "bizcontext=\"";
    public static final String m = "bizcontext=";
    public static final String n = "\"";
    public static final String o = "appkey";
    public static final String p = "ty";
    public static final String q = "sv";
    public static final String r = "an";
    public static final String s = "setting";
    public static final String t = "av";
    public static final String u = "sdk_start_time";
    public static final String v = "extInfo";
    public static final String w = "ap_link_token";
    public static final String x = "act_info";
    public static final String y = "UTF-8";

    /* renamed from: a  reason: collision with root package name */
    private String f2632a;

    /* renamed from: b  reason: collision with root package name */
    private String f2633b;

    /* renamed from: c  reason: collision with root package name */
    private Context f2634c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2635d;
    public final long e = SystemClock.elapsedRealtime();
    public final int f = l.d();
    public final String g;
    private final ActivityInfo h;
    public final b i;

    public a(Context context, String str, String str2) {
        String str3;
        this.f2632a = "";
        this.f2633b = "";
        this.f2634c = null;
        boolean isEmpty = TextUtils.isEmpty(str2);
        this.i = new b(context, isEmpty);
        this.f2635d = c(str, this.f2633b);
        this.h = l.h(context);
        this.g = str2;
        if (!isEmpty) {
            com.alipay.sdk.app.c.a.b(this, b.l, "eptyp", str2 + "|" + this.f2635d);
            if (this.h != null) {
                str3 = this.h.name + "|" + this.h.launchMode;
            } else {
                str3 = "null";
            }
            com.alipay.sdk.app.c.a.b(this, b.l, "actInfo", str3);
            com.alipay.sdk.app.c.a.b(this, b.l, NotificationCompat.p0, l.a(this));
        }
        try {
            this.f2634c = context.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f2632a = packageInfo.versionName;
            this.f2633b = packageInfo.packageName;
        } catch (Exception e) {
            e.a(e);
        }
        if (!isEmpty) {
            com.alipay.sdk.app.c.a.a(this, b.l, "u" + l.d());
            com.alipay.sdk.app.c.a.b(this, b.l, b.U, "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.app.c.a.a(context, this, str, this.f2635d);
        }
        if (!isEmpty && c.a.b.d.a.p().n()) {
            c.a.b.d.a.p().a(this, this.f2634c);
        }
    }

    public static a d() {
        return null;
    }

    private String d(String str) {
        try {
            String a2 = a(str, j, l);
            if (TextUtils.isEmpty(a2)) {
                return str + k + b(l, "\"");
            }
            if (!a2.endsWith("\"")) {
                a2 = a2 + "\"";
            }
            int indexOf = str.indexOf(a2);
            return str.substring(0, indexOf) + a(a2, l, "\"", false) + str.substring(indexOf + a2.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    private JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(w, this.f2635d);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public String a() {
        return this.f2633b;
    }

    public String b() {
        return this.f2632a;
    }

    public Context c() {
        return this.f2634c;
    }

    private boolean b(String str) {
        return !str.contains(j);
    }

    private String c(String str) {
        try {
            String a2 = a(str, k, m);
            if (TextUtils.isEmpty(a2)) {
                str = str + k + b(m, "");
            } else {
                int indexOf = str.indexOf(a2);
                str = str.substring(0, indexOf) + a(a2, m, "", true) + str.substring(indexOf + a2.length());
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    public String a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) {
            return str;
        }
        if (b(str)) {
            return c(str);
        }
        return d(str);
    }

    /* renamed from: c.a.b.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0092a {

        /* renamed from: a  reason: collision with root package name */
        private static final HashMap<UUID, a> f2636a = new HashMap<>();

        /* renamed from: b  reason: collision with root package name */
        private static final HashMap<String, a> f2637b = new HashMap<>();

        /* renamed from: c  reason: collision with root package name */
        private static final String f2638c = "i_uuid_b_c";

        public static void a(a aVar, Intent intent) {
            if (aVar != null && intent != null) {
                UUID randomUUID = UUID.randomUUID();
                f2636a.put(randomUUID, aVar);
                intent.putExtra(f2638c, randomUUID);
            }
        }

        public static a a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra(f2638c);
            if (serializableExtra instanceof UUID) {
                return f2636a.remove((UUID) serializableExtra);
            }
            return null;
        }

        public static void a(a aVar, String str) {
            if (aVar != null && !TextUtils.isEmpty(str)) {
                f2637b.put(str, aVar);
            }
        }

        public static a a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return f2637b.remove(str);
        }
    }

    private String b(String str, String str2) throws JSONException, UnsupportedEncodingException {
        String a2 = a("", "");
        return str + a2 + str2;
    }

    private String a(String str, String str2, String str3) {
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

    private static String c(String str, String str2) {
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
            return String.format("EP%s%s_%s", "1", l.f(String.format(locale, "%s%s%d%s", objArr)), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return "-";
        }
    }

    public String a(String str, String str2) {
        String str3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(o, c.a.b.c.a.f);
            jSONObject.put(p, "and_lite");
            jSONObject.put(q, "h.a.3.7.7");
            if (!this.f2633b.contains(s) || !l.b(this.f2634c)) {
                jSONObject.put(r, this.f2633b);
            }
            jSONObject.put(t, this.f2632a);
            jSONObject.put(u, System.currentTimeMillis());
            jSONObject.put(v, e());
            if (this.h != null) {
                str3 = this.h.name + "|" + this.h.launchMode;
            } else {
                str3 = "null";
            }
            jSONObject.put(x, str3);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(str, str2);
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            e.a(th);
            return "";
        }
    }

    private String a(String str, String str2, String str3, boolean z) throws JSONException, UnsupportedEncodingException {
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
        if (!jSONObject.has(o)) {
            jSONObject.put(o, c.a.b.c.a.f);
        }
        if (!jSONObject.has(p)) {
            jSONObject.put(p, "and_lite");
        }
        if (!jSONObject.has(q)) {
            jSONObject.put(q, "h.a.3.7.7");
        }
        if (!jSONObject.has(r) && (!this.f2633b.contains(s) || !l.b(this.f2634c))) {
            jSONObject.put(r, this.f2633b);
        }
        if (!jSONObject.has(t)) {
            jSONObject.put(t, this.f2632a);
        }
        if (!jSONObject.has(u)) {
            jSONObject.put(u, System.currentTimeMillis());
        }
        if (!jSONObject.has(v)) {
            jSONObject.put(v, e());
        }
        String jSONObject2 = jSONObject.toString();
        if (z2) {
            jSONObject2 = "\"" + jSONObject2 + "\"";
        }
        return str2 + jSONObject2 + str3;
    }

    public static HashMap<String, String> a(a aVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (aVar != null) {
            hashMap.put("sdk_ver", "15.7.7");
            hashMap.put("app_name", aVar.f2633b);
            hashMap.put("token", aVar.f2635d);
            hashMap.put("call_type", aVar.g);
            hashMap.put("ts_api_invoke", String.valueOf(aVar.e));
        }
        return hashMap;
    }
}
