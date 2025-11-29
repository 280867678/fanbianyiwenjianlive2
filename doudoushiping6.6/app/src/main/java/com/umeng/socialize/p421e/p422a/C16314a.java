package com.umeng.socialize.p421e.p422a;

import android.content.Context;
import android.os.Bundle;
import com.umeng.socialize.p421e.p425d.C16323b;
import com.umeng.socialize.p421e.p426e.C16326a;

/* renamed from: com.umeng.socialize.e.a.a */
/* loaded from: classes5.dex */
public class C16314a {

    /* renamed from: a */
    private String f50927a;

    /* renamed from: b */
    private String f50928b;

    /* renamed from: c */
    private String f50929c;

    /* renamed from: d */
    private String f50930d;

    /* renamed from: e */
    private String f50931e;

    public C16314a(Context context, String str, String str2, String str3) {
        this.f50927a = "";
        this.f50928b = "";
        this.f50929c = "";
        this.f50930d = "";
        this.f50931e = "";
        this.f50927a = str;
        this.f50928b = str2;
        this.f50929c = str3;
        this.f50930d = context.getPackageName();
        this.f50931e = C16326a.m23191a(context, this.f50930d);
    }

    /* renamed from: a */
    public static C16314a m23259a(Context context, Bundle bundle) {
        return new C16314a(context, bundle.getString("appKey"), bundle.getString("redirectUri"), bundle.getString("scope"));
    }

    /* renamed from: a */
    public String m23260a() {
        return this.f50927a;
    }

    /* renamed from: b */
    public String m23258b() {
        return this.f50928b;
    }

    /* renamed from: c */
    public String m23257c() {
        return this.f50929c;
    }

    /* renamed from: d */
    public String m23256d() {
        return this.f50930d;
    }

    /* renamed from: e */
    public String m23255e() {
        return this.f50931e;
    }

    /* renamed from: f */
    public Bundle m23254f() {
        Bundle bundle = new Bundle();
        bundle.putString("appKey", this.f50927a);
        bundle.putString("redirectUri", this.f50928b);
        bundle.putString("scope", this.f50929c);
        bundle.putString(C16323b.f50955o, this.f50930d);
        bundle.putString(C16323b.f50956p, this.f50931e);
        return bundle;
    }
}
