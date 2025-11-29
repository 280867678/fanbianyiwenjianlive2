package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C4883n;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p177v.C2587c;

/* renamed from: com.google.android.material.progressindicator.b */
/* loaded from: classes.dex */
public abstract class AbstractC4905b {

    /* renamed from: a */
    public int f18994a;

    /* renamed from: b */
    public int f18995b;

    /* renamed from: c */
    public int[] f18996c = new int[0];

    /* renamed from: d */
    public int f18997d;

    /* renamed from: e */
    public int f18998e;

    /* renamed from: f */
    public int f18999f;

    public AbstractC4905b(Context context, AttributeSet attributeSet, int i, int i2) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C2551d.f10974f0);
        TypedArray m9304h = C4883n.m9304h(context, attributeSet, C2559l.f11284K, i, i2, new int[0]);
        this.f18994a = C2587c.m16644c(context, m9304h, C2559l.f11364S, dimensionPixelSize);
        this.f18995b = Math.min(C2587c.m16644c(context, m9304h, C2559l.f11354R, 0), this.f18994a / 2);
        this.f18998e = m9304h.getInt(C2559l.f11324O, 0);
        this.f18999f = m9304h.getInt(C2559l.f11294L, 0);
        m9239c(context, m9304h);
        m9238d(context, m9304h);
        m9304h.recycle();
    }

    /* renamed from: c */
    private void m9239c(Context context, TypedArray typedArray) {
        int i = C2559l.f11304M;
        if (!typedArray.hasValue(i)) {
            this.f18996c = new int[]{C2577a.m16677b(context, C2549b.f10911q, -1)};
        } else if (typedArray.peekValue(i).type != 1) {
            this.f18996c = new int[]{typedArray.getColor(i, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i, -1));
            this.f18996c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
    }

    /* renamed from: d */
    private void m9238d(Context context, TypedArray typedArray) {
        int m16678a;
        int i = C2559l.f11344Q;
        if (typedArray.hasValue(i)) {
            m16678a = typedArray.getColor(i, -1);
        } else {
            this.f18997d = this.f18996c[0];
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16842803});
            float f = obtainStyledAttributes.getFloat(0, 0.2f);
            obtainStyledAttributes.recycle();
            m16678a = C2577a.m16678a(this.f18997d, (int) (f * 255.0f));
        }
        this.f18997d = m16678a;
    }

    /* renamed from: a */
    public boolean m9241a() {
        return this.f18999f != 0;
    }

    /* renamed from: b */
    public boolean m9240b() {
        return this.f18998e != 0;
    }

    /* renamed from: e */
    public abstract void mo9133e();
}
