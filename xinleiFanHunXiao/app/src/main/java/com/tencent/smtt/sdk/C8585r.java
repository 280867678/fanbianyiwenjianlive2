package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.video.interfaces.AbstractC8658a;
import com.tencent.tbs.video.interfaces.IUserStateChangedListener;

/* renamed from: com.tencent.smtt.sdk.r */
/* loaded from: classes12.dex */
class C8585r {

    /* renamed from: e */
    private static C8585r f3823e;

    /* renamed from: a */
    C8593t f3824a;

    /* renamed from: b */
    Context f3825b;

    /* renamed from: c */
    AbstractC8658a f3826c;

    /* renamed from: d */
    IUserStateChangedListener f3827d;

    private C8585r(Context context) {
        this.f3824a = null;
        this.f3825b = context.getApplicationContext();
        this.f3824a = new C8593t(this.f3825b);
    }

    /* renamed from: a */
    public static synchronized C8585r m761a(Context context) {
        C8585r rVar;
        synchronized (C8585r.class) {
            if (f3823e == null) {
                f3823e = new C8585r(context);
            }
            rVar = f3823e;
        }
        return rVar;
    }

    /* renamed from: a */
    public void m763a(int i, int i2, Intent intent) {
        AbstractC8658a aVar = this.f3826c;
        if (aVar != null) {
            aVar.m376a(i, i2, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m762a(Activity activity, int i) {
        this.f3824a.m730a(activity, i);
    }

    /* renamed from: a */
    public boolean m764a() {
        this.f3824a.m732a();
        return this.f3824a.m728b();
    }

    /* renamed from: a */
    public boolean m760a(String str, Bundle bundle, AbstractC8658a aVar) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("videoUrl", str);
        }
        if (aVar != null) {
            this.f3824a.m732a();
            if (!this.f3824a.m728b()) {
                return false;
            }
            this.f3826c = aVar;
            this.f3827d = new IUserStateChangedListener() { // from class: com.tencent.smtt.sdk.r.1
                @Override // com.tencent.tbs.video.interfaces.IUserStateChangedListener
                public void onUserStateChanged() {
                    C8585r.this.f3824a.m726c();
                }
            };
            this.f3826c.m375a(this.f3827d);
            bundle.putInt("callMode", 3);
        } else {
            bundle.putInt("callMode", 1);
        }
        this.f3824a.m729a(bundle, aVar == null ? null : this);
        return true;
    }
}
