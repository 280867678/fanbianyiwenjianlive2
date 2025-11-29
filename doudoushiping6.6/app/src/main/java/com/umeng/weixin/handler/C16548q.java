package com.umeng.weixin.handler;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.weixin.handler.q */
/* loaded from: classes5.dex */
public class C16548q {

    /* renamed from: a */
    private static final String f51961a = "access_token";

    /* renamed from: b */
    private static final String f51962b = "expires_in";

    /* renamed from: c */
    private static final String f51963c = "refresh_token";

    /* renamed from: d */
    private static final String f51964d = "rt_expires_in";

    /* renamed from: e */
    private static final String f51965e = "openid";

    /* renamed from: f */
    private static final String f51966f = "unionid";

    /* renamed from: g */
    private static final String f51967g = "expires_in";

    /* renamed from: h */
    private SharedPreferences f51968h;

    /* renamed from: i */
    private String f51969i;

    /* renamed from: j */
    private String f51970j;

    /* renamed from: k */
    private String f51971k;

    /* renamed from: l */
    private long f51972l;

    /* renamed from: m */
    private String f51973m;

    /* renamed from: n */
    private long f51974n;

    public C16548q(Context context, String str) {
        this.f51968h = null;
        this.f51968h = context.getSharedPreferences(str + "simple", 0);
        this.f51969i = this.f51968h.getString("unionid", null);
        this.f51970j = this.f51968h.getString("openid", null);
        this.f51971k = this.f51968h.getString("access_token", null);
        this.f51972l = this.f51968h.getLong("expires_in", 0L);
        this.f51973m = this.f51968h.getString(f51963c, null);
        this.f51974n = this.f51968h.getLong(f51964d, 0L);
    }

    /* renamed from: a */
    public C16548q m22417a(Bundle bundle) {
        this.f51969i = bundle.getString("unionid");
        this.f51970j = bundle.getString("openid");
        this.f51971k = bundle.getString("access_token");
        this.f51973m = bundle.getString(f51963c);
        String string = bundle.getString("expires_in");
        if (!TextUtils.isEmpty(string)) {
            this.f51972l = (Long.valueOf(string).longValue() * 1000) + System.currentTimeMillis();
        }
        long j = bundle.getLong("refresh_token_expires");
        if (j != 0) {
            this.f51974n = (j * 1000) + System.currentTimeMillis();
        }
        m22407k();
        return this;
    }

    /* renamed from: a */
    public String m22418a() {
        return this.f51969i;
    }

    /* renamed from: b */
    public String m22416b() {
        return this.f51970j;
    }

    /* renamed from: c */
    public String m22415c() {
        return this.f51973m;
    }

    /* renamed from: d */
    public Map m22414d() {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", this.f51971k);
        hashMap.put("unionid", this.f51969i);
        hashMap.put("openid", this.f51970j);
        hashMap.put(f51963c, this.f51973m);
        hashMap.put("expires_in", String.valueOf(this.f51972l));
        return hashMap;
    }

    /* renamed from: e */
    public boolean m22413e() {
        return !TextUtils.isEmpty(this.f51971k) && !(((this.f51972l - System.currentTimeMillis()) > 0L ? 1 : ((this.f51972l - System.currentTimeMillis()) == 0L ? 0 : -1)) <= 0);
    }

    /* renamed from: f */
    public String m22412f() {
        return this.f51971k;
    }

    /* renamed from: g */
    public long m22411g() {
        return this.f51972l;
    }

    /* renamed from: h */
    public boolean m22410h() {
        return !TextUtils.isEmpty(this.f51973m) && !(((this.f51974n - System.currentTimeMillis()) > 0L ? 1 : ((this.f51974n - System.currentTimeMillis()) == 0L ? 0 : -1)) <= 0);
    }

    /* renamed from: i */
    public boolean m22409i() {
        return !TextUtils.isEmpty(m22412f());
    }

    /* renamed from: j */
    public void m22408j() {
        this.f51968h.edit().clear().commit();
        this.f51973m = "";
        this.f51971k = "";
    }

    /* renamed from: k */
    public void m22407k() {
        this.f51968h.edit().putString("unionid", this.f51969i).putString("openid", this.f51970j).putString("access_token", this.f51971k).putString(f51963c, this.f51973m).putLong(f51964d, this.f51974n).putLong("expires_in", this.f51972l).commit();
    }
}
