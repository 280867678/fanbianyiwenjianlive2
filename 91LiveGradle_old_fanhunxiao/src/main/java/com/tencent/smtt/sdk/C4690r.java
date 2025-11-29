package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.video.interfaces.AbstractC4763a;
import com.tencent.tbs.video.interfaces.IUserStateChangedListener;

/* renamed from: com.tencent.smtt.sdk.r */
class C4690r {

    /* renamed from: e */
    private static C4690r f2571e;

    /* renamed from: a */
    C4698t f2572a = null;

    /* renamed from: b */
    Context f2573b;

    /* renamed from: c */
    AbstractC4763a f2574c;

    /* renamed from: d */
    IUserStateChangedListener f2575d;

    private C4690r(Context context) {
        this.f2573b = context.getApplicationContext();
        this.f2572a = new C4698t(this.f2573b);
    }

    /* renamed from: a */
    public static synchronized C4690r m2728a(Context context) {
        C4690r rVar;
        synchronized (C4690r.class) {
            if (f2571e == null) {
                f2571e = new C4690r(context);
            }
            rVar = f2571e;
        }
        return rVar;
    }

    /* renamed from: a */
    public void mo52426a(int i, int i2, Intent intent) {
        AbstractC4763a aVar = this.f2574c;
        if (aVar != null) {
            aVar.mo52653a(i, i2, intent);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52427a(Activity activity, int i) {
        this.f2572a.mo52436a(activity, i);
    }

    /* renamed from: a */
    public boolean mo52428a() {
        this.f2572a.mo52434a();
        return this.f2572a.mo52438b();
    }

    /* renamed from: a */
    public boolean mo52429a(String str, Bundle bundle, AbstractC4763a aVar) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("videoUrl", str);
        }
        if (aVar != null) {
            this.f2572a.mo52434a();
            if (!this.f2572a.mo52438b()) {
                return false;
            }
            this.f2574c = aVar;
            this.f2575d = new IUserStateChangedListener() {
                /* class com.tencent.smtt.sdk.C4690r.C46911 */

                @Override // com.tencent.tbs.video.interfaces.IUserStateChangedListener
                public void onUserStateChanged() {
                    C4690r.this.f2572a.mo52439c();
                }
            };
            this.f2574c.mo52654a(this.f2575d);
            bundle.putInt("callMode", 3);
        } else {
            bundle.putInt("callMode", 1);
        }
        this.f2572a.mo52437a(bundle, aVar == null ? null : this);
        return true;
    }
}
