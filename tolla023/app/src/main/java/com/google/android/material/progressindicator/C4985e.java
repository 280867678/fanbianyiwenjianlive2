package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C4956n;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p179v.C2611c;

/* renamed from: com.google.android.material.progressindicator.e */
/* loaded from: classes.dex */
public final class C4985e extends AbstractC4978b {

    /* renamed from: g */
    public int f19192g;

    /* renamed from: h */
    public int f19193h;

    /* renamed from: i */
    public int f19194i;

    public C4985e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10933k);
    }

    public C4985e(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, CircularProgressIndicator.f19164p);
    }

    public C4985e(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C2575d.f11000e0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C2575d.f10998d0);
        TypedArray m10214h = C4956n.m10214h(context, attributeSet, C2583l.f11274G1, i, i2, new int[0]);
        this.f19192g = C2611c.m17651c(context, m10214h, C2583l.f11304J1, dimensionPixelSize);
        this.f19193h = C2611c.m17651c(context, m10214h, C2583l.f11294I1, dimensionPixelSize2);
        this.f19194i = m10214h.getInt(C2583l.f11284H1, 0);
        m10214h.recycle();
        mo10043e();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4978b
    /* renamed from: e */
    public void mo10043e() {
        if (this.f19192g >= this.f19167a * 2) {
            return;
        }
        throw new IllegalArgumentException("The indicatorSize (" + this.f19192g + " px) cannot be less than twice of the trackThickness (" + this.f19167a + " px).");
    }
}
