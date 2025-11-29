package com.asha.vrlib.p102d.p104b;

import android.content.res.Resources;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.p102d.p104b.C3346e;

/* renamed from: com.asha.vrlib.d.b.g */
/* loaded from: classes2.dex */
public class C3353g extends C3350f {

    /* renamed from: a */
    private static final float f9990a = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: b */
    private static final float f9991b = 0.2f;

    public C3353g(C3346e.C3348a aVar) {
        super(aVar);
    }

    @Override // com.asha.vrlib.p102d.p104b.C3350f, com.asha.vrlib.p102d.p104b.AbstractC3345d
    /* renamed from: a */
    public boolean mo60801a(int i, int i2) {
        for (C3285b bVar : m60822c()) {
            bVar.mo60793b(bVar.m61100b() - ((i / f9990a) * 0.2f));
            bVar.mo60795a(bVar.m61105a() - ((i2 / f9990a) * 0.2f));
        }
        return false;
    }
}
