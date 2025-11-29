package com.alipay.p094b.p095a.p096a.p102e.p105c;

import android.content.Context;
import com.alipay.p094b.p095a.p096a.p102e.AbstractC1410a;
import com.alipay.p094b.p095a.p096a.p102e.C1420d;
import com.alipay.p094b.p095a.p096a.p102e.p104b.C1414b;
import com.alipay.p094b.p095a.p096a.p102e.p104b.C1415c;
import com.alipay.p094b.p095a.p096a.p102e.p104b.C1416d;

/* renamed from: com.alipay.b.a.a.e.c.b */
/* loaded from: classes.dex */
public class C1419b implements AbstractC1418a {

    /* renamed from: a */
    private static AbstractC1418a f9562a;

    /* renamed from: b */
    private static AbstractC1410a f9563b;

    /* renamed from: a */
    public static AbstractC1418a m29002a(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (f9562a == null) {
            f9563b = C1420d.m28998a(context, str);
            f9562a = new C1419b();
        }
        return f9562a;
    }

    @Override // com.alipay.p094b.p095a.p096a.p102e.p105c.AbstractC1418a
    /* renamed from: a */
    public C1415c mo29001a(C1416d dVar) {
        return C1414b.m29006a(f9563b.mo29010a(C1414b.m29007a(dVar)));
    }

    @Override // com.alipay.p094b.p095a.p096a.p102e.p105c.AbstractC1418a
    /* renamed from: a */
    public boolean mo29000a(String str) {
        return f9563b.mo29008a(str);
    }
}
