package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.animation.Animator;
import android.content.res.Resources;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import com.amazonaws.services.s3.internal.Constants;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

public abstract class BaseAnimationConfig<T> {
    static final long DEFAULT_DURATION = ((long) Resources.getSystem().getInteger(17694721));
    static final Interpolator DEFAULT_INTERPOLATOR = new AccelerateDecelerateInterpolator();
    protected String TAG = getClass().getSimpleName();
    long duration = DEFAULT_DURATION;
    boolean fillAfter = true;
    boolean fillBefore;
    Interpolator interpolator = DEFAULT_INTERPOLATOR;
    final boolean mResetInternal;
    final boolean mResetParent;
    float pivotX;
    float pivotX2;
    float pivotY;
    float pivotY2;

    protected abstract Animation buildAnimation(boolean z);

    protected abstract Animator buildAnimator(boolean z);

    void resetInternal() {
    }

    BaseAnimationConfig(boolean z, boolean z2) {
        this.mResetParent = z;
        this.mResetInternal = z2;
    }

    void reset() {
        this.duration = DEFAULT_DURATION;
        this.interpolator = DEFAULT_INTERPOLATOR;
        this.pivotY2 = 0.0f;
        this.pivotY = 0.0f;
        this.pivotX = 0.0f;
        this.fillBefore = false;
        this.fillAfter = true;
    }

    public T interpolator(Interpolator interpolator) {
        this.interpolator = interpolator;
        return this;
    }

    public T duration(long j) {
        this.duration = j;
        return this;
    }

    public T pivot(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.pivotX = f;
        this.pivotY = f2;
        return this;
    }

    T pivot2(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.pivotX2 = f;
        this.pivotY2 = f2;
        return this;
    }

    public T pivotX(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.pivotX = f;
        return this;
    }

    public T pivotY(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.pivotY = f;
        return this;
    }

    public T fillBefore(boolean z) {
        this.fillBefore = z;
        return this;
    }

    public T fillAfter(boolean z) {
        this.fillAfter = z;
        return this;
    }

    void deploy(Animation animation) {
        if (animation != null) {
            animation.setFillBefore(this.fillBefore);
            animation.setFillAfter(this.fillAfter);
            animation.setDuration(this.duration);
            animation.setInterpolator(this.interpolator);
        }
    }

    void deploy(Animator animator) {
        if (animator != null) {
            animator.setDuration(this.duration);
            animator.setInterpolator(this.interpolator);
        }
    }

    void log() {
        if (PopupLog.isOpenLog()) {
            PopupLog.i(this.TAG, $toString(), toString());
        }
    }

    public String $toString() {
        String str;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BaseConfig{interpolator=");
        Interpolator interpolator = this.interpolator;
        if (interpolator == null) {
            str = Constants.NULL_VERSION_ID;
        } else {
            str = interpolator.getClass().getSimpleName();
        }
        stringBuilder.append(str);
        stringBuilder.append(", duration=");
        stringBuilder.append(this.duration);
        stringBuilder.append(", pivotX=");
        stringBuilder.append(this.pivotX);
        stringBuilder.append(", pivotY=");
        stringBuilder.append(this.pivotY);
        stringBuilder.append(", fillBefore=");
        stringBuilder.append(this.fillBefore);
        stringBuilder.append(", fillAfter=");
        stringBuilder.append(this.fillAfter);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    final Animation $buildAnimation(boolean z) {
        log();
        z = buildAnimation(z);
        if (this.mResetParent) {
            reset();
        }
        if (this.mResetInternal) {
            resetInternal();
        }
        return z;
    }

    final Animator $buildAnimator(boolean z) {
        log();
        z = buildAnimator(z);
        if (this.mResetParent) {
            reset();
        }
        if (this.mResetInternal) {
            resetInternal();
        }
        return z;
    }

    protected int key() {
        return String.valueOf(getClass()).hashCode();
    }
}
