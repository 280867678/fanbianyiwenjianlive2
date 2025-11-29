package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

public class TranslationConfig extends BaseAnimationConfig<TranslationConfig> {
    public static final TranslationConfig FROM_BOTTOM = new TranslationConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            from(Direction.BOTTOM);
        }
    };
    public static final TranslationConfig FROM_LEFT = new TranslationConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            from(Direction.LEFT);
        }
    };
    public static final TranslationConfig FROM_RIGHT = new TranslationConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            from(Direction.RIGHT);
        }
    };
    public static final TranslationConfig FROM_TOP = new TranslationConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            from(Direction.TOP);
        }
    };
    private static final String TAG = "TranslationConfig";
    public static final TranslationConfig TO_BOTTOM = new TranslationConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            to(Direction.BOTTOM);
        }
    };
    public static final TranslationConfig TO_LEFT = new TranslationConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            to(Direction.LEFT);
        }
    };
    public static final TranslationConfig TO_RIGHT = new TranslationConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            to(Direction.RIGHT);
        }
    };
    public static final TranslationConfig TO_TOP = new TranslationConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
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

    void resetInternal() {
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
            PopupLog.i(TAG, ApiConstant.FROM, PopupUtils.gravityToString(i));
            if (Direction.isDirectionFlag(Direction.LEFT, i) != null) {
                fromX(this.fromX - 1065353216, true);
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i) != null) {
                fromX(this.fromX + 1065353216, true);
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i) != null) {
                fromX(this.fromX + 1056964608, true);
            }
            if (Direction.isDirectionFlag(Direction.TOP, i) != null) {
                fromY(this.fromY - 1065353216, true);
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i) != null) {
                fromY(this.fromY + 1065353216, true);
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i) != null) {
                fromY(this.fromY + 1056964608, true);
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
            if (Direction.isDirectionFlag(Direction.LEFT, i) != null) {
                this.toX -= 1082130432;
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i) != null) {
                this.toX += 1065353216;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i) != null) {
                this.toX += 1056964608;
            }
            if (Direction.isDirectionFlag(Direction.TOP, i) != null) {
                this.toY -= 1082130432;
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i) != null) {
                this.toY += 1065353216;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i) != null) {
                this.toY += 1056964608;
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

    TranslationConfig fromX(float f, boolean z) {
        this.isPercentageFromX = z;
        this.fromX = f;
        return this;
    }

    TranslationConfig toX(float f, boolean z) {
        this.isPercentageToX = z;
        this.toX = f;
        return this;
    }

    TranslationConfig fromY(float f, boolean z) {
        this.isPercentageFromY = z;
        this.fromY = f;
        return this;
    }

    TranslationConfig toY(float f, boolean z) {
        this.isPercentageToY = z;
        this.toY = f;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TranslationConfig{fromX=");
        stringBuilder.append(this.fromX);
        stringBuilder.append(", toX=");
        stringBuilder.append(this.toX);
        stringBuilder.append(", fromY=");
        stringBuilder.append(this.fromY);
        stringBuilder.append(", toY=");
        stringBuilder.append(this.toY);
        stringBuilder.append(", isPercentageFromX=");
        stringBuilder.append(this.isPercentageFromX);
        stringBuilder.append(", isPercentageToX=");
        stringBuilder.append(this.isPercentageToX);
        stringBuilder.append(", isPercentageFromY=");
        stringBuilder.append(this.isPercentageFromY);
        stringBuilder.append(", isPercentageToY=");
        stringBuilder.append(this.isPercentageToY);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    protected Animation buildAnimation(boolean z) {
        Animation translateAnimation = new TranslateAnimation(this.isPercentageFromX, this.fromX, this.isPercentageToX, this.toX, this.isPercentageFromY, this.fromY, this.isPercentageToY, this.toY);
        deploy(translateAnimation);
        return translateAnimation;
    }

    protected Animator buildAnimator(boolean z) {
        Animator animatorSet = new AnimatorSet();
        Property anonymousClass1 = (this.isPercentageFromX && this.isPercentageToY) ? new FloatPropertyCompat<View>(View.TRANSLATION_X.getName()) {
            public void setValue(View view, float f) {
                view.setTranslationX(((float) view.getWidth()) * f);
            }

            public Float get(View view) {
                return Float.valueOf(view.getTranslationX());
            }
        } : View.TRANSLATION_X;
        Property anonymousClass2 = (this.isPercentageFromY && this.isPercentageToY) ? new FloatPropertyCompat<View>(View.TRANSLATION_Y.getName()) {
            public void setValue(View view, float f) {
                view.setTranslationY(((float) view.getHeight()) * f);
            }

            public Float get(View view) {
                return Float.valueOf(view.getTranslationY());
            }
        } : View.TRANSLATION_Y;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(null, anonymousClass1, new float[]{this.fromX, this.toX});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(null, anonymousClass2, new float[]{this.fromY, this.toY});
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        deploy(animatorSet);
        return animatorSet;
    }
}
