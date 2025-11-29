package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tomatolive.library.utils.LogConstants;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16978g;
import com.xiaomi.push.C17000go;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.xiaomi.mipush.sdk.au */
/* loaded from: classes3.dex */
public class C16712au {

    /* renamed from: b */
    private static volatile C16712au f52523b;

    /* renamed from: a */
    String f52524a;

    /* renamed from: c */
    private Context f52525c;

    /* renamed from: d */
    private C16713a f52526d;

    /* renamed from: e */
    private Map<String, C16713a> f52527e;

    /* renamed from: com.xiaomi.mipush.sdk.au$a */
    /* loaded from: classes3.dex */
    public static class C16713a {

        /* renamed from: a */
        public String f52528a;

        /* renamed from: b */
        public String f52529b;

        /* renamed from: c */
        public String f52530c;

        /* renamed from: d */
        public String f52531d;

        /* renamed from: e */
        public String f52532e;

        /* renamed from: f */
        public String f52533f;

        /* renamed from: g */
        public String f52534g;

        /* renamed from: h */
        public String f52535h;

        /* renamed from: i */
        public boolean f52536i = true;

        /* renamed from: j */
        public boolean f52537j = false;

        /* renamed from: k */
        public int f52538k = 1;

        /* renamed from: l */
        private Context f52539l;

        public C16713a(Context context) {
            this.f52539l = context;
        }

        /* renamed from: a */
        public static C16713a m21756a(Context context, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                C16713a aVar = new C16713a(context);
                aVar.f52528a = jSONObject.getString(LogConstants.APP_ID);
                aVar.f52529b = jSONObject.getString("appToken");
                aVar.f52530c = jSONObject.getString("regId");
                aVar.f52531d = jSONObject.getString("regSec");
                aVar.f52533f = jSONObject.getString("devId");
                aVar.f52532e = jSONObject.getString("vName");
                aVar.f52536i = jSONObject.getBoolean("valid");
                aVar.f52537j = jSONObject.getBoolean("paused");
                aVar.f52538k = jSONObject.getInt("envType");
                aVar.f52534g = jSONObject.getString("regResource");
                return aVar;
            } catch (Throwable th) {
                AbstractC16662c.m22020a(th);
                return null;
            }
        }

        /* renamed from: a */
        public static String m21755a(C16713a aVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(LogConstants.APP_ID, aVar.f52528a);
                jSONObject.put("appToken", aVar.f52529b);
                jSONObject.put("regId", aVar.f52530c);
                jSONObject.put("regSec", aVar.f52531d);
                jSONObject.put("devId", aVar.f52533f);
                jSONObject.put("vName", aVar.f52532e);
                jSONObject.put("valid", aVar.f52536i);
                jSONObject.put("paused", aVar.f52537j);
                jSONObject.put("envType", aVar.f52538k);
                jSONObject.put("regResource", aVar.f52534g);
                return jSONObject.toString();
            } catch (Throwable th) {
                AbstractC16662c.m22020a(th);
                return null;
            }
        }

        /* renamed from: d */
        private String m21746d() {
            Context context = this.f52539l;
            return C16978g.m20456a(context, context.getPackageName());
        }

        /* renamed from: a */
        public void m21757a(int i) {
            this.f52538k = i;
        }

        /* renamed from: a */
        public void m21754a(String str, String str2) {
            this.f52530c = str;
            this.f52531d = str2;
            this.f52533f = C17000go.m20350l(this.f52539l);
            this.f52532e = m21746d();
            this.f52536i = true;
        }

        /* renamed from: a */
        public void m21753a(String str, String str2, String str3) {
            this.f52528a = str;
            this.f52529b = str2;
            this.f52534g = str3;
            SharedPreferences.Editor edit = C16712au.m21777b(this.f52539l).edit();
            edit.putString(LogConstants.APP_ID, this.f52528a);
            edit.putString("appToken", str2);
            edit.putString("regResource", str3);
            edit.commit();
        }

        /* renamed from: a */
        public void m21752a(boolean z) {
            this.f52537j = z;
        }

        /* renamed from: a */
        public boolean m21758a() {
            return m21750b(this.f52528a, this.f52529b);
        }

        /* renamed from: b */
        public void m21751b() {
            C16712au.m21777b(this.f52539l).edit().clear().commit();
            this.f52528a = null;
            this.f52529b = null;
            this.f52530c = null;
            this.f52531d = null;
            this.f52533f = null;
            this.f52532e = null;
            this.f52536i = false;
            this.f52537j = false;
            this.f52535h = null;
            this.f52538k = 1;
        }

        /* renamed from: b */
        public void m21749b(String str, String str2, String str3) {
            this.f52530c = str;
            this.f52531d = str2;
            this.f52533f = C17000go.m20350l(this.f52539l);
            this.f52532e = m21746d();
            this.f52536i = true;
            this.f52535h = str3;
            SharedPreferences.Editor edit = C16712au.m21777b(this.f52539l).edit();
            edit.putString("regId", str);
            edit.putString("regSec", str2);
            edit.putString("devId", this.f52533f);
            edit.putString("vName", m21746d());
            edit.putBoolean("valid", true);
            edit.putString("appRegion", str3);
            edit.commit();
        }

        /* renamed from: b */
        public boolean m21750b(String str, String str2) {
            boolean equals = TextUtils.equals(this.f52528a, str);
            boolean equals2 = TextUtils.equals(this.f52529b, str2);
            boolean z = !TextUtils.isEmpty(this.f52530c);
            boolean z2 = !TextUtils.isEmpty(this.f52531d);
            boolean z3 = TextUtils.equals(this.f52533f, C17000go.m20350l(this.f52539l)) || TextUtils.equals(this.f52533f, C17000go.m20351k(this.f52539l));
            boolean z4 = equals && equals2 && z && z2 && z3;
            if (!z4) {
                AbstractC16662c.m22011f(String.format("register invalid, aid=%s;atn=%s;rid=%s;rse=%s;did=%s", Boolean.valueOf(equals), Boolean.valueOf(equals2), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)));
            }
            return z4;
        }

        /* renamed from: c */
        public void m21748c() {
            this.f52536i = false;
            C16712au.m21777b(this.f52539l).edit().putBoolean("valid", this.f52536i).commit();
        }

        /* renamed from: c */
        public void m21747c(String str, String str2, String str3) {
            this.f52528a = str;
            this.f52529b = str2;
            this.f52534g = str3;
        }
    }

    private C16712au(Context context) {
        this.f52525c = context;
        m21759p();
    }

    /* renamed from: a */
    public static C16712au m21784a(Context context) {
        if (f52523b == null) {
            synchronized (C16712au.class) {
                if (f52523b == null) {
                    f52523b = new C16712au(context);
                }
            }
        }
        return f52523b;
    }

    /* renamed from: b */
    public static SharedPreferences m21777b(Context context) {
        return context.getSharedPreferences("mipush", 0);
    }

    /* renamed from: p */
    private void m21759p() {
        this.f52526d = new C16713a(this.f52525c);
        this.f52527e = new HashMap();
        SharedPreferences b = m21777b(this.f52525c);
        this.f52526d.f52528a = b.getString(LogConstants.APP_ID, null);
        this.f52526d.f52529b = b.getString("appToken", null);
        this.f52526d.f52530c = b.getString("regId", null);
        this.f52526d.f52531d = b.getString("regSec", null);
        this.f52526d.f52533f = b.getString("devId", null);
        if (!TextUtils.isEmpty(this.f52526d.f52533f) && C17000go.m20372a(this.f52526d.f52533f)) {
            this.f52526d.f52533f = C17000go.m20350l(this.f52525c);
            b.edit().putString("devId", this.f52526d.f52533f).commit();
        }
        this.f52526d.f52532e = b.getString("vName", null);
        this.f52526d.f52536i = b.getBoolean("valid", true);
        this.f52526d.f52537j = b.getBoolean("paused", false);
        this.f52526d.f52538k = b.getInt("envType", 1);
        this.f52526d.f52534g = b.getString("regResource", null);
        this.f52526d.f52535h = b.getString("appRegion", null);
    }

    /* renamed from: a */
    public void m21785a(int i) {
        this.f52526d.m21757a(i);
        m21777b(this.f52525c).edit().putInt("envType", i).commit();
    }

    /* renamed from: a */
    public void m21783a(String str) {
        SharedPreferences.Editor edit = m21777b(this.f52525c).edit();
        edit.putString("vName", str);
        edit.commit();
        this.f52526d.f52532e = str;
    }

    /* renamed from: a */
    public void m21782a(String str, C16713a aVar) {
        this.f52527e.put(str, aVar);
        String a = C16713a.m21755a(aVar);
        m21777b(this.f52525c).edit().putString("hybrid_app_info_" + str, a).commit();
    }

    /* renamed from: a */
    public void m21780a(String str, String str2, String str3) {
        this.f52526d.m21753a(str, str2, str3);
    }

    /* renamed from: a */
    public void m21779a(boolean z) {
        this.f52526d.m21752a(z);
        m21777b(this.f52525c).edit().putBoolean("paused", z).commit();
    }

    /* renamed from: a */
    public boolean m21786a() {
        Context context = this.f52525c;
        return !TextUtils.equals(C16978g.m20456a(context, context.getPackageName()), this.f52526d.f52532e);
    }

    /* renamed from: a */
    public boolean m21781a(String str, String str2) {
        return this.f52526d.m21750b(str, str2);
    }

    /* renamed from: b */
    public C16713a m21776b(String str) {
        if (this.f52527e.containsKey(str)) {
            return this.f52527e.get(str);
        }
        String str2 = "hybrid_app_info_" + str;
        SharedPreferences b = m21777b(this.f52525c);
        if (!b.contains(str2)) {
            return null;
        }
        C16713a a = C16713a.m21756a(this.f52525c, b.getString(str2, ""));
        this.f52527e.put(str2, a);
        return a;
    }

    /* renamed from: b */
    public void m21775b(String str, String str2, String str3) {
        this.f52526d.m21749b(str, str2, str3);
    }

    /* renamed from: b */
    public boolean m21778b() {
        if (this.f52526d.m21758a()) {
            return true;
        }
        AbstractC16662c.m22023a("Don't send message before initialization succeeded!");
        return false;
    }

    /* renamed from: c */
    public String m21774c() {
        return this.f52526d.f52528a;
    }

    /* renamed from: c */
    public void m21773c(String str) {
        this.f52527e.remove(str);
        m21777b(this.f52525c).edit().remove("hybrid_app_info_" + str).commit();
    }

    /* renamed from: c */
    public boolean m21772c(String str, String str2, String str3) {
        C16713a b = m21776b(str3);
        return b != null && TextUtils.equals(str, b.f52528a) && TextUtils.equals(str2, b.f52529b);
    }

    /* renamed from: d */
    public String m21771d() {
        return this.f52526d.f52529b;
    }

    /* renamed from: e */
    public String m21770e() {
        return this.f52526d.f52530c;
    }

    /* renamed from: f */
    public String m21769f() {
        return this.f52526d.f52531d;
    }

    /* renamed from: g */
    public String m21768g() {
        return this.f52526d.f52534g;
    }

    /* renamed from: h */
    public String m21767h() {
        return this.f52526d.f52535h;
    }

    /* renamed from: i */
    public void m21766i() {
        this.f52526d.m21751b();
    }

    /* renamed from: j */
    public boolean m21765j() {
        return this.f52526d.m21758a();
    }

    /* renamed from: k */
    public boolean m21764k() {
        return !TextUtils.isEmpty(this.f52526d.f52528a) && !TextUtils.isEmpty(this.f52526d.f52529b) && !TextUtils.isEmpty(this.f52526d.f52530c) && !TextUtils.isEmpty(this.f52526d.f52531d);
    }

    /* renamed from: l */
    public void m21763l() {
        this.f52526d.m21748c();
    }

    /* renamed from: m */
    public boolean m21762m() {
        return this.f52526d.f52537j;
    }

    /* renamed from: n */
    public int m21761n() {
        return this.f52526d.f52538k;
    }

    /* renamed from: o */
    public boolean m21760o() {
        return !this.f52526d.f52536i;
    }
}
