package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.video.interfaces.IUserStateChangedListener;
import com.tencent.tbs.video.interfaces.a;

/* loaded from: classes2.dex */
public class r {

    /* renamed from: e  reason: collision with root package name */
    public static r f7116e;

    /* renamed from: a  reason: collision with root package name */
    public t f7117a;

    /* renamed from: b  reason: collision with root package name */
    public Context f7118b;

    /* renamed from: c  reason: collision with root package name */
    public a f7119c;

    /* renamed from: d  reason: collision with root package name */
    public IUserStateChangedListener f7120d;

    public r(Context context) {
        this.f7117a = null;
        this.f7118b = context.getApplicationContext();
        this.f7117a = new t(this.f7118b);
    }

    public static synchronized r a(Context context) {
        r rVar;
        synchronized (r.class) {
            if (f7116e == null) {
                f7116e = new r(context);
            }
            rVar = f7116e;
        }
        return rVar;
    }

    public void a(int i2, int i3, Intent intent) {
        a aVar = this.f7119c;
        if (aVar != null) {
            aVar.a(i2, i3, intent);
        }
    }

    public void a(Activity activity, int i2) {
        this.f7117a.a(activity, i2);
    }

    public boolean a() {
        this.f7117a.a();
        return this.f7117a.b();
    }

    public boolean a(String str, Bundle bundle, a aVar) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("videoUrl", str);
        }
        if (aVar != null) {
            this.f7117a.a();
            if (!this.f7117a.b()) {
                return false;
            }
            this.f7119c = aVar;
            this.f7120d = new IUserStateChangedListener() { // from class: com.tencent.smtt.sdk.r.1
                @Override // com.tencent.tbs.video.interfaces.IUserStateChangedListener
                public void onUserStateChanged() {
                    r.this.f7117a.c();
                }
            };
            this.f7119c.a(this.f7120d);
            bundle.putInt("callMode", 3);
        } else {
            bundle.putInt("callMode", 1);
        }
        this.f7117a.a(bundle, aVar == null ? null : this);
        return true;
    }
}
