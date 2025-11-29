package com.umeng.socialize.p421e.p425d;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: com.umeng.socialize.e.d.a */
/* loaded from: classes5.dex */
public abstract class AbstractC16322a {

    /* renamed from: a */
    public static final int f50941a = 1;

    /* renamed from: b */
    public static final int f50942b = 2;

    /* renamed from: c */
    public static final int f50943c = 3;

    /* renamed from: d */
    public static final String f50944d = "key_launcher";

    /* renamed from: e */
    protected static final String f50945e = "key_url";

    /* renamed from: f */
    protected static final String f50946f = "key_specify_title";

    /* renamed from: g */
    protected Context f50947g;

    /* renamed from: h */
    protected String f50948h;

    /* renamed from: i */
    protected String f50949i;

    public AbstractC16322a(Context context) {
        this.f50947g = context.getApplicationContext();
    }

    /* renamed from: a */
    public Bundle m23245a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.f50948h)) {
            bundle.putString(f50945e, this.f50948h);
        }
        if (!TextUtils.isEmpty(this.f50949i)) {
            bundle.putString(f50946f, this.f50949i);
        }
        mo23230c(bundle);
        return bundle;
    }

    /* renamed from: a */
    public abstract void mo23238a(Activity activity, int i);

    /* renamed from: a */
    public void m23244a(Bundle bundle) {
        this.f50948h = bundle.getString(f50945e);
        this.f50949i = bundle.getString(f50946f);
        mo23231b(bundle);
    }

    /* renamed from: a */
    public void m23243a(String str) {
        this.f50948h = str;
    }

    /* renamed from: b */
    public String m23242b() {
        return this.f50948h;
    }

    /* renamed from: b */
    protected abstract void mo23231b(Bundle bundle);

    /* renamed from: b */
    public void m23241b(String str) {
        this.f50949i = str;
    }

    /* renamed from: c */
    public String m23240c() {
        return this.f50949i;
    }

    /* renamed from: c */
    protected abstract void mo23230c(Bundle bundle);
}
