package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C4883n;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2587c;

/* renamed from: com.google.android.material.progressindicator.e */
/* loaded from: classes.dex */
public final class C4912e extends AbstractC4905b {

    /* renamed from: g */
    public int f19019g;

    /* renamed from: h */
    public int f19020h;

    /* renamed from: i */
    public int f19021i;

    public C4912e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10905k);
    }

    public C4912e(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, CircularProgressIndicator.f18991p);
    }

    public C4912e(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C2551d.f10972e0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C2551d.f10970d0);
        TypedArray m9304h = C4883n.m9304h(context, attributeSet, C2559l.f11246G1, i, i2, new int[0]);
        this.f19019g = C2587c.m16644c(context, m9304h, C2559l.f11276J1, dimensionPixelSize);
        this.f19020h = C2587c.m16644c(context, m9304h, C2559l.f11266I1, dimensionPixelSize2);
        this.f19021i = m9304h.getInt(C2559l.f11256H1, 0);
        m9304h.recycle();
        mo9133e();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4905b
    /* renamed from: e */
    public void mo9133e() {
        if (this.f19019g >= this.f18994a * 2) {
            return;
        }
        throw new IllegalArgumentException("The indicatorSize (" + this.f19019g + " px) cannot be less than twice of the trackThickness (" + this.f18994a + " px).");
    }
}
