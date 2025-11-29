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
    public void mo24900n(AttributeSet attributeSet) {
        super.mo24900n(attributeSet);
        this.f1875e = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m24944h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: q */
    public void mo24904q(ConstraintLayout constraintLayout) {
        ConstraintLayout.C0398b c0398b = (ConstraintLayout.C0398b) getLayoutParams();
        c0398b.f1957n0.m22286Y0(0);
        c0398b.f1957n0.m22241z0(0);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        m24944h();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        m24944h();
    }
}
