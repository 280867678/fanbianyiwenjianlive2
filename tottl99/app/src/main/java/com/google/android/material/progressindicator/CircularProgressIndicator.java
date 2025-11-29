package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;

/* loaded from: classes.dex */
public final class CircularProgressIndicator extends BaseProgressIndicator<C4888e> {

    /* renamed from: p */
    public static final int f18978p = C2540k.f11170x;

    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10899k);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, f18978p);
        m21779s();
    }

    /* renamed from: s */
    private void m21779s() {
        setIndeterminateDrawable(C4897j.m21879s(getContext(), (C4888e) this.f18960b));
        setProgressDrawable(C4889f.m21826u(getContext(), (C4888e) this.f18960b));
    }

    public int getIndicatorDirection() {
        return ((C4888e) this.f18960b).f19008i;
    }

    public int getIndicatorInset() {
        return ((C4888e) this.f18960b).f19007h;
    }

    public int getIndicatorSize() {
        return ((C4888e) this.f18960b).f19006g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: r */
    public C4888e mo17643i(Context context, AttributeSet attributeSet) {
        return new C4888e(context, attributeSet);
    }

    public void setIndicatorDirection(int i) {
        ((C4888e) this.f18960b).f19008i = i;
        invalidate();
    }

    public void setIndicatorInset(int i) {
        S s = this.f18960b;
        if (((C4888e) s).f19007h != i) {
            ((C4888e) s).f19007h = i;
            invalidate();
        }
    }

    public void setIndicatorSize(int i) {
        S s = this.f18960b;
        if (((C4888e) s).f19006g != i) {
            ((C4888e) s).f19006g = i;
            ((C4888e) s).mo17685e();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        ((C4888e) this.f18960b).mo17685e();
    }
}
