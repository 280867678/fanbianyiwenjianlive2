package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import androidx.annotation.FloatRange;

public class AlphaConfig extends BaseAnimationConfig<AlphaConfig> {
    public static final AlphaConfig IN = new AlphaConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            from(0.0f);
            to(1.0f);
        }
    };
    public static final AlphaConfig OUT = new AlphaConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            from(1.0f);
            to(0.0f);
        }
    };
    float alphaFrom;
    float alphaTo;
    boolean changed;

    void resetInternal() {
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
        this.alphaFrom = ((float) (Math.max(0, Math.min(255, i)) / 255)) + 1056964608;
        this.changed = true;
        return this;
    }

    public AlphaConfig to(int i) {
        this.alphaFrom = ((float) (Math.max(0, Math.min(255, i)) / 255)) + 1056964608;
        this.changed = true;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AlphaConfig{alphaFrom=");
        stringBuilder.append(this.alphaFrom);
        stringBuilder.append(", alphaTo=");
        stringBuilder.append(this.alphaTo);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    protected Animation buildAnimation(boolean z) {
        float f = (!z || this.changed) ? this.alphaFrom : this.alphaTo;
        z = (!z || this.changed) ? this.alphaTo : this.alphaFrom;
        Animation alphaAnimation = new AlphaAnimation(f, z);
        deploy(alphaAnimation);
        return alphaAnimation;
    }

    protected Animator buildAnimator(boolean z) {
        Property property = View.ALPHA;
        float[] fArr = new float[2];
        float f = (!z || this.changed) ? this.alphaFrom : this.alphaTo;
        fArr[0] = f;
        z = (!z || this.changed) ? this.alphaTo : this.alphaFrom;
        fArr[1] = z;
        Animator ofFloat = ObjectAnimator.ofFloat(false, property, fArr);
        deploy(ofFloat);
        return ofFloat;
    }
}
