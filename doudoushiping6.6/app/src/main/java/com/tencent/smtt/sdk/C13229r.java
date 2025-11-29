package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.video.interfaces.AbstractC13302a;
import com.tencent.tbs.video.interfaces.IUserStateChangedListener;

/* renamed from: com.tencent.smtt.sdk.r */
/* loaded from: classes5.dex */
class C13229r {

    /* renamed from: e */
    private static C13229r f46278e;

    /* renamed from: a */
    C13237t f46279a;

    /* renamed from: b */
    Context f46280b;

    /* renamed from: c */
    AbstractC13302a f46281c;

    /* renamed from: d */
    IUserStateChangedListener f46282d;

    private C13229r(Context context) {
        this.f46279a = null;
        this.f46280b = context.getApplicationContext();
        this.f46279a = new C13237t(this.f46280b);
    }

    /* renamed from: a */
    public static synchronized C13229r m26835a(Context context) {
        C13229r rVar;
        synchronized (C13229r.class) {
            if (f46278e == null) {
                f46278e = new C13229r(context);
            }
            rVar = f46278e;
        }
        return rVar;
    }

    /* renamed from: a */
    public void m26837a(int i, int i2, Intent intent) {
        AbstractC13302a aVar = this.f46281c;
        if (aVar != null) {
            aVar.m26449a(i, i2, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26836a(Activity activity, int i) {
        this.f46279a.m26804a(activity, i);
    }

    /* renamed from: a */
    public boolean m26838a() {
        this.f46279a.m26806a();
        return this.f46279a.m26802b();
    }

    /* renamed from: a */
    public boolean m26834a(String str, Bundle bundle, AbstractC13302a aVar) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("videoUrl", str);
        }
        if (aVar != null) {
            this.f46279a.m26806a();
            if (!this.f46279a.m26802b()) {
                return false;
            }
            this.f46281c = aVar;
            this.f46282d = new IUserStateChangedListener() { // from class: com.tencent.smtt.sdk.r.1
                @Override // com.tencent.tbs.video.interfaces.IUserStateChangedListener
                public void onUserStateChanged() {
                    C13229r.this.f46279a.m26800c();
                }
            };
            this.f46281c.m26448a(this.f46282d);
            bundle.putInt("callMode", 3);
        } else {
            bundle.putInt("callMode", 1);
        }
        this.f46279a.m26803a(bundle, aVar == null ? null : this);
        return true;
    }
}
