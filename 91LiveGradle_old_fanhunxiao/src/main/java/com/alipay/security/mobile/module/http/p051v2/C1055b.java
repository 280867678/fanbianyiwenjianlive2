package com.alipay.security.mobile.module.http.p051v2;

import android.content.Context;
import com.alipay.security.mobile.module.http.AbstractC1046a;
import com.alipay.security.mobile.module.http.C1049d;
import com.alipay.security.mobile.module.http.model.C1051b;
import com.alipay.security.mobile.module.http.model.C1052c;
import com.alipay.security.mobile.module.http.model.C1053d;

/* renamed from: com.alipay.security.mobile.module.http.v2.b */
public class C1055b implements AbstractC1054a {

    /* renamed from: a */
    private static AbstractC1054a f1175a;

    /* renamed from: b */
    private static AbstractC1046a f1176b;

    /* renamed from: a */
    public static AbstractC1054a m1583a(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (f1175a == null) {
            f1176b = C1049d.m1573a(context, str);
            f1175a = new C1055b();
        }
        return f1175a;
    }

    @Override // com.alipay.security.mobile.module.http.p051v2.AbstractC1054a
    /* renamed from: a */
    public C1052c mo12810a(C1053d dVar) {
        return C1051b.m1576a(f1176b.mo12804a(C1051b.m1577a(dVar)));
    }

    @Override // com.alipay.security.mobile.module.http.p051v2.AbstractC1054a
    /* renamed from: a */
    public boolean mo12811a(String str) {
        return f1176b.mo12805a(str);
    }
}
