package com.umeng.p412qq.handler;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

/* renamed from: com.umeng.qq.handler.UmengQQPreferences */
/* loaded from: classes5.dex */
public class UmengQQPreferences {

    /* renamed from: a */
    private static final String f50626a = "access_token";

    /* renamed from: b */
    private static final String f50627b = "openid";

    /* renamed from: c */
    private static final String f50628c = "uid";

    /* renamed from: d */
    private static final String f50629d = "unionid";

    /* renamed from: e */
    private static final String f50630e = "expires_in";

    /* renamed from: g */
    private static long f50631g;

    /* renamed from: f */
    private String f50632f;

    /* renamed from: h */
    private String f50633h;

    /* renamed from: i */
    private String f50634i;

    /* renamed from: j */
    private String f50635j;

    /* renamed from: k */
    private SharedPreferences f50636k;

    public UmengQQPreferences(Context context, String str) {
        this.f50632f = null;
        this.f50633h = null;
        this.f50634i = null;
        this.f50635j = null;
        this.f50636k = null;
        this.f50636k = context.getSharedPreferences(str + "simplify", 0);
        this.f50632f = this.f50636k.getString("access_token", null);
        this.f50633h = this.f50636k.getString("uid", null);
        f50631g = this.f50636k.getLong("expires_in", 0L);
        this.f50635j = this.f50636k.getString("openid", null);
        this.f50634i = this.f50636k.getString("unionid", null);
    }

    /* renamed from: a */
    public String m23437a() {
        return this.f50632f;
    }

    /* renamed from: a */
    public void m23435a(String str) {
        this.f50633h = str;
    }

    /* renamed from: b */
    public void m23433b(String str) {
        this.f50634i = str;
    }

    /* renamed from: b */
    public String m23434b() {
        return this.f50634i;
    }

    /* renamed from: c */
    public void m23431c(String str) {
        this.f50635j = str;
    }

    /* renamed from: a */
    public UmengQQPreferences m23436a(Bundle bundle) {
        this.f50632f = bundle.getString("access_token");
        f50631g = (Long.valueOf(bundle.getString("expires_in")).longValue() * 1000) + System.currentTimeMillis();
        this.f50635j = bundle.getString("openid");
        this.f50633h = bundle.getString("openid");
        this.f50634i = bundle.getString("unionid");
        return this;
    }

    /* renamed from: c */
    public String m23432c() {
        return this.f50633h;
    }

    /* renamed from: d */
    public boolean m23430d() {
        return this.f50632f != null && !(((f50631g - System.currentTimeMillis()) > 0L ? 1 : ((f50631g - System.currentTimeMillis()) == 0L ? 0 : -1)) <= 0);
    }

    /* renamed from: e */
    public long m23429e() {
        return f50631g;
    }

    /* renamed from: f */
    public void m23428f() {
        this.f50636k.edit().putString("access_token", this.f50632f).putLong("expires_in", f50631g).putString("uid", this.f50633h).putString("openid", this.f50635j).putString("unionid", this.f50634i).commit();
    }

    /* renamed from: g */
    public void m23427g() {
        this.f50636k.edit().clear().commit();
        this.f50632f = null;
        f50631g = 0L;
        this.f50633h = null;
    }
}
