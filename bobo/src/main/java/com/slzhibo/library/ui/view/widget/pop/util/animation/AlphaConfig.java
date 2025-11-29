package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.support.annotation.FloatRange;
import android.util.Property;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;

public class AlphaConfig extends BaseAnimationConfig<AlphaConfig> {
    public static final AlphaConfig IN = new AlphaConfig(true, true) {
        /* class com.slzhibo.library.ui.view.widget.pop.util.animation.AlphaConfig.AnonymousClass1 */

        /* access modifiers changed from: package-private */
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.AlphaConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        public void resetInternal() {
            AlphaConfig.super.resetInternal();
            from(0.0f);
            to(1.0f);
        }
    };
    public static final AlphaConfig OUT = new AlphaConfig(true, true) {
        /* class com.slzhibo.library.ui.view.widget.pop.util.animation.AlphaConfig.AnonymousClass2 */

        /* access modifiers changed from: package-private */
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.AlphaConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        public void resetInternal() {
            AlphaConfig.super.resetInternal();
            from(1.0f);
            to(0.0f);
        }
    };
    float alphaFrom;
    float alphaTo;
    boolean changed;

    /* access modifiers changed from: package-private */
    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    public void resetInternal() {
        this.alphaFrom = 0.0f;
        this.alphaTo = 1.0f;
        this.changed = false;
    }

    public AlphaConfig() {
        super(false, false);
        resetInternal();
    }

    AlphaConfig(boolean z, boolean z2) {
        super(z, z2);
        resetInternal();
    }

    public AlphaConfig from(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.alphaFrom = f;
        this.changed = true;
        return this;
    }

    public AlphaConfig to(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.alphaTo = f;
        this.changed = true;
        return this;
    }

    public AlphaConfig from(int i) {
        this.alphaFrom = ((float) (Math.max(0, Math.min(255, i)) / 255)) + 0.5f;
        this.changed = true;
        return this;
    }

    public AlphaConfig to(int i) {
        this.alphaFrom = ((float) (Math.max(0, Math.min(255, i)) / 255)) + 0.5f;
        this.changed = true;
        return this;
    }

    public String toString() {
        return "AlphaConfig{alphaFrom=" + this.alphaFrom + ", alphaTo=" + this.alphaTo + '}';
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    public Animation buildAnimation(boolean z) {
        AlphaAnimation alphaAnimation = new AlphaAnimation((!z || this.changed) ? this.alphaFrom : this.alphaTo, (!z || this.changed) ? this.alphaTo : this.alphaFrom);
        deploy(alphaAnimation);
        return alphaAnimation;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    public Animator buildAnimator(boolean z) {
        Property property = View.ALPHA;
        float[] fArr = new float[2];
        fArr[0] = (!z || this.changed) ? this.alphaFrom : this.alphaTo;
        fArr[1] = (!z || this.changed) ? this.alphaTo : this.alphaFrom;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((Object) null, property, fArr);
        deploy(ofFloat);
        return ofFloat;
    }
}
