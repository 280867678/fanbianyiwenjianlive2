package com.seven.movie.commonres.loading2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import com.seven.movie.commonres.R$attr;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.loading2.SmoothProgressDrawable.Builder;
import com.seven.movie.commonres.loading2.SmoothProgressDrawable.Callbacks;

public class SmoothProgressBar extends ProgressBar {
    private static final int INTERPOLATOR_ACCELERATE = 0;
    private static final int INTERPOLATOR_ACCELERATEDECELERATE = 2;
    private static final int INTERPOLATOR_DECELERATE = 3;
    private static final int INTERPOLATOR_LINEAR = 1;

    public SmoothProgressBar(Context context) {
        this(context, null);
    }

    public SmoothProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.spbStyle);
    }

    public SmoothProgressBar(Context context, AttributeSet attributeSet, int i) {
        ProgressBar progressBar = this;
        Context context2 = context;
        super(context, attributeSet, i);
        if (isInEditMode()) {
            setIndeterminateDrawable(new Builder(context2, true).build());
            return;
        }
        Interpolator interpolator;
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R$styleable.SmoothProgressBar, i, 0);
        int color = obtainStyledAttributes.getColor(R$styleable.SmoothProgressBar_spb_color, resources.getColor(R$color.theme));
        int integer = obtainStyledAttributes.getInteger(R$styleable.SmoothProgressBar_spb_sections_count, 4);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.SmoothProgressBar_spb_stroke_separator_length, 4);
        float dimension = obtainStyledAttributes.getDimension(R$styleable.SmoothProgressBar_spb_stroke_width, 4.0f);
        float f = obtainStyledAttributes.getFloat(R$styleable.SmoothProgressBar_spb_speed, 1.0f);
        float f2 = obtainStyledAttributes.getFloat(R$styleable.SmoothProgressBar_spb_progressiveStart_speed, f);
        float f3 = obtainStyledAttributes.getFloat(R$styleable.SmoothProgressBar_spb_progressiveStop_speed, f);
        int integer2 = obtainStyledAttributes.getInteger(R$styleable.SmoothProgressBar_spb_interpolator, -1);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.SmoothProgressBar_spb_reversed, false);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.SmoothProgressBar_spb_mirror_mode, false);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.SmoothProgressBar_spb_colors, 0);
        boolean z3 = obtainStyledAttributes.getBoolean(R$styleable.SmoothProgressBar_spb_progressiveStart_activated, false);
        i = color;
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.SmoothProgressBar_spb_background);
        boolean z4 = obtainStyledAttributes.getBoolean(R$styleable.SmoothProgressBar_spb_generate_background_with_colors, false);
        boolean z5 = obtainStyledAttributes.getBoolean(R$styleable.SmoothProgressBar_spb_gradients, false);
        obtainStyledAttributes.recycle();
        int[] iArr = null;
        if (integer2 == -1) {
            interpolator = getInterpolator();
        } else {
            interpolator = null;
        }
        if (interpolator == null) {
            interpolator = integer2 != 1 ? integer2 != 2 ? integer2 != 3 ? new AccelerateInterpolator() : new DecelerateInterpolator() : new AccelerateDecelerateInterpolator() : new LinearInterpolator();
        }
        if (resourceId != 0) {
            iArr = resources.getIntArray(resourceId);
        }
        Builder gradients = new Builder(context2).speed(f).progressiveStartSpeed(f2).progressiveStopSpeed(f3).interpolator(interpolator).sectionsCount(integer).separatorLength(dimensionPixelSize).strokeWidth(dimension).reversed(z).mirrorMode(z2).progressiveStart(z3).gradients(z5);
        if (drawable != null) {
            gradients.backgroundDrawable(drawable);
        }
        if (z4) {
            gradients.generateBackgroundUsingColors();
        }
        if (iArr == null || iArr.length <= 0) {
            gradients.color(i);
        } else {
            gradients.colors(iArr);
        }
        setIndeterminateDrawable(gradients.build());
    }

    public void applyStyle(int i) {
        int resourceId;
        Interpolator interpolator = null;
        i = getContext().obtainStyledAttributes(null, R$styleable.SmoothProgressBar, 0, i);
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_color)) {
            setSmoothProgressDrawableColor(i.getColor(R$styleable.SmoothProgressBar_spb_color, 0));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_colors)) {
            resourceId = i.getResourceId(R$styleable.SmoothProgressBar_spb_colors, 0);
            if (resourceId != 0) {
                int[] intArray = getResources().getIntArray(resourceId);
                if (intArray != null && intArray.length > 0) {
                    setSmoothProgressDrawableColors(intArray);
                }
            }
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_sections_count)) {
            setSmoothProgressDrawableSectionsCount(i.getInteger(R$styleable.SmoothProgressBar_spb_sections_count, 0));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_stroke_separator_length)) {
            setSmoothProgressDrawableSeparatorLength(i.getDimensionPixelSize(R$styleable.SmoothProgressBar_spb_stroke_separator_length, 0));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_stroke_width)) {
            setSmoothProgressDrawableStrokeWidth(i.getDimension(R$styleable.SmoothProgressBar_spb_stroke_width, 0.0f));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_speed)) {
            setSmoothProgressDrawableSpeed(i.getFloat(R$styleable.SmoothProgressBar_spb_speed, 0.0f));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_progressiveStart_speed)) {
            setSmoothProgressDrawableProgressiveStartSpeed(i.getFloat(R$styleable.SmoothProgressBar_spb_progressiveStart_speed, 0.0f));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_progressiveStop_speed)) {
            setSmoothProgressDrawableProgressiveStopSpeed(i.getFloat(R$styleable.SmoothProgressBar_spb_progressiveStop_speed, 0.0f));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_reversed)) {
            setSmoothProgressDrawableReversed(i.getBoolean(R$styleable.SmoothProgressBar_spb_reversed, false));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_mirror_mode)) {
            setSmoothProgressDrawableMirrorMode(i.getBoolean(R$styleable.SmoothProgressBar_spb_mirror_mode, false));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_progressiveStart_activated)) {
            setProgressiveStartActivated(i.getBoolean(R$styleable.SmoothProgressBar_spb_progressiveStart_activated, false));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_progressiveStart_activated)) {
            setProgressiveStartActivated(i.getBoolean(R$styleable.SmoothProgressBar_spb_progressiveStart_activated, false));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_gradients)) {
            setSmoothProgressDrawableUseGradients(i.getBoolean(R$styleable.SmoothProgressBar_spb_gradients, false));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_generate_background_with_colors) && i.getBoolean(R$styleable.SmoothProgressBar_spb_generate_background_with_colors, false)) {
            setSmoothProgressDrawableBackgroundDrawable(SmoothProgressBarUtils.generateDrawableWithColors(checkIndeterminateDrawable().getColors(), checkIndeterminateDrawable().getStrokeWidth()));
        }
        if (i.hasValue(R$styleable.SmoothProgressBar_spb_interpolator)) {
            resourceId = i.getInteger(R$styleable.SmoothProgressBar_spb_interpolator, -1);
            if (resourceId == 0) {
                interpolator = new AccelerateInterpolator();
            } else if (resourceId == 1) {
                interpolator = new LinearInterpolator();
            } else if (resourceId == 2) {
                interpolator = new AccelerateDecelerateInterpolator();
            } else if (resourceId == 3) {
                interpolator = new DecelerateInterpolator();
            }
            if (interpolator != null) {
                setInterpolator(interpolator);
            }
        }
        i.recycle();
    }

    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isIndeterminate() && (getIndeterminateDrawable() instanceof SmoothProgressDrawable) && !((SmoothProgressDrawable) getIndeterminateDrawable()).isRunning()) {
            getIndeterminateDrawable().draw(canvas);
        }
    }

    private SmoothProgressDrawable checkIndeterminateDrawable() {
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null && (indeterminateDrawable instanceof SmoothProgressDrawable)) {
            return (SmoothProgressDrawable) indeterminateDrawable;
        }
        throw new RuntimeException("The drawable is not a SmoothProgressDrawable");
    }

    public void setInterpolator(Interpolator interpolator) {
        super.setInterpolator(interpolator);
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null && (indeterminateDrawable instanceof SmoothProgressDrawable)) {
            ((SmoothProgressDrawable) indeterminateDrawable).setInterpolator(interpolator);
        }
    }

    public void setSmoothProgressDrawableInterpolator(Interpolator interpolator) {
        checkIndeterminateDrawable().setInterpolator(interpolator);
    }

    public void setSmoothProgressDrawableColors(int[] iArr) {
        checkIndeterminateDrawable().setColors(iArr);
    }

    public void setSmoothProgressDrawableColor(int i) {
        checkIndeterminateDrawable().setColor(i);
    }

    public void setSmoothProgressDrawableSpeed(float f) {
        checkIndeterminateDrawable().setSpeed(f);
    }

    public void setSmoothProgressDrawableProgressiveStartSpeed(float f) {
        checkIndeterminateDrawable().setProgressiveStartSpeed(f);
    }

    public void setSmoothProgressDrawableProgressiveStopSpeed(float f) {
        checkIndeterminateDrawable().setProgressiveStopSpeed(f);
    }

    public void setSmoothProgressDrawableSectionsCount(int i) {
        checkIndeterminateDrawable().setSectionsCount(i);
    }

    public void setSmoothProgressDrawableSeparatorLength(int i) {
        checkIndeterminateDrawable().setSeparatorLength(i);
    }

    public void setSmoothProgressDrawableStrokeWidth(float f) {
        checkIndeterminateDrawable().setStrokeWidth(f);
    }

    public void setSmoothProgressDrawableReversed(boolean z) {
        checkIndeterminateDrawable().setReversed(z);
    }

    public void setSmoothProgressDrawableMirrorMode(boolean z) {
        checkIndeterminateDrawable().setMirrorMode(z);
    }

    public void setProgressiveStartActivated(boolean z) {
        checkIndeterminateDrawable().setProgressiveStartActivated(z);
    }

    public void setSmoothProgressDrawableCallbacks(Callbacks callbacks) {
        checkIndeterminateDrawable().setCallbacks(callbacks);
    }

    public void setSmoothProgressDrawableBackgroundDrawable(Drawable drawable) {
        checkIndeterminateDrawable().setBackgroundDrawable(drawable);
    }

    public void setSmoothProgressDrawableUseGradients(boolean z) {
        checkIndeterminateDrawable().setUseGradients(z);
    }

    public void progressiveStart() {
        checkIndeterminateDrawable().progressiveStart();
    }

    public void progressiveStop() {
        checkIndeterminateDrawable().progressiveStop();
    }
}
