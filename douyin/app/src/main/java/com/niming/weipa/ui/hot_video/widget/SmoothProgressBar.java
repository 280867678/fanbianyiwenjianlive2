package com.niming.weipa.ui.hot_video.widget;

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
import com.niming.weipa.R;
import com.niming.weipa.ui.hot_video.widget.d;

/* loaded from: classes2.dex */
public class SmoothProgressBar extends ProgressBar {
    private static final int o0 = 0;
    private static final int p0 = 1;
    private static final int q0 = 2;
    private static final int r0 = 3;

    public SmoothProgressBar(Context context) {
        this(context, null);
    }

    private d c() {
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null && (indeterminateDrawable instanceof d)) {
            return (d) indeterminateDrawable;
        }
        throw new RuntimeException("The drawable is not a SmoothProgressDrawable");
    }

    public void a(int i) {
        int resourceId;
        int[] intArray;
        Interpolator interpolator = null;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, R.styleable.SmoothProgressBar, 0, i);
        if (obtainStyledAttributes.hasValue(2)) {
            setSmoothProgressDrawableColor(obtainStyledAttributes.getColor(2, 0));
        }
        if (obtainStyledAttributes.hasValue(3) && (resourceId = obtainStyledAttributes.getResourceId(3, 0)) != 0 && (intArray = getResources().getIntArray(resourceId)) != null && intArray.length > 0) {
            setSmoothProgressDrawableColors(intArray);
        }
        if (obtainStyledAttributes.hasValue(12)) {
            setSmoothProgressDrawableSectionsCount(obtainStyledAttributes.getInteger(12, 0));
        }
        if (obtainStyledAttributes.hasValue(14)) {
            setSmoothProgressDrawableSeparatorLength(obtainStyledAttributes.getDimensionPixelSize(14, 0));
        }
        if (obtainStyledAttributes.hasValue(15)) {
            setSmoothProgressDrawableStrokeWidth(obtainStyledAttributes.getDimension(15, 0.0f));
        }
        if (obtainStyledAttributes.hasValue(13)) {
            setSmoothProgressDrawableSpeed(obtainStyledAttributes.getFloat(13, 0.0f));
        }
        if (obtainStyledAttributes.hasValue(9)) {
            setSmoothProgressDrawableProgressiveStartSpeed(obtainStyledAttributes.getFloat(9, 0.0f));
        }
        if (obtainStyledAttributes.hasValue(10)) {
            setSmoothProgressDrawableProgressiveStopSpeed(obtainStyledAttributes.getFloat(10, 0.0f));
        }
        if (obtainStyledAttributes.hasValue(11)) {
            setSmoothProgressDrawableReversed(obtainStyledAttributes.getBoolean(11, false));
        }
        if (obtainStyledAttributes.hasValue(7)) {
            setSmoothProgressDrawableMirrorMode(obtainStyledAttributes.getBoolean(7, false));
        }
        if (obtainStyledAttributes.hasValue(8)) {
            setProgressiveStartActivated(obtainStyledAttributes.getBoolean(8, false));
        }
        if (obtainStyledAttributes.hasValue(8)) {
            setProgressiveStartActivated(obtainStyledAttributes.getBoolean(8, false));
        }
        if (obtainStyledAttributes.hasValue(5)) {
            setSmoothProgressDrawableUseGradients(obtainStyledAttributes.getBoolean(5, false));
        }
        if (obtainStyledAttributes.hasValue(4) && obtainStyledAttributes.getBoolean(4, false)) {
            setSmoothProgressDrawableBackgroundDrawable(c.a(c().c(), c().d()));
        }
        if (obtainStyledAttributes.hasValue(6)) {
            int integer = obtainStyledAttributes.getInteger(6, -1);
            if (integer == 0) {
                interpolator = new AccelerateInterpolator();
            } else if (integer == 1) {
                interpolator = new LinearInterpolator();
            } else if (integer == 2) {
                interpolator = new AccelerateDecelerateInterpolator();
            } else if (integer == 3) {
                interpolator = new DecelerateInterpolator();
            }
            if (interpolator != null) {
                setInterpolator(interpolator);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public void b() {
        c().h();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isIndeterminate() && (getIndeterminateDrawable() instanceof d) && !((d) getIndeterminateDrawable()).isRunning()) {
            getIndeterminateDrawable().draw(canvas);
        }
    }

    @Override // android.widget.ProgressBar
    public void setInterpolator(Interpolator interpolator) {
        super.setInterpolator(interpolator);
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null && (indeterminateDrawable instanceof d)) {
            ((d) indeterminateDrawable).a(interpolator);
        }
    }

    public void setProgressiveStartActivated(boolean z) {
        c().b(z);
    }

    public void setSmoothProgressDrawableBackgroundDrawable(Drawable drawable) {
        c().a(drawable);
    }

    public void setSmoothProgressDrawableCallbacks(d.c cVar) {
        c().a(cVar);
    }

    public void setSmoothProgressDrawableColor(int i) {
        c().b(i);
    }

    public void setSmoothProgressDrawableColors(int[] iArr) {
        c().a(iArr);
    }

    public void setSmoothProgressDrawableInterpolator(Interpolator interpolator) {
        c().a(interpolator);
    }

    public void setSmoothProgressDrawableMirrorMode(boolean z) {
        c().a(z);
    }

    public void setSmoothProgressDrawableProgressiveStartSpeed(float f) {
        c().a(f);
    }

    public void setSmoothProgressDrawableProgressiveStopSpeed(float f) {
        c().b(f);
    }

    public void setSmoothProgressDrawableReversed(boolean z) {
        c().c(z);
    }

    public void setSmoothProgressDrawableSectionsCount(int i) {
        c().c(i);
    }

    public void setSmoothProgressDrawableSeparatorLength(int i) {
        c().d(i);
    }

    public void setSmoothProgressDrawableSpeed(float f) {
        c().c(f);
    }

    public void setSmoothProgressDrawableStrokeWidth(float f) {
        c().d(f);
    }

    public void setSmoothProgressDrawableUseGradients(boolean z) {
        c().d(z);
    }

    public SmoothProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.wechat.zeroone_twenty_five_0125.R.attr.spbStyle);
    }

    public SmoothProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (isInEditMode()) {
            setIndeterminateDrawable(new d.b(context, true).a());
            return;
        }
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SmoothProgressBar, i, 0);
        int color = obtainStyledAttributes.getColor(2, resources.getColor(com.wechat.zeroone_twenty_five_0125.R.color.spb_default_color));
        int integer = obtainStyledAttributes.getInteger(12, resources.getInteger(com.wechat.zeroone_twenty_five_0125.R.integer.spb_default_sections_count));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(14, resources.getDimensionPixelSize(com.wechat.zeroone_twenty_five_0125.R.dimen.spb_default_stroke_separator_length));
        float dimension = obtainStyledAttributes.getDimension(15, resources.getDimension(com.wechat.zeroone_twenty_five_0125.R.dimen.spb_default_stroke_width));
        float f = obtainStyledAttributes.getFloat(13, Float.parseFloat(resources.getString(com.wechat.zeroone_twenty_five_0125.R.string.spb_default_speed)));
        float f2 = obtainStyledAttributes.getFloat(9, f);
        float f3 = obtainStyledAttributes.getFloat(10, f);
        int integer2 = obtainStyledAttributes.getInteger(6, -1);
        boolean z = obtainStyledAttributes.getBoolean(11, resources.getBoolean(com.wechat.zeroone_twenty_five_0125.R.bool.spb_default_reversed));
        boolean z2 = obtainStyledAttributes.getBoolean(7, resources.getBoolean(com.wechat.zeroone_twenty_five_0125.R.bool.spb_default_mirror_mode));
        int resourceId = obtainStyledAttributes.getResourceId(3, 0);
        boolean z3 = obtainStyledAttributes.getBoolean(8, resources.getBoolean(com.wechat.zeroone_twenty_five_0125.R.bool.spb_default_progressiveStart_activated));
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        boolean z4 = obtainStyledAttributes.getBoolean(4, false);
        boolean z5 = obtainStyledAttributes.getBoolean(5, false);
        obtainStyledAttributes.recycle();
        int[] iArr = null;
        Interpolator interpolator = integer2 == -1 ? getInterpolator() : null;
        if (interpolator == null) {
            if (integer2 == 1) {
                interpolator = new LinearInterpolator();
            } else if (integer2 == 2) {
                interpolator = new AccelerateDecelerateInterpolator();
            } else if (integer2 != 3) {
                interpolator = new AccelerateInterpolator();
            } else {
                interpolator = new DecelerateInterpolator();
            }
        }
        iArr = resourceId != 0 ? resources.getIntArray(resourceId) : iArr;
        d.b a2 = new d.b(context).c(f).a(f2).b(f3).a(interpolator).b(integer).c(dimensionPixelSize).d(dimension).d(z).b(z2).c(z3).a(z5);
        if (drawable != null) {
            a2.a(drawable);
        }
        if (z4) {
            a2.b();
        }
        if (iArr == null || iArr.length <= 0) {
            a2.a(color);
        } else {
            a2.a(iArr);
        }
        setIndeterminateDrawable(a2.a());
    }

    public void a() {
        c().g();
    }
}
