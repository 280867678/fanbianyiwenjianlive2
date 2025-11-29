package com.alipay.security.mobile.module.http.p022v2;

import android.content.Context;
import com.alipay.security.mobile.module.http.AbstractC1100a;
import com.alipay.security.mobile.module.http.C1104d;
import com.alipay.security.mobile.module.http.model.C1106b;
import com.alipay.security.mobile.module.http.model.C1107c;
import com.alipay.security.mobile.module.http.model.C1108d;

/* renamed from: com.alipay.security.mobile.module.http.v2.b */
/* loaded from: classes.dex */
public class C1110b implements AbstractC1109a {

    /* renamed from: a */
    private static AbstractC1109a f800a;

    /* renamed from: b */
    private static AbstractC1100a f801b;

    /* renamed from: a */
    public static AbstractC1109a m1776a(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (f800a == null) {
            f801b = C1104d.m1783a(context, str);
            f800a = new C1110b();
        }
        return f800a;
    }

    @Override // com.alipay.security.mobile.module.http.p022v2.AbstractC1109a
    /* renamed from: a */
    public C1107c mo1775a(C1108d dVar) {
        return C1106b.m1780a(f801b.mo1787a(C1106b.m1781a(dVar)));
    }

    @Override // com.alipay.security.mobile.module.http.p022v2.AbstractC1109a
    /* renamed from: a */
    public boolean mo1774a(String str) {
        return f801b.mo1785a(str);
    }
}
