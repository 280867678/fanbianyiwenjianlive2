package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.video.interfaces.IUserStateChangedListener;
import com.tencent.tbs.video.interfaces.a;

/* loaded from: classes3.dex */
class r {
    private static r e;

    /* renamed from: a  reason: collision with root package name */
    t f890a;

    /* renamed from: b  reason: collision with root package name */
    Context f891b;
    a c;
    IUserStateChangedListener d;

    private r(Context context) {
        this.f890a = null;
        this.f891b = context.getApplicationContext();
        this.f890a = new t(this.f891b);
    }

    public static synchronized r a(Context context) {
        r rVar;
        synchronized (r.class) {
            if (e == null) {
                e = new r(context);
            }
            rVar = e;
        }
        return rVar;
    }

    public void a(int i, int i2, Intent intent) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(i, i2, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Activity activity, int i) {
        this.f890a.a(activity, i);
    }

    public boolean a() {
        this.f890a.a();
        return this.f890a.b();
    }

    public boolean a(String str, Bundle bundle, a aVar) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("videoUrl", str);
        }
        if (aVar != null) {
            this.f890a.a();
            if (!this.f890a.b()) {
                return false;
            }
            this.c = aVar;
            this.d = new IUserStateChangedListener() { // from class: com.tencent.smtt.sdk.r.1
                @Override // com.tencent.tbs.video.interfaces.IUserStateChangedListener
                public void onUserStateChanged() {
                    r.this.f890a.c();
                }
            };
            this.c.a(this.d);
            bundle.putInt("callMode", 3);
        } else {
            bundle.putInt("callMode", 1);
        }
        this.f890a.a(bundle, aVar == null ? null : this);
        return true;
    }
}
