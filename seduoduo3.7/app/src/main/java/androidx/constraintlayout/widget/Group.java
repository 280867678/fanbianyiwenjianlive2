package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Group extends ConstraintHelper {
    public Group(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40441a(AttributeSet attributeSet) {
        super.mo40441a(attributeSet);
        this.f2653e = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: c */
    public void mo40452c(ConstraintLayout constraintLayout) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f2735na.m40755q(0);
        layoutParams.f2735na.m40771i(0);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m40544a();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        m40544a();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        m40544a();
    }

    public Group(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Group(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
