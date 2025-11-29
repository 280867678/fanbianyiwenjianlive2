package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.video.interfaces.AbstractC4913a;
import com.tencent.tbs.video.interfaces.IUserStateChangedListener;

/* renamed from: com.tencent.smtt.sdk.p */
/* loaded from: classes2.dex */
public class C4840p {

    /* renamed from: e */
    public static C4840p f33588e;

    /* renamed from: a */
    public C4843r f33589a;

    /* renamed from: b */
    public Context f33590b;

    /* renamed from: c */
    public AbstractC4913a f33591c;

    /* renamed from: d */
    public IUserStateChangedListener f33592d;

    public C4840p(Context context) {
        this.f33589a = null;
        this.f33590b = context.getApplicationContext();
        this.f33589a = new C4843r(this.f33590b);
    }

    /* renamed from: a */
    public static synchronized C4840p m7851a(Context context) {
        C4840p pVar;
        synchronized (C4840p.class) {
            if (f33588e == null) {
                f33588e = new C4840p(context);
            }
            pVar = f33588e;
        }
        return pVar;
    }

    /* renamed from: a */
    public void m7853a(int i, int i2, Intent intent) {
        AbstractC4913a aVar = this.f33591c;
        if (aVar != null) {
            aVar.m7471a(i, i2, intent);
        }
    }

    /* renamed from: a */
    public void m7852a(Activity activity, int i) {
        this.f33589a.m7845a(activity, i);
    }

    /* renamed from: a */
    public boolean m7854a() {
        this.f33589a.m7847a();
        return this.f33589a.m7843b();
    }

    /* renamed from: a */
    public boolean m7850a(String str, Bundle bundle, AbstractC4913a aVar) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("videoUrl", str);
        }
        if (aVar != null) {
            this.f33589a.m7847a();
            if (!this.f33589a.m7843b()) {
                return false;
            }
            this.f33591c = aVar;
            this.f33592d = new IUserStateChangedListener() { // from class: com.tencent.smtt.sdk.p.1
                @Override // com.tencent.tbs.video.interfaces.IUserStateChangedListener
                public void onUserStateChanged() {
                    C4840p.this.f33589a.m7841c();
                }
            };
            this.f33591c.m7470a(this.f33592d);
            bundle.putInt("callMode", 3);
        } else {
            bundle.putInt("callMode", 1);
        }
        this.f33589a.m7844a(bundle, aVar == null ? null : this);
        return true;
    }
}
