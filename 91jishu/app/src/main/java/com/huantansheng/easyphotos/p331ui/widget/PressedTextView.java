package com.huantansheng.easyphotos.p331ui.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* renamed from: com.huantansheng.easyphotos.ui.widget.PressedTextView */
/* loaded from: classes.dex */
public class PressedTextView extends AppCompatTextView {

    /* renamed from: f */
    private AnimatorSet f20235f;

    /* renamed from: e */
    private float f20234e = 1.1f;

    /* renamed from: g */
    private int f20236g = 1;

    public PressedTextView(Context context) {
        super(context);
    }

    public PressedTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PressedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        super.setPressed(z);
        if (isPressed()) {
            this.f20236g = 1;
            if (this.f20235f == null) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.f20235f = animatorSet;
                animatorSet.setDuration(5L);
            }
            if (this.f20235f.isRunning()) {
                this.f20235f.cancel();
            }
            ofFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, this.f20234e);
            ofFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, this.f20234e);
        } else if (this.f20236g != 1) {
            return;
        } else {
            this.f20236g = 2;
            if (this.f20235f == null) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f20235f = animatorSet2;
                animatorSet2.setDuration(5L);
            }
            if (this.f20235f.isRunning()) {
                this.f20235f.cancel();
            }
            ofFloat = ObjectAnimator.ofFloat(this, "scaleX", this.f20234e, 1.0f);
            ofFloat2 = ObjectAnimator.ofFloat(this, "scaleY", this.f20234e, 1.0f);
        }
        this.f20235f.play(ofFloat).with(ofFloat2);
        this.f20235f.start();
    }

    public void setPressedScale(float f) {
        this.f20234e = f;
    }
}
