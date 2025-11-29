package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C4859n;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p177v.C2569c;

/* renamed from: com.google.android.material.progressindicator.b */
/* loaded from: classes.dex */
public abstract class AbstractC4881b {

    /* renamed from: a */
    public int f18981a;

    /* renamed from: b */
    public int f18982b;

    /* renamed from: c */
    public int[] f18983c = new int[0];

    /* renamed from: d */
    public int f18984d;

    /* renamed from: e */
    public int f18985e;

    /* renamed from: f */
    public int f18986f;

    public AbstractC4881b(Context context, AttributeSet attributeSet, int i, int i2) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C2533d.f10968f0);
        TypedArray m21717h = C4859n.m21717h(context, attributeSet, C2541l.f11278K, i, i2, new int[0]);
        this.f18981a = C2569c.m12775c(context, m21717h, C2541l.f11358S, dimensionPixelSize);
        this.f18982b = Math.min(C2569c.m12775c(context, m21717h, C2541l.f11348R, 0), this.f18981a / 2);
        this.f18985e = m21717h.getInt(C2541l.f11318O, 0);
        this.f18986f = m21717h.getInt(C2541l.f11288L, 0);
        m21787c(context, m21717h);
        m21788d(context, m21717h);
        m21717h.recycle();
    }

    /* renamed from: c */
    private void m21787c(Context context, TypedArray typedArray) {
        int i = C2541l.f11298M;
        if (!typedArray.hasValue(i)) {
            this.f18983c = new int[]{C2559a.m12739b(context, C2531b.f10905q, -1)};
        } else if (typedArray.peekValue(i).type != 1) {
            this.f18983c = new int[]{typedArray.getColor(i, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i, -1));
            this.f18983c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
    }

    /* renamed from: d */
    private void m21788d(Context context, TypedArray typedArray) {
        int m12738a;
        int i = C2541l.f11338Q;
        if (typedArray.hasValue(i)) {
            m12738a = typedArray.getColor(i, -1);
        } else {
            this.f18984d = this.f18983c[0];
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16842803});
            float f = obtainStyledAttributes.getFloat(0, 0.2f);
            obtainStyledAttributes.recycle();
            m12738a = C2559a.m12738a(this.f18984d, (int) (f * 255.0f));
        }
        this.f18984d = m12738a;
    }

    /* renamed from: a */
    public boolean mo17683a() {
        return this.f18986f != 0;
    }

    /* renamed from: b */
    public boolean mo17684b() {
        return this.f18985e != 0;
    }

    /* renamed from: e */
    public abstract void mo17685e();
}
