package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C4859n;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2541l;

/* renamed from: com.google.android.material.progressindicator.n */
/* loaded from: classes.dex */
public final class C4905n extends AbstractC4881b {

    /* renamed from: g */
    public int f19062g;

    /* renamed from: h */
    public int f19063h;

    /* renamed from: i */
    boolean f19064i;

    public C4905n(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10914z);
    }

    public C4905n(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, LinearProgressIndicator.f18979p);
    }

    public C4905n(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        boolean z = false;
        TypedArray m21717h = C4859n.m21717h(context, attributeSet, C2541l.f11673v3, C2531b.f10914z, LinearProgressIndicator.f18979p, new int[0]);
        this.f19062g = m21717h.getInt(C2541l.f11684w3, 1);
        this.f19063h = m21717h.getInt(C2541l.f11695x3, 0);
        m21717h.recycle();
        mo17685e();
        this.f19064i = this.f19063h == 1 ? true : z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4881b
    /* renamed from: e */
    public void mo17685e() {
        if (this.f19062g == 0) {
            if (this.f18982b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f18983c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
