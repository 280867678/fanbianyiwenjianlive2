package com.asha.vrlib.p102d.p104b;

import android.content.res.Resources;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.p102d.p104b.C3346e;

/* renamed from: com.asha.vrlib.d.b.b */
/* loaded from: classes2.dex */
public class C3341b extends C3342c {

    /* renamed from: a */
    private static final float f9951a = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: b */
    private static final float f9952b = 0.2f;

    public C3341b(C3346e.C3348a aVar) {
        super(aVar);
    }

    @Override // com.asha.vrlib.p102d.p104b.C3342c, com.asha.vrlib.p102d.p104b.AbstractC3345d
    /* renamed from: a */
    public boolean mo60801a(int i, int i2) {
        for (C3285b bVar : m60822c()) {
            bVar.mo60793b(bVar.m61100b() - ((i / f9951a) * 0.2f));
            bVar.mo60795a(bVar.m61105a() - ((i2 / f9951a) * 0.2f));
        }
        return false;
    }
}
