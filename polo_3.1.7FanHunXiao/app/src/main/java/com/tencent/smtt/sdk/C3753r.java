package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.video.interfaces.AbstractC3826a;
import com.tencent.tbs.video.interfaces.IUserStateChangedListener;

/* renamed from: com.tencent.smtt.sdk.r */
/* loaded from: classes2.dex */
public class C3753r {

    /* renamed from: e */
    public static C3753r f11226e;

    /* renamed from: a */
    public C3761t f11227a;

    /* renamed from: b */
    public Context f11228b;

    /* renamed from: c */
    public AbstractC3826a f11229c;

    /* renamed from: d */
    public IUserStateChangedListener f11230d;

    public C3753r(Context context) {
        this.f11227a = null;
        this.f11228b = context.getApplicationContext();
        this.f11227a = new C3761t(this.f11228b);
    }

    /* renamed from: a */
    public static synchronized C3753r m11574a(Context context) {
        C3753r rVar;
        synchronized (C3753r.class) {
            if (f11226e == null) {
                f11226e = new C3753r(context);
            }
            rVar = f11226e;
        }
        return rVar;
    }

    /* renamed from: a */
    public void m11576a(int i, int i2, Intent intent) {
        AbstractC3826a aVar = this.f11229c;
        if (aVar != null) {
            aVar.m11189a(i, i2, intent);
        }
    }

    /* renamed from: a */
    public void m11575a(Activity activity, int i) {
        this.f11227a.m11543a(activity, i);
    }

    /* renamed from: a */
    public boolean m11577a() {
        this.f11227a.m11545a();
        return this.f11227a.m11541b();
    }

    /* renamed from: a */
    public boolean m11573a(String str, Bundle bundle, AbstractC3826a aVar) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("videoUrl", str);
        }
        if (aVar != null) {
            this.f11227a.m11545a();
            if (!this.f11227a.m11541b()) {
                return false;
            }
            this.f11229c = aVar;
            this.f11230d = new IUserStateChangedListener() { // from class: com.tencent.smtt.sdk.r.1
                @Override // com.tencent.tbs.video.interfaces.IUserStateChangedListener
                public void onUserStateChanged() {
                    C3753r.this.f11227a.m11539c();
                }
            };
            this.f11229c.m11188a(this.f11230d);
            bundle.putInt("callMode", 3);
        } else {
            bundle.putInt("callMode", 1);
        }
        this.f11227a.m11542a(bundle, aVar == null ? null : this);
        return true;
    }
}
