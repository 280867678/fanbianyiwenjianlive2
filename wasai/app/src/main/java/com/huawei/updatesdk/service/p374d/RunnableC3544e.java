package com.huawei.updatesdk.service.p374d;

import android.content.Context;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.service.p374d.C3539c;

/* renamed from: com.huawei.updatesdk.service.d.e */
/* loaded from: classes.dex */
public class RunnableC3544e implements Runnable {

    /* renamed from: a */
    private C3538b f16584a;

    /* renamed from: b */
    private Context f16585b;

    public RunnableC3544e(Context context, C3538b bVar) {
        this.f16585b = context;
        this.f16584a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C3484a.m7781a("PackageManagerRunnable", "PackageManagerRunnable run!!!!" + this.f16584a.toString());
        if (this.f16584a.m7508e() == C3539c.EnumC3541b.INSTALL) {
            C3537a.m7522a(this.f16585b, this.f16584a);
        }
    }
}
