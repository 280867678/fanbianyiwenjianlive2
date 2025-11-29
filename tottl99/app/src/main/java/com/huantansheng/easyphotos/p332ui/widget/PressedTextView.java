package com.huantansheng.easyphotos.p332ui.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* renamed from: com.huantansheng.easyphotos.ui.widget.PressedTextView */
/* loaded from: classes.dex */
public class PressedTextView extends AppCompatTextView {

    /* renamed from: f */
    private AnimatorSet f20222f;

    /* renamed from: e */
    private float f20221e = 1.1f;

    /* renamed from: g */
    private int f20223g = 1;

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
            this.f20223g = 1;
            if (this.f20222f == null) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.f20222f = animatorSet;
                animatorSet.setDuration(5L);
            }
            if (this.f20222f.isRunning()) {
                this.f20222f.cancel();
            }
            ofFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, this.f20221e);
            ofFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, this.f20221e);
        } else if (this.f20223g != 1) {
            return;
        } else {
            this.f20223g = 2;
            if (this.f20222f == null) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f20222f = animatorSet2;
                animatorSet2.setDuration(5L);
            }
            if (this.f20222f.isRunning()) {
                this.f20222f.cancel();
            }
            ofFloat = ObjectAnimator.ofFloat(this, "scaleX", this.f20221e, 1.0f);
            ofFloat2 = ObjectAnimator.ofFloat(this, "scaleY", this.f20221e, 1.0f);
        }
        this.f20222f.play(ofFloat).with(ofFloat2);
        this.f20222f.start();
    }

    public void setPressedScale(float f) {
        this.f20221e = f;
    }
}
