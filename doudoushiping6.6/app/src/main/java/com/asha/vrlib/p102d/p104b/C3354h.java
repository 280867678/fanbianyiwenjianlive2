package com.asha.vrlib.p102d.p104b;

import android.content.Context;
import android.content.res.Resources;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.p102d.p104b.C3346e;

/* renamed from: com.asha.vrlib.d.b.h */
/* loaded from: classes2.dex */
public class C3354h extends AbstractC3340a {

    /* renamed from: a */
    private static final float f9992a = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: b */
    private static final float f9993b = 0.2f;

    /* renamed from: c */
    private static final String f9994c = "TouchStrategy";

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: b */
    public void mo60769b(Context context) {
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: c */
    public boolean mo60768c(Context context) {
        return true;
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: d */
    public void mo60799d(Context context) {
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: e */
    public void mo60798e(Context context) {
    }

    @Override // com.asha.vrlib.p102d.p104b.AbstractC3345d
    /* renamed from: f */
    public void mo60800f(Context context) {
    }

    public C3354h(C3346e.C3348a aVar) {
        super(aVar);
    }

    @Override // com.asha.vrlib.p102d.p104b.AbstractC3345d
    /* renamed from: a */
    public boolean mo60801a(int i, int i2) {
        for (C3285b bVar : m60822c()) {
            bVar.mo60793b(bVar.m61100b() - ((i / f9992a) * 0.2f));
            bVar.mo60795a(bVar.m61105a() - ((i2 / f9992a) * 0.2f));
        }
        return false;
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: a */
    public void mo60772a(Context context) {
        for (C3285b bVar : m60822c()) {
            bVar.m61090l();
        }
    }
}
