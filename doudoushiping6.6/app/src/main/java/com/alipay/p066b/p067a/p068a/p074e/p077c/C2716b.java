package com.alipay.p066b.p067a.p068a.p074e.p077c;

import android.content.Context;
import com.alipay.p066b.p067a.p068a.p074e.AbstractC2707a;
import com.alipay.p066b.p067a.p068a.p074e.C2717d;
import com.alipay.p066b.p067a.p068a.p074e.p076b.C2711b;
import com.alipay.p066b.p067a.p068a.p074e.p076b.C2712c;
import com.alipay.p066b.p067a.p068a.p074e.p076b.C2713d;

/* renamed from: com.alipay.b.a.a.e.c.b */
/* loaded from: classes2.dex */
public class C2716b implements AbstractC2715a {

    /* renamed from: a */
    private static AbstractC2715a f5334a;

    /* renamed from: b */
    private static AbstractC2707a f5335b;

    /* renamed from: a */
    public static AbstractC2715a m66892a(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (f5334a == null) {
            f5335b = C2717d.m66888a(context, str);
            f5334a = new C2716b();
        }
        return f5334a;
    }

    @Override // com.alipay.p066b.p067a.p068a.p074e.p077c.AbstractC2715a
    /* renamed from: a */
    public C2712c mo66891a(C2713d dVar) {
        return C2711b.m66896a(f5335b.mo66900a(C2711b.m66897a(dVar)));
    }

    @Override // com.alipay.p066b.p067a.p068a.p074e.p077c.AbstractC2715a
    /* renamed from: a */
    public boolean mo66890a(String str) {
        return f5335b.mo66898a(str);
    }
}
