package com.umeng.socialize.handler;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.umeng.socialize.handler.a */
/* loaded from: classes5.dex */
public class C16361a {

    /* renamed from: a */
    private static final String f51143a = "access_key";

    /* renamed from: b */
    private static final String f51144b = "access_secret";

    /* renamed from: c */
    private static final String f51145c = "uid";

    /* renamed from: d */
    private static final String f51146d = "expires_in";

    /* renamed from: e */
    private static final String f51147e = "access_token";

    /* renamed from: f */
    private static final String f51148f = "refresh_token";

    /* renamed from: g */
    private static final String f51149g = "expire_in";

    /* renamed from: h */
    private static final String f51150h = "expires_in";

    /* renamed from: i */
    private static final String f51151i = "userName";

    /* renamed from: j */
    private static final String f51152j = "uid";

    /* renamed from: k */
    private static final String f51153k = "isfollow";

    /* renamed from: l */
    private String f51154l;

    /* renamed from: m */
    private String f51155m;

    /* renamed from: n */
    private String f51156n;

    /* renamed from: o */
    private long f51157o;

    /* renamed from: p */
    private String f51158p;

    /* renamed from: q */
    private String f51159q;

    /* renamed from: r */
    private String f51160r = null;

    /* renamed from: s */
    private boolean f51161s;

    /* renamed from: t */
    private SharedPreferences f51162t;

    public C16361a(Context context, String str) {
        this.f51154l = null;
        this.f51155m = null;
        this.f51156n = null;
        this.f51157o = 0L;
        this.f51158p = null;
        this.f51159q = null;
        this.f51161s = false;
        this.f51162t = null;
        this.f51162t = context.getSharedPreferences(str, 0);
        this.f51154l = this.f51162t.getString(f51143a, null);
        this.f51159q = this.f51162t.getString(f51148f, null);
        this.f51155m = this.f51162t.getString(f51144b, null);
        this.f51158p = this.f51162t.getString("access_token", null);
        this.f51156n = this.f51162t.getString("uid", null);
        this.f51157o = this.f51162t.getLong("expires_in", 0L);
        this.f51161s = this.f51162t.getBoolean(f51153k, false);
    }

    /* renamed from: a */
    public C16361a m23119a(Bundle bundle) {
        this.f51158p = bundle.getString("access_token");
        this.f51159q = bundle.getString(f51148f);
        this.f51156n = bundle.getString("uid");
        if (!TextUtils.isEmpty(bundle.getString(f51149g))) {
            this.f51157o = (Long.valueOf(bundle.getString(f51149g)).longValue() * 1000) + System.currentTimeMillis();
        }
        if (!TextUtils.isEmpty(bundle.getString("expires_in"))) {
            this.f51157o = (Long.valueOf(bundle.getString("expires_in")).longValue() * 1000) + System.currentTimeMillis();
        }
        return this;
    }

    /* renamed from: a */
    public C16361a m23118a(Map<String, String> map) {
        this.f51154l = map.get(f51143a);
        this.f51155m = map.get(f51144b);
        this.f51158p = map.get("access_token");
        this.f51159q = map.get(f51148f);
        this.f51156n = map.get("uid");
        if (!TextUtils.isEmpty(map.get("expires_in"))) {
            this.f51157o = (Long.valueOf(map.get("expires_in")).longValue() * 1000) + System.currentTimeMillis();
        }
        return this;
    }

    /* renamed from: a */
    public String m23120a() {
        return TextUtils.isEmpty(this.f51158p) ? this.f51154l : this.f51158p;
    }

    /* renamed from: b */
    public String m23117b() {
        return this.f51159q;
    }

    /* renamed from: c */
    public long m23116c() {
        return this.f51157o;
    }

    /* renamed from: d */
    public String m23115d() {
        return this.f51156n;
    }

    /* renamed from: e */
    public boolean m23114e() {
        return !TextUtils.isEmpty(this.f51158p);
    }

    /* renamed from: f */
    public boolean m23113f() {
        return m23114e() && !(((this.f51157o - System.currentTimeMillis()) > 0L ? 1 : ((this.f51157o - System.currentTimeMillis()) == 0L ? 0 : -1)) <= 0);
    }

    /* renamed from: g */
    public void m23112g() {
        this.f51162t.edit().putString(f51143a, this.f51154l).putString(f51144b, this.f51155m).putString("access_token", this.f51158p).putString(f51148f, this.f51159q).putString("uid", this.f51156n).putLong("expires_in", this.f51157o).commit();
    }

    /* renamed from: h */
    public void m23111h() {
        this.f51154l = null;
        this.f51155m = null;
        this.f51158p = null;
        this.f51156n = null;
        this.f51157o = 0L;
        this.f51162t.edit().clear().commit();
    }
}
