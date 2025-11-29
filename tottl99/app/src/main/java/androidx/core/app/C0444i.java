package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Group extends ConstraintHelper {
    public Group(Context context) {
        super(context);
    }

    public Group(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Group(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo2032n(AttributeSet attributeSet) {
        super.mo2032n(attributeSet);
        this.f1875e = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        mo2365h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: q */
    public void mo2058q(ConstraintLayout constraintLayout) {
        ConstraintLayout.C0387b c0387b = (ConstraintLayout.C0387b) getLayoutParams();
        c0387b.f1957n0.mo5624Y0(0);
        c0387b.f1957n0.mo5671z0(0);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        mo2365h();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        mo2365h();
    }
}
