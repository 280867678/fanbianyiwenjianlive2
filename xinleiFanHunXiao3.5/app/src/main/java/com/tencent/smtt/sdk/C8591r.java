package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.video.interfaces.AbstractC8664a;
import com.tencent.tbs.video.interfaces.IUserStateChangedListener;

/* renamed from: com.tencent.smtt.sdk.r */
/* loaded from: classes9.dex */
class C8591r {

    /* renamed from: e */
    private static C8591r f3821e;

    /* renamed from: a */
    C8599t f3822a;

    /* renamed from: b */
    Context f3823b;

    /* renamed from: c */
    AbstractC8664a f3824c;

    /* renamed from: d */
    IUserStateChangedListener f3825d;

    private C8591r(Context context) {
        this.f3822a = null;
        this.f3823b = context.getApplicationContext();
        this.f3822a = new C8599t(this.f3823b);
    }

    /* renamed from: a */
    public static synchronized C8591r m634a(Context context) {
        C8591r rVar;
        synchronized (C8591r.class) {
            if (f3821e == null) {
                f3821e = new C8591r(context);
            }
            rVar = f3821e;
        }
        return rVar;
    }

    /* renamed from: a */
    public void m636a(int i, int i2, Intent intent) {
        AbstractC8664a aVar = this.f3824c;
        if (aVar != null) {
            aVar.m249a(i, i2, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m635a(Activity activity, int i) {
        this.f3822a.m603a(activity, i);
    }

    /* renamed from: a */
    public boolean m637a() {
        this.f3822a.m605a();
        return this.f3822a.m601b();
    }

    /* renamed from: a */
    public boolean m633a(String str, Bundle bundle, AbstractC8664a aVar) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("videoUrl", str);
        }
        if (aVar != null) {
            this.f3822a.m605a();
            if (!this.f3822a.m601b()) {
                return false;
            }
            this.f3824c = aVar;
            this.f3825d = new IUserStateChangedListener() { // from class: com.tencent.smtt.sdk.r.1
                @Override // com.tencent.tbs.video.interfaces.IUserStateChangedListener
                public void onUserStateChanged() {
                    C8591r.this.f3822a.m599c();
                }
            };
            this.f3824c.m248a(this.f3825d);
            bundle.putInt("callMode", 3);
        } else {
            bundle.putInt("callMode", 1);
        }
        this.f3822a.m602a(bundle, aVar == null ? null : this);
        return true;
    }
}
