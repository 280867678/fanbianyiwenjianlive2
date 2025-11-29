package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

public class TranslationConfig extends BaseAnimationConfig<TranslationConfig> {
    public static final TranslationConfig FROM_BOTTOM = new TranslationConfig(true, true) {
        /* class com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.AnonymousClass6 */

        /* access modifiers changed from: package-private */
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig
        public void resetInternal() {
            TranslationConfig.super.resetInternal();
            from(Direction.BOTTOM);
        }
    };
    public static final TranslationConfig FROM_LEFT = new TranslationConfig(true, true) {
        /* class com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.AnonymousClass3 */

        /* access modifiers changed from: package-private */
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig
        public void resetInternal() {
            TranslationConfig.super.resetInternal();
            from(Direction.LEFT);
        }
    };
    public static final TranslationConfig FROM_RIGHT = new TranslationConfig(true, true) {
        /* class com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.AnonymousClass5 */

        /* access modifiers changed from: package-private */
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig
        public void resetInternal() {
            TranslationConfig.super.resetInternal();
            from(Direction.RIGHT);
        }
    };
    public static final TranslationConfig FROM_TOP = new TranslationConfig(true, true) {
        /* class com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.AnonymousClass4 */

        /* access modifiers changed from: package-private */
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig
        public void resetInternal() {
            TranslationConfig.super.resetInternal();
            from(Direction.TOP);
        }
    };
    private static final String TAG = "TranslationConfig";
    public static final TranslationConfig TO_BOTTOM = new TranslationConfig(true, true) {
        /* class com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.AnonymousClass10 */

        /* access modifiers changed from: package-private */
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig
        public void resetInternal() {
            TranslationConfig.super.resetInternal();
            to(Direction.BOTTOM);
        }
    };
    public static final TranslationConfig TO_LEFT = new TranslationConfig(true, true) {
        /* class com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.AnonymousClass7 */

        /* access modifiers changed from: package-private */
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig
        public void resetInternal() {
            TranslationConfig.super.resetInternal();
            to(Direction.LEFT);
        }
    };
    public static final TranslationConfig TO_RIGHT = new TranslationConfig(true, true) {
        /* class com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.AnonymousClass9 */

        /* access modifiers changed from: package-private */
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig
        public void resetInternal() {
            TranslationConfig.super.resetInternal();
            to(Direction.RIGHT);
        }
    };
    public static final TranslationConfig TO_TOP = new TranslationConfig(true, true) {
        /* class com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.AnonymousClass8 */

        /* access modifiers changed from: package-private */
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig
        public void resetInternal() {
            TranslationConfig.super.resetInternal();
            to(Direction.TOP);
        }
    };
    float fromX;
    float fromY;
    boolean isPercentageFromX;
    boolean isPercentageFromY;
    boolean isPercentageToX;
    boolean isPercentageToY;
    float toX;
    float toY;

    /* access modifiers changed from: package-private */
    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    public void resetInternal() {
        this.toY = 0.0f;
        this.fromY = 0.0f;
        this.toX = 0.0f;
        this.fromX = 0.0f;
        this.isPercentageToY = false;
        this.isPercentageFromY = false;
        this.isPercentageToX = false;
        this.isPercentageFromX = false;
    }

    public TranslationConfig() {
        super(false, false);
        resetInternal();
    }

    TranslationConfig(boolean z, boolean z2) {
        super(z, z2);
        resetInternal();
    }

    public TranslationConfig from(Direction... directionArr) {
        if (directionArr != null) {
            this.fromY = 0.0f;
            this.fromX = 0.0f;
            int i = 0;
            for (Direction direction : directionArr) {
                i |= direction.flag;
            }
            PopupLog.i(TAG, "from", PopupUtils.gravityToString(i));
            if (Direction.isDirectionFlag(Direction.LEFT, i)) {
                fromX(this.fromX - 1.0f, true);
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i)) {
                fromX(this.fromX + 1.0f, true);
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i)) {
                fromX(this.fromX + 0.5f, true);
            }
            if (Direction.isDirectionFlag(Direction.TOP, i)) {
                fromY(this.fromY - 1.0f, true);
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i)) {
                fromY(this.fromY + 1.0f, true);
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i)) {
                fromY(this.fromY + 0.5f, true);
            }
            this.isPercentageToY = true;
            this.isPercentageToX = true;
            this.isPercentageFromY = true;
            this.isPercentageFromX = true;
        }
        return this;
    }

    public TranslationConfig to(Direction... directionArr) {
        if (directionArr != null) {
            this.toY = 0.0f;
            this.toX = 0.0f;
            int i = 0;
            for (Direction direction : directionArr) {
                i |= direction.flag;
            }
            PopupLog.i(TAG, "to", PopupUtils.gravityToString(i));
            if (Direction.isDirectionFlag(Direction.LEFT, i)) {
                this.toX -= 4.0f;
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i)) {
                this.toX += 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i)) {
                this.toX += 0.5f;
            }
            if (Direction.isDirectionFlag(Direction.TOP, i)) {
                this.toY -= 4.0f;
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i)) {
                this.toY += 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i)) {
                this.toY += 0.5f;
            }
            this.isPercentageToY = true;
            this.isPercentageToX = true;
            this.isPercentageFromY = true;
            this.isPercentageFromX = true;
        }
        return this;
    }

    public TranslationConfig fromX(float f) {
        fromX(f, true);
        return this;
    }

    public TranslationConfig toX(float f) {
        toX(f, true);
        return this;
    }

    public TranslationConfig fromY(float f) {
        fromY(f, true);
        return this;
    }

    public TranslationConfig toY(float f) {
        toY(f, true);
        return this;
    }

    public TranslationConfig fromX(int i) {
        fromX((float) i, false);
        return this;
    }

    public TranslationConfig toX(int i) {
        toX((float) i, false);
        return this;
    }

    public TranslationConfig fromY(int i) {
        fromY((float) i, false);
        return this;
    }

    public TranslationConfig toY(int i) {
        toY((float) i, false);
        return this;
    }

    /* access modifiers changed from: package-private */
    public TranslationConfig fromX(float f, boolean z) {
        this.isPercentageFromX = z;
        this.fromX = f;
        return this;
    }

    /* access modifiers changed from: package-private */
    public TranslationConfig toX(float f, boolean z) {
        this.isPercentageToX = z;
        this.toX = f;
        return this;
    }

    /* access modifiers changed from: package-private */
    public TranslationConfig fromY(float f, boolean z) {
        this.isPercentageFromY = z;
        this.fromY = f;
        return this;
    }

    /* access modifiers changed from: package-private */
    public TranslationConfig toY(float f, boolean z) {
        this.isPercentageToY = z;
        this.toY = f;
        return this;
    }

    public String toString() {
        return "TranslationConfig{fromX=" + this.fromX + ", toX=" + this.toX + ", fromY=" + this.fromY + ", toY=" + this.toY + ", isPercentageFromX=" + this.isPercentageFromX + ", isPercentageToX=" + this.isPercentageToX + ", isPercentageFromY=" + this.isPercentageFromY + ", isPercentageToY=" + this.isPercentageToY + '}';
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    public Animation buildAnimation(boolean z) {
        boolean z2 = this.isPercentageFromX;
        float f = this.fromX;
        boolean z3 = this.isPercentageToX;
        float f2 = this.toX;
        boolean z4 = this.isPercentageFromY;
        float f3 = this.fromY;
        boolean z5 = this.isPercentageToY;
        TranslateAnimation translateAnimation = new TranslateAnimation(z2 ? 1 : 0, f, z3 ? 1 : 0, f2, z4 ? 1 : 0, f3, z5 ? 1 : 0, this.toY);
        deploy(translateAnimation);
        return translateAnimation;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    public Animator buildAnimator(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat((Object) null, (!this.isPercentageFromX || !this.isPercentageToY) ? View.TRANSLATION_X : new FloatPropertyCompat<View>(View.TRANSLATION_X.getName()) {
            /* class com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.AnonymousClass1 */

            public void setValue(View view, float f) {
                view.setTranslationX(((float) view.getWidth()) * f);
            }

            public Float get(View view) {
                return Float.valueOf(view.getTranslationX());
            }
        }, this.fromX, this.toX), ObjectAnimator.ofFloat((Object) null, (!this.isPercentageFromY || !this.isPercentageToY) ? View.TRANSLATION_Y : new FloatPropertyCompat<View>(View.TRANSLATION_Y.getName()) {
            /* class com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.AnonymousClass2 */

            public void setValue(View view, float f) {
                view.setTranslationY(((float) view.getHeight()) * f);
            }

            public Float get(View view) {
                return Float.valueOf(view.getTranslationY());
            }
        }, this.fromY, this.toY));
        deploy(animatorSet);
        return animatorSet;
    }
}
