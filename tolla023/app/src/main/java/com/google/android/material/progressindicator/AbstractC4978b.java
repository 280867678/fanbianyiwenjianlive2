package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C4956n;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p179v.C2611c;

/* renamed from: com.google.android.material.progressindicator.b */
/* loaded from: classes.dex */
public abstract class AbstractC4978b {

    /* renamed from: a */
    public int f19167a;

    /* renamed from: b */
    public int f19168b;

    /* renamed from: c */
    public int[] f19169c = new int[0];

    /* renamed from: d */
    public int f19170d;

    /* renamed from: e */
    public int f19171e;

    /* renamed from: f */
    public int f19172f;

    public AbstractC4978b(Context context, AttributeSet attributeSet, int i, int i2) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C2575d.f11002f0);
        TypedArray m10214h = C4956n.m10214h(context, attributeSet, C2583l.f11312K, i, i2, new int[0]);
        this.f19167a = C2611c.m17651c(context, m10214h, C2583l.f11392S, dimensionPixelSize);
        this.f19168b = Math.min(C2611c.m17651c(context, m10214h, C2583l.f11382R, 0), this.f19167a / 2);
        this.f19171e = m10214h.getInt(C2583l.f11352O, 0);
        this.f19172f = m10214h.getInt(C2583l.f11322L, 0);
        m10149c(context, m10214h);
        m10148d(context, m10214h);
        m10214h.recycle();
    }

    /* renamed from: c */
    private void m10149c(Context context, TypedArray typedArray) {
        int i = C2583l.f11332M;
        if (!typedArray.hasValue(i)) {
            this.f19169c = new int[]{C2601a.m17684b(context, C2573b.f10939q, -1)};
        } else if (typedArray.peekValue(i).type != 1) {
            this.f19169c = new int[]{typedArray.getColor(i, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i, -1));
            this.f19169c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
    }

    /* renamed from: d */
    private void m10148d(Context context, TypedArray typedArray) {
        int m17685a;
        int i = C2583l.f11372Q;
        if (typedArray.hasValue(i)) {
            m17685a = typedArray.getColor(i, -1);
        } else {
            this.f19170d = this.f19169c[0];
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16842803});
            float f = obtainStyledAttributes.getFloat(0, 0.2f);
            obtainStyledAttributes.recycle();
            m17685a = C2601a.m17685a(this.f19170d, (int) (f * 255.0f));
        }
        this.f19170d = m17685a;
    }

    /* renamed from: a */
    public boolean m10151a() {
        return this.f19172f != 0;
    }

    /* renamed from: b */
    public boolean m10150b() {
        return this.f19171e != 0;
    }

    /* renamed from: e */
    public abstract void mo10043e();
}
