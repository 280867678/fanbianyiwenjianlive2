package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C4883n;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2559l;

/* renamed from: com.google.android.material.progressindicator.n */
/* loaded from: classes.dex */
public final class C4929n extends AbstractC4905b {

    /* renamed from: g */
    public int f19075g;

    /* renamed from: h */
    public int f19076h;

    /* renamed from: i */
    boolean f19077i;

    public C4929n(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10920z);
    }

    public C4929n(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, LinearProgressIndicator.f18992p);
    }

    public C4929n(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        boolean z = false;
        TypedArray m9304h = C4883n.m9304h(context, attributeSet, C2559l.f11679v3, C2549b.f10920z, LinearProgressIndicator.f18992p, new int[0]);
        this.f19075g = m9304h.getInt(C2559l.f11690w3, 1);
        this.f19076h = m9304h.getInt(C2559l.f11701x3, 0);
        m9304h.recycle();
        mo9133e();
        this.f19077i = this.f19076h == 1 ? true : z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4905b
    /* renamed from: e */
    public void mo9133e() {
        if (this.f19075g == 0) {
            if (this.f18995b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f18996c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
