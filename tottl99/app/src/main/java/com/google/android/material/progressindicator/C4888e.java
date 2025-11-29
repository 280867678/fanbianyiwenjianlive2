package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C4859n;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2569c;

/* renamed from: com.google.android.material.progressindicator.e */
/* loaded from: classes.dex */
public final class C4888e extends AbstractC4881b {

    /* renamed from: g */
    public int f19006g;

    /* renamed from: h */
    public int f19007h;

    /* renamed from: i */
    public int f19008i;

    public C4888e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10899k);
    }

    public C4888e(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, CircularProgressIndicator.f18978p);
    }

    public C4888e(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C2533d.f10966e0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C2533d.f10964d0);
        TypedArray m21717h = C4859n.m21717h(context, attributeSet, C2541l.f11240G1, i, i2, new int[0]);
        this.f19006g = C2569c.m12775c(context, m21717h, C2541l.f11270J1, dimensionPixelSize);
        this.f19007h = C2569c.m12775c(context, m21717h, C2541l.f11260I1, dimensionPixelSize2);
        this.f19008i = m21717h.getInt(C2541l.f11250H1, 0);
        m21717h.recycle();
        mo17685e();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4881b
    /* renamed from: e */
    public void mo17685e() {
        if (this.f19006g >= this.f18981a * 2) {
            return;
        }
        throw new IllegalArgumentException("The indicatorSize (" + this.f19006g + " px) cannot be less than twice of the trackThickness (" + this.f18981a + " px).");
    }
}
