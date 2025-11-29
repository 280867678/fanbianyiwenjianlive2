package com.alipay.p101b.p102a.p103a.p109e.p112c;

import android.content.Context;
import com.alipay.p101b.p102a.p103a.p109e.AbstractC1622a;
import com.alipay.p101b.p102a.p103a.p109e.C1632d;
import com.alipay.p101b.p102a.p103a.p109e.p111b.C1626b;
import com.alipay.p101b.p102a.p103a.p109e.p111b.C1627c;
import com.alipay.p101b.p102a.p103a.p109e.p111b.C1628d;

/* renamed from: com.alipay.b.a.a.e.c.b */
/* loaded from: classes.dex */
public class C1631b implements AbstractC1630a {

    /* renamed from: a */
    private static AbstractC1630a f11092a;

    /* renamed from: b */
    private static AbstractC1622a f11093b;

    /* renamed from: a */
    public static AbstractC1630a m32846a(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (f11092a == null) {
            f11093b = C1632d.m32842a(context, str);
            f11092a = new C1631b();
        }
        return f11092a;
    }

    @Override // com.alipay.p101b.p102a.p103a.p109e.p112c.AbstractC1630a
    /* renamed from: a */
    public C1627c mo32845a(C1628d dVar) {
        return C1626b.m32850a(f11093b.mo32854a(C1626b.m32851a(dVar)));
    }

    @Override // com.alipay.p101b.p102a.p103a.p109e.p112c.AbstractC1630a
    /* renamed from: a */
    public boolean mo32844a(String str) {
        return f11093b.mo32852a(str);
    }
}
