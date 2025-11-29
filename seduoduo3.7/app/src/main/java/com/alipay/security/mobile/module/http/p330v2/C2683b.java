package com.alipay.security.mobile.module.http.p330v2;

import android.content.Context;
import com.alipay.security.mobile.module.http.AbstractC2673a;
import com.alipay.security.mobile.module.http.C2677d;
import com.alipay.security.mobile.module.http.model.C2679b;
import com.alipay.security.mobile.module.http.model.C2680c;
import com.alipay.security.mobile.module.http.model.C2681d;

/* renamed from: com.alipay.security.mobile.module.http.v2.b */
/* loaded from: classes.dex */
public class C2683b implements AbstractC2682a {

    /* renamed from: a */
    public static AbstractC2682a f9080a;

    /* renamed from: b */
    public static AbstractC2673a f9081b;

    /* renamed from: a */
    public static AbstractC2682a m35206a(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (f9080a == null) {
            f9081b = C2677d.m35213a(context, str);
            f9080a = new C2683b();
        }
        return f9080a;
    }

    @Override // com.alipay.security.mobile.module.http.p330v2.AbstractC2682a
    /* renamed from: a */
    public C2680c mo35205a(C2681d dVar) {
        return C2679b.m35210a(f9081b.mo35217a(C2679b.m35211a(dVar)));
    }

    @Override // com.alipay.security.mobile.module.http.p330v2.AbstractC2682a
    /* renamed from: a */
    public boolean mo35204a(String str) {
        return f9081b.mo35215a(str);
    }
}
