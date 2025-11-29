package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.video.interfaces.AbstractC2732a;
import com.tencent.tbs.video.interfaces.IUserStateChangedListener;

/* renamed from: com.tencent.smtt.sdk.s */
/* loaded from: classes4.dex */
public class C2637s {

    /* renamed from: e */
    public static C2637s f1796e;

    /* renamed from: a */
    public C2645u f1797a;

    /* renamed from: b */
    public Context f1798b;

    /* renamed from: c */
    public AbstractC2732a f1799c;

    /* renamed from: d */
    public IUserStateChangedListener f1800d;

    public C2637s(Context context) {
        this.f1797a = null;
        this.f1798b = context.getApplicationContext();
        this.f1797a = new C2645u(this.f1798b);
    }

    /* renamed from: a */
    public static synchronized C2637s m464a(Context context) {
        C2637s sVar;
        synchronized (C2637s.class) {
            if (f1796e == null) {
                f1796e = new C2637s(context);
            }
            sVar = f1796e;
        }
        return sVar;
    }

    /* renamed from: a */
    public void m466a(int i, int i2, Intent intent) {
        AbstractC2732a aVar = this.f1799c;
        if (aVar != null) {
            aVar.m29a(i, i2, intent);
        }
    }

    /* renamed from: a */
    public void m465a(Activity activity, int i) {
        this.f1797a.m430a(activity, i);
    }

    /* renamed from: a */
    public boolean m467a() {
        this.f1797a.m432a();
        return this.f1797a.m428b();
    }

    /* renamed from: a */
    public boolean m463a(String str, Bundle bundle, AbstractC2732a aVar) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("videoUrl", str);
        }
        if (aVar != null) {
            this.f1797a.m432a();
            if (!this.f1797a.m428b()) {
                return false;
            }
            this.f1799c = aVar;
            IUserStateChangedListener iUserStateChangedListener = new IUserStateChangedListener() { // from class: com.tencent.smtt.sdk.s.1
                @Override // com.tencent.tbs.video.interfaces.IUserStateChangedListener
                public void onUserStateChanged() {
                    C2637s.this.f1797a.m426c();
                }
            };
            this.f1800d = iUserStateChangedListener;
            this.f1799c.m28a(iUserStateChangedListener);
            bundle.putInt("callMode", 3);
        } else {
            bundle.putInt("callMode", 1);
        }
        this.f1797a.m429a(bundle, aVar == null ? null : this);
        return true;
    }
}
