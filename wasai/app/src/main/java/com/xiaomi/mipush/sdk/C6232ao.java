package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6501g;
import com.xiaomi.push.C6565i;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.xiaomi.mipush.sdk.ao */
/* loaded from: classes2.dex */
public class C6232ao {

    /* renamed from: b */
    private static volatile C6232ao f23846b;

    /* renamed from: a */
    String f23847a;

    /* renamed from: c */
    private Context f23848c;

    /* renamed from: d */
    private C6233a f23849d;

    /* renamed from: e */
    private Map<String, C6233a> f23850e;

    /* renamed from: com.xiaomi.mipush.sdk.ao$a */
    /* loaded from: classes2.dex */
    public static class C6233a {

        /* renamed from: a */
        public String f23851a;

        /* renamed from: b */
        public String f23852b;

        /* renamed from: c */
        public String f23853c;

        /* renamed from: d */
        public String f23854d;

        /* renamed from: e */
        public String f23855e;

        /* renamed from: f */
        public String f23856f;

        /* renamed from: g */
        public String f23857g;

        /* renamed from: h */
        public String f23858h;

        /* renamed from: i */
        public boolean f23859i = true;

        /* renamed from: j */
        public boolean f23860j = false;

        /* renamed from: k */
        public int f23861k = 1;

        /* renamed from: l */
        private Context f23862l;

        public C6233a(Context context) {
            this.f23862l = context;
        }

        /* renamed from: a */
        public static String m2941a(C6233a aVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", aVar.f23851a);
                jSONObject.put("appToken", aVar.f23852b);
                jSONObject.put("regId", aVar.f23853c);
                jSONObject.put("regSec", aVar.f23854d);
                jSONObject.put("devId", aVar.f23856f);
                jSONObject.put("vName", aVar.f23855e);
                jSONObject.put("valid", aVar.f23859i);
                jSONObject.put("paused", aVar.f23860j);
                jSONObject.put("envType", aVar.f23861k);
                jSONObject.put("regResource", aVar.f23857g);
                return jSONObject.toString();
            } catch (Throwable th) {
                AbstractC6188c.m3170a(th);
                return null;
            }
        }

        /* renamed from: d */
        private String m2933d() {
            Context context = this.f23862l;
            return C6501g.m1805a(context, context.getPackageName());
        }

        /* renamed from: a */
        public void m2942a(int i) {
            this.f23861k = i;
        }

        /* renamed from: a */
        public void m2940a(String str, String str2) {
            this.f23853c = str;
            this.f23854d = str2;
            this.f23856f = C6565i.m1335l(this.f23862l);
            this.f23855e = m2933d();
            this.f23859i = true;
        }

        /* renamed from: a */
        public void m2939a(String str, String str2, String str3) {
            this.f23851a = str;
            this.f23852b = str2;
            this.f23857g = str3;
            SharedPreferences.Editor edit = C6232ao.m2958b(this.f23862l).edit();
            edit.putString("appId", this.f23851a);
            edit.putString("appToken", str2);
            edit.putString("regResource", str3);
            edit.commit();
        }

        /* renamed from: a */
        public void m2938a(boolean z) {
            this.f23860j = z;
        }

        /* renamed from: a */
        public boolean m2943a() {
            return m2936b(this.f23851a, this.f23852b);
        }

        /* renamed from: b */
        public void m2937b() {
            C6232ao.m2958b(this.f23862l).edit().clear().commit();
            this.f23851a = null;
            this.f23852b = null;
            this.f23853c = null;
            this.f23854d = null;
            this.f23856f = null;
            this.f23855e = null;
            this.f23859i = false;
            this.f23860j = false;
            this.f23858h = null;
            this.f23861k = 1;
        }

        /* renamed from: b */
        public void m2935b(String str, String str2, String str3) {
            this.f23853c = str;
            this.f23854d = str2;
            this.f23856f = C6565i.m1335l(this.f23862l);
            this.f23855e = m2933d();
            this.f23859i = true;
            this.f23858h = str3;
            SharedPreferences.Editor edit = C6232ao.m2958b(this.f23862l).edit();
            edit.putString("regId", str);
            edit.putString("regSec", str2);
            edit.putString("devId", this.f23856f);
            edit.putString("vName", m2933d());
            edit.putBoolean("valid", true);
            edit.putString("appRegion", str3);
            edit.commit();
        }

        /* renamed from: b */
        public boolean m2936b(String str, String str2) {
            boolean equals = TextUtils.equals(this.f23851a, str);
            boolean equals2 = TextUtils.equals(this.f23852b, str2);
            boolean z = !TextUtils.isEmpty(this.f23853c);
            boolean z2 = !TextUtils.isEmpty(this.f23854d);
            boolean z3 = TextUtils.equals(this.f23856f, C6565i.m1335l(this.f23862l)) || TextUtils.equals(this.f23856f, C6565i.m1336k(this.f23862l));
            boolean z4 = equals && equals2 && z && z2 && z3;
            if (!z4) {
                AbstractC6188c.m3161f(String.format("register invalid, aid=%s;atn=%s;rid=%s;rse=%s;did=%s", Boolean.valueOf(equals), Boolean.valueOf(equals2), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)));
            }
            return z4;
        }

        /* renamed from: c */
        public void m2934c() {
            this.f23859i = false;
            C6232ao.m2958b(this.f23862l).edit().putBoolean("valid", this.f23859i).commit();
        }
    }

    private C6232ao(Context context) {
        this.f23848c = context;
        m2944o();
    }

    /* renamed from: a */
    public static C6232ao m2965a(Context context) {
        if (f23846b == null) {
            synchronized (C6232ao.class) {
                if (f23846b == null) {
                    f23846b = new C6232ao(context);
                }
            }
        }
        return f23846b;
    }

    /* renamed from: b */
    public static SharedPreferences m2958b(Context context) {
        return context.getSharedPreferences("mipush", 0);
    }

    /* renamed from: o */
    private void m2944o() {
        this.f23849d = new C6233a(this.f23848c);
        this.f23850e = new HashMap();
        SharedPreferences b = m2958b(this.f23848c);
        this.f23849d.f23851a = b.getString("appId", null);
        this.f23849d.f23852b = b.getString("appToken", null);
        this.f23849d.f23853c = b.getString("regId", null);
        this.f23849d.f23854d = b.getString("regSec", null);
        this.f23849d.f23856f = b.getString("devId", null);
        if (!TextUtils.isEmpty(this.f23849d.f23856f) && C6565i.m1357a(this.f23849d.f23856f)) {
            this.f23849d.f23856f = C6565i.m1335l(this.f23848c);
            b.edit().putString("devId", this.f23849d.f23856f).commit();
        }
        this.f23849d.f23855e = b.getString("vName", null);
        this.f23849d.f23859i = b.getBoolean("valid", true);
        this.f23849d.f23860j = b.getBoolean("paused", false);
        this.f23849d.f23861k = b.getInt("envType", 1);
        this.f23849d.f23857g = b.getString("regResource", null);
        this.f23849d.f23858h = b.getString("appRegion", null);
    }

    /* renamed from: a */
    public void m2966a(int i) {
        this.f23849d.m2942a(i);
        m2958b(this.f23848c).edit().putInt("envType", i).commit();
    }

    /* renamed from: a */
    public void m2964a(String str) {
        SharedPreferences.Editor edit = m2958b(this.f23848c).edit();
        edit.putString("vName", str);
        edit.commit();
        this.f23849d.f23855e = str;
    }

    /* renamed from: a */
    public void m2963a(String str, C6233a aVar) {
        this.f23850e.put(str, aVar);
        String a = C6233a.m2941a(aVar);
        m2958b(this.f23848c).edit().putString("hybrid_app_info_" + str, a).commit();
    }

    /* renamed from: a */
    public void m2961a(String str, String str2, String str3) {
        this.f23849d.m2939a(str, str2, str3);
    }

    /* renamed from: a */
    public void m2960a(boolean z) {
        this.f23849d.m2938a(z);
        m2958b(this.f23848c).edit().putBoolean("paused", z).commit();
    }

    /* renamed from: a */
    public boolean m2967a() {
        Context context = this.f23848c;
        return !TextUtils.equals(C6501g.m1805a(context, context.getPackageName()), this.f23849d.f23855e);
    }

    /* renamed from: a */
    public boolean m2962a(String str, String str2) {
        return this.f23849d.m2936b(str, str2);
    }

    /* renamed from: b */
    public void m2957b(String str, String str2, String str3) {
        this.f23849d.m2935b(str, str2, str3);
    }

    /* renamed from: b */
    public boolean m2959b() {
        if (this.f23849d.m2943a()) {
            return true;
        }
        AbstractC6188c.m3173a("Don't send message before initialization succeeded!");
        return false;
    }

    /* renamed from: c */
    public String m2956c() {
        return this.f23849d.f23851a;
    }

    /* renamed from: d */
    public String m2955d() {
        return this.f23849d.f23852b;
    }

    /* renamed from: e */
    public String m2954e() {
        return this.f23849d.f23853c;
    }

    /* renamed from: f */
    public String m2953f() {
        return this.f23849d.f23854d;
    }

    /* renamed from: g */
    public String m2952g() {
        return this.f23849d.f23857g;
    }

    /* renamed from: h */
    public void m2951h() {
        this.f23849d.m2937b();
    }

    /* renamed from: i */
    public boolean m2950i() {
        return this.f23849d.m2943a();
    }

    /* renamed from: j */
    public boolean m2949j() {
        return !TextUtils.isEmpty(this.f23849d.f23851a) && !TextUtils.isEmpty(this.f23849d.f23852b) && !TextUtils.isEmpty(this.f23849d.f23853c) && !TextUtils.isEmpty(this.f23849d.f23854d);
    }

    /* renamed from: k */
    public void m2948k() {
        this.f23849d.m2934c();
    }

    /* renamed from: l */
    public boolean m2947l() {
        return this.f23849d.f23860j;
    }

    /* renamed from: m */
    public int m2946m() {
        return this.f23849d.f23861k;
    }

    /* renamed from: n */
    public boolean m2945n() {
        return !this.f23849d.f23859i;
    }
}
