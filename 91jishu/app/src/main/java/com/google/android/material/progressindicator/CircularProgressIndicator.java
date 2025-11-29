package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;

/* loaded from: classes.dex */
public final class CircularProgressIndicator extends BaseProgressIndicator<C4912e> {

    /* renamed from: p */
    public static final int f18991p = C2558k.f11176x;

    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10905k);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, f18991p);
        m9247s();
    }

    /* renamed from: s */
    private void m9247s() {
        setIndeterminateDrawable(C4921j.m9180s(getContext(), (C4912e) this.f18973b));
        setProgressDrawable(C4913f.m9214u(getContext(), (C4912e) this.f18973b));
    }

    public int getIndicatorDirection() {
        return ((C4912e) this.f18973b).f19021i;
    }

    public int getIndicatorInset() {
        return ((C4912e) this.f18973b).f19020h;
    }

    public int getIndicatorSize() {
        return ((C4912e) this.f18973b).f19019g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: r */
    public C4912e mo9246i(Context context, AttributeSet attributeSet) {
        return new C4912e(context, attributeSet);
    }

    public void setIndicatorDirection(int i) {
        ((C4912e) this.f18973b).f19021i = i;
        invalidate();
    }

    public void setIndicatorInset(int i) {
        S s = this.f18973b;
        if (((C4912e) s).f19020h != i) {
            ((C4912e) s).f19020h = i;
            invalidate();
        }
    }

    public void setIndicatorSize(int i) {
        S s = this.f18973b;
        if (((C4912e) s).f19019g != i) {
            ((C4912e) s).f19019g = i;
            ((C4912e) s).mo9133e();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        ((C4912e) this.f18973b).mo9133e();
    }
}
