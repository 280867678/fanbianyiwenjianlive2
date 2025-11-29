package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C4956n;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2583l;

/* renamed from: com.google.android.material.progressindicator.n */
/* loaded from: classes.dex */
public final class C5002n extends AbstractC4978b {

    /* renamed from: g */
    public int f19248g;

    /* renamed from: h */
    public int f19249h;

    /* renamed from: i */
    boolean f19250i;

    public C5002n(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10948z);
    }

    public C5002n(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, LinearProgressIndicator.f19165p);
    }

    public C5002n(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        boolean z = false;
        TypedArray m10214h = C4956n.m10214h(context, attributeSet, C2583l.f11707v3, C2573b.f10948z, LinearProgressIndicator.f19165p, new int[0]);
        this.f19248g = m10214h.getInt(C2583l.f11718w3, 1);
        this.f19249h = m10214h.getInt(C2583l.f11729x3, 0);
        m10214h.recycle();
        mo10043e();
        this.f19250i = this.f19249h == 1 ? true : z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4978b
    /* renamed from: e */
    public void mo10043e() {
        if (this.f19248g == 0) {
            if (this.f19168b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f19169c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
