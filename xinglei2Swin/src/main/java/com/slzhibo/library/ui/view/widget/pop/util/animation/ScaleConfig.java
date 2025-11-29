package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;

public class ScaleConfig extends BaseAnimationConfig<ScaleConfig> {
    public static final ScaleConfig BOTTOM_TO_TOP = new ScaleConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            from(Direction.BOTTOM);
            to(Direction.TOP);
        }
    };
    public static final ScaleConfig CENTER = new ScaleConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            from(Direction.CENTER);
            to(Direction.CENTER);
        }
    };
    public static final ScaleConfig LEFT_TO_RIGHT = new ScaleConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            from(Direction.LEFT);
            to(Direction.RIGHT);
        }
    };
    public static final ScaleConfig RIGHT_TO_LEFT = new ScaleConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            from(Direction.RIGHT);
            to(Direction.LEFT);
        }
    };
    public static final ScaleConfig TOP_TO_BOTTOM = new ScaleConfig(true, true) {
        void resetInternal() {
            super.resetInternal();
            from(Direction.TOP);
            to(Direction.BOTTOM);
        }
    };
    boolean changeFrom;
    boolean changeTo;
    float scaleFromX = 0.0f;
    float scaleFromY = 0.0f;
    float scaleToX = 1.0f;
    float scaleToY = 1.0f;

    void resetInternal() {
        this.scaleFromX = 0.0f;
        this.scaleFromY = 0.0f;
        this.scaleToX = 1.0f;
        this.scaleToY = 1.0f;
        this.changeFrom = false;
        this.changeTo = false;
        pivot(0.5f, 0.5f);
        pivot2(0.5f, 0.5f);
    }

    public ScaleConfig() {
        super(false, false);
        resetInternal();
    }

    ScaleConfig(boolean z, boolean z2) {
        super(z, z2);
        resetInternal();
    }

    public ScaleConfig scale(float f, float f2) {
        this.scaleFromY = f;
        this.scaleFromX = f;
        this.scaleToY = f2;
        this.scaleToX = f2;
        this.changeTo = true;
        this.changeFrom = true;
        return this;
    }

    public ScaleConfig from(Direction... directionArr) {
        if (directionArr != null) {
            if (!this.changeFrom) {
                this.scaleFromY = 1.0f;
                this.scaleFromX = 1.0f;
            }
            int i = 0;
            for (Direction direction : directionArr) {
                i |= direction.flag;
            }
            float f = 0.0f;
            if (Direction.isDirectionFlag(Direction.LEFT, i) != null) {
                this.pivotX = 0.0f;
                this.scaleFromX = this.changeFrom != null ? this.scaleFromX : null;
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i) != null) {
                this.pivotX = 1.0f;
                this.scaleFromX = this.changeFrom != null ? this.scaleFromX : null;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i) != null) {
                this.pivotX = 0.5f;
                this.scaleFromX = this.changeFrom != null ? this.scaleFromX : null;
            }
            if (Direction.isDirectionFlag(Direction.TOP, i) != null) {
                this.pivotY = 0.0f;
                this.scaleFromY = this.changeFrom != null ? this.scaleFromY : null;
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i) != null) {
                this.pivotY = 1.0f;
                this.scaleFromY = this.changeFrom != null ? this.scaleFromY : null;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i) != null) {
                this.pivotY = 0.5f;
                if (this.changeFrom != null) {
                    f = this.scaleFromY;
                }
                this.scaleFromY = f;
            }
        }
        return this;
    }

    public ScaleConfig to(Direction... directionArr) {
        if (directionArr != null) {
            if (!this.changeTo) {
                this.scaleToY = 1.0f;
                this.scaleToX = 1.0f;
            }
            int i = 0;
            for (Direction direction : directionArr) {
                i |= direction.flag;
            }
            if (Direction.isDirectionFlag(Direction.LEFT, i) != null) {
                this.pivotX2 = 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i) != null) {
                this.pivotX2 = 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i) != null) {
                this.pivotX2 = 0.5f;
            }
            if (Direction.isDirectionFlag(Direction.TOP, i) != null) {
                this.pivotY2 = 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i) != null) {
                this.pivotY2 = 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i) != null) {
                this.pivotY2 = 0.5f;
            }
        }
        return this;
    }

    public ScaleConfig scaleX(float f, float f2) {
        this.scaleFromX = f;
        this.scaleToX = f2;
        this.changeFrom = true;
        return this;
    }

    public ScaleConfig sclaeY(float f, float f2) {
        this.scaleFromY = f;
        this.scaleToY = f2;
        this.changeTo = true;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ScaleConfig{scaleFromX=");
        stringBuilder.append(this.scaleFromX);
        stringBuilder.append(", scaleFromY=");
        stringBuilder.append(this.scaleFromY);
        stringBuilder.append(", scaleToX=");
        stringBuilder.append(this.scaleToX);
        stringBuilder.append(", scaleToY=");
        stringBuilder.append(this.scaleToY);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    float[] values(boolean z) {
        float[] fArr = new float[6];
        fArr[0] = z ? this.scaleToX : this.scaleFromX;
        fArr[1] = z ? this.scaleFromX : this.scaleToX;
        fArr[2] = z ? this.scaleToY : this.scaleFromY;
        fArr[3] = z ? this.scaleFromY : this.scaleToY;
        fArr[4] = z ? this.pivotX2 : this.pivotX;
        fArr[5] = z ? this.pivotY2 : this.pivotY;
        return fArr;
    }

    protected Animation buildAnimation(boolean z) {
        z = values(z);
        Animation scaleAnimation = new ScaleAnimation(z[0], z[1], z[2], z[3], 1, z[4], 1, z[5]);
        deploy(scaleAnimation);
        return scaleAnimation;
    }

    protected Animator buildAnimator(boolean z) {
        z = values(z);
        Animator animatorSet = new AnimatorSet();
        Animator ofFloat = ObjectAnimator.ofFloat(null, View.SCALE_X, new float[]{z[0], z[1]});
        Animator ofFloat2 = ObjectAnimator.ofFloat(null, View.SCALE_Y, new float[]{z[2], z[3]});
        ofFloat.addListener(new AnimatorListenerAdapter() {
            public void onAnimationStart(Animator animator) {
                animator = ((ObjectAnimator) animator).getTarget();
                if (animator instanceof View) {
                    View view = (View) animator;
                    view.setPivotX(((float) view.getWidth()) * z[4]);
                }
            }
        });
        ofFloat2.addListener(new AnimatorListenerAdapter() {
            public void onAnimationStart(Animator animator) {
                animator = ((ObjectAnimator) animator).getTarget();
                if (animator instanceof View) {
                    View view = (View) animator;
                    view.setPivotY(((float) view.getHeight()) * z[5]);
                }
            }
        });
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        deploy(animatorSet);
        return animatorSet;
    }
}
