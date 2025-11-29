package com.niming.weipa.p298ui.hot_video.widget;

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
import com.niming.weipa.C5205R;
import com.niming.weipa.p298ui.hot_video.widget.SmoothProgressDrawable;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.hot_video.widget.SmoothProgressBar */
/* loaded from: classes2.dex */
public class SmoothProgressBar extends ProgressBar {

    /* renamed from: a */
    private static final int f30966a = 0;

    /* renamed from: b */
    private static final int f30967b = 1;

    /* renamed from: c */
    private static final int f30968c = 2;

    /* renamed from: d */
    private static final int f30969d = 3;

    public SmoothProgressBar(Context context) {
        this(context, null);
    }

    public SmoothProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.spbStyle);
    }

    public SmoothProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (isInEditMode()) {
            setIndeterminateDrawable(new SmoothProgressDrawable.C5914a(context, true).m8778a());
            return;
        }
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.SmoothProgressBar, i, 0);
        int color = obtainStyledAttributes.getColor(2, resources.getColor(R.color.spb_default_color));
        int integer = obtainStyledAttributes.getInteger(12, resources.getInteger(R.integer.spb_default_sections_count));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(14, resources.getDimensionPixelSize(R.dimen.spb_default_stroke_separator_length));
        float dimension = obtainStyledAttributes.getDimension(15, resources.getDimension(R.dimen.spb_default_stroke_width));
        float f = obtainStyledAttributes.getFloat(13, Float.parseFloat(resources.getString(R.string.spb_default_speed)));
        float f2 = obtainStyledAttributes.getFloat(9, f);
        float f3 = obtainStyledAttributes.getFloat(10, f);
        int integer2 = obtainStyledAttributes.getInteger(6, -1);
        boolean z = obtainStyledAttributes.getBoolean(11, resources.getBoolean(R.bool.spb_default_reversed));
        boolean z2 = obtainStyledAttributes.getBoolean(7, resources.getBoolean(R.bool.spb_default_mirror_mode));
        int resourceId = obtainStyledAttributes.getResourceId(3, 0);
        boolean z3 = obtainStyledAttributes.getBoolean(8, resources.getBoolean(R.bool.spb_default_progressiveStart_activated));
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        boolean z4 = obtainStyledAttributes.getBoolean(4, false);
        boolean z5 = obtainStyledAttributes.getBoolean(5, false);
        obtainStyledAttributes.recycle();
        int[] iArr = null;
        Interpolator interpolator = integer2 == -1 ? getInterpolator() : null;
        if (interpolator == null) {
            switch (integer2) {
                case 1:
                    interpolator = new LinearInterpolator();
                    break;
                case 2:
                    interpolator = new AccelerateDecelerateInterpolator();
                    break;
                case 3:
                    interpolator = new DecelerateInterpolator();
                    break;
                default:
                    interpolator = new AccelerateInterpolator();
                    break;
            }
        }
        iArr = resourceId != 0 ? resources.getIntArray(resourceId) : iArr;
        SmoothProgressDrawable.C5914a d = new SmoothProgressDrawable.C5914a(context).m8768b(f).m8764c(f2).m8761d(f3).m8773a(interpolator).m8776a(integer).m8767b(dimensionPixelSize).m8777a(dimension).m8771a(z).m8766b(z2).m8762c(z3).m8760d(z5);
        if (drawable != null) {
            d.m8774a(drawable);
        }
        if (z4) {
            d.m8769b();
        }
        if (iArr == null || iArr.length <= 0) {
            d.m8763c(color);
        } else {
            d.m8770a(iArr);
        }
        setIndeterminateDrawable(d.m8778a());
    }

    /* renamed from: a */
    public void m8842a(int i) {
        int resourceId;
        int[] intArray;
        Interpolator interpolator = null;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, C5205R.styleable.SmoothProgressBar, 0, i);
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
            setSmoothProgressDrawableBackgroundDrawable(SmoothProgressBarUtils.m8822a(m8840c().m8807b(), m8840c().m8800c()));
        }
        if (obtainStyledAttributes.hasValue(6)) {
            switch (obtainStyledAttributes.getInteger(6, -1)) {
                case 0:
                    interpolator = new AccelerateInterpolator();
                    break;
                case 1:
                    interpolator = new LinearInterpolator();
                    break;
                case 2:
                    interpolator = new AccelerateDecelerateInterpolator();
                    break;
                case 3:
                    interpolator = new DecelerateInterpolator();
                    break;
            }
            if (interpolator != null) {
                setInterpolator(interpolator);
            }
        }
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isIndeterminate() && (getIndeterminateDrawable() instanceof SmoothProgressDrawable) && !((SmoothProgressDrawable) getIndeterminateDrawable()).isRunning()) {
            getIndeterminateDrawable().draw(canvas);
        }
    }

    /* renamed from: c */
    private SmoothProgressDrawable m8840c() {
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null && (indeterminateDrawable instanceof SmoothProgressDrawable)) {
            return (SmoothProgressDrawable) indeterminateDrawable;
        }
        throw new RuntimeException("The drawable is not a SmoothProgressDrawable");
    }

    @Override // android.widget.ProgressBar
    public void setInterpolator(Interpolator interpolator) {
        super.setInterpolator(interpolator);
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null && (indeterminateDrawable instanceof SmoothProgressDrawable)) {
            ((SmoothProgressDrawable) indeterminateDrawable).m8814a(interpolator);
        }
    }

    public void setSmoothProgressDrawableInterpolator(Interpolator interpolator) {
        m8840c().m8814a(interpolator);
    }

    public void setSmoothProgressDrawableColors(int[] iArr) {
        m8840c().m8808a(iArr);
    }

    public void setSmoothProgressDrawableColor(int i) {
        m8840c().m8819a(i);
    }

    public void setSmoothProgressDrawableSpeed(float f) {
        m8840c().m8820a(f);
    }

    public void setSmoothProgressDrawableProgressiveStartSpeed(float f) {
        m8840c().m8806b(f);
    }

    public void setSmoothProgressDrawableProgressiveStopSpeed(float f) {
        m8840c().m8799c(f);
    }

    public void setSmoothProgressDrawableSectionsCount(int i) {
        m8840c().m8805b(i);
    }

    public void setSmoothProgressDrawableSeparatorLength(int i) {
        m8840c().m8798c(i);
    }

    public void setSmoothProgressDrawableStrokeWidth(float f) {
        m8840c().m8794d(f);
    }

    public void setSmoothProgressDrawableReversed(boolean z) {
        m8840c().m8809a(z);
    }

    public void setSmoothProgressDrawableMirrorMode(boolean z) {
        m8840c().m8801b(z);
    }

    public void setProgressiveStartActivated(boolean z) {
        m8840c().m8796c(z);
    }

    public void setSmoothProgressDrawableCallbacks(SmoothProgressDrawable.AbstractC5915b bVar) {
        m8840c().m8813a(bVar);
    }

    public void setSmoothProgressDrawableBackgroundDrawable(Drawable drawable) {
        m8840c().m8815a(drawable);
    }

    public void setSmoothProgressDrawableUseGradients(boolean z) {
        m8840c().m8791d(z);
    }

    /* renamed from: a */
    public void m8843a() {
        m8840c().m8795d();
    }

    /* renamed from: b */
    public void m8841b() {
        m8840c().m8790e();
    }
}
