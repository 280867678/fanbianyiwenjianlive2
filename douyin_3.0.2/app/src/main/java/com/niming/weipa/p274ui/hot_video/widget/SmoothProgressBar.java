package com.niming.weipa.p274ui.hot_video.widget;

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
import com.lili.dwalulu.R;
import com.niming.weipa.C4800R;
import com.niming.weipa.p274ui.hot_video.widget.SmoothProgressDrawable;

/* renamed from: com.niming.weipa.ui.hot_video.widget.SmoothProgressBar */
/* loaded from: classes2.dex */
public class SmoothProgressBar extends ProgressBar {

    /* renamed from: a */
    private static final int f27955a = 0;

    /* renamed from: b */
    private static final int f27956b = 1;

    /* renamed from: c */
    private static final int f27957c = 2;

    /* renamed from: d */
    private static final int f27958d = 3;

    public SmoothProgressBar(Context context) {
        this(context, null);
    }

    public SmoothProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.spbStyle);
    }

    public SmoothProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (isInEditMode()) {
            setIndeterminateDrawable(new SmoothProgressDrawable.C5155a(context, true).m7775a());
            return;
        }
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4800R.styleable.SmoothProgressBar, i, 0);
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
        SmoothProgressDrawable.C5155a d = new SmoothProgressDrawable.C5155a(context).m7765b(f).m7761c(f2).m7758d(f3).m7770a(interpolator).m7773a(integer).m7764b(dimensionPixelSize).m7774a(dimension).m7768a(z).m7763b(z2).m7759c(z3).m7757d(z5);
        if (drawable != null) {
            d.m7771a(drawable);
        }
        if (z4) {
            d.m7766b();
        }
        if (iArr == null || iArr.length <= 0) {
            d.m7760c(color);
        } else {
            d.m7767a(iArr);
        }
        setIndeterminateDrawable(d.m7775a());
    }

    /* renamed from: a */
    public void m7839a(int i) {
        int resourceId;
        int[] intArray;
        Interpolator interpolator = null;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, C4800R.styleable.SmoothProgressBar, 0, i);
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
            setSmoothProgressDrawableBackgroundDrawable(SmoothProgressBarUtils.m7819a(m7837c().m7804b(), m7837c().m7797c()));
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
    private SmoothProgressDrawable m7837c() {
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
            ((SmoothProgressDrawable) indeterminateDrawable).m7811a(interpolator);
        }
    }

    public void setSmoothProgressDrawableInterpolator(Interpolator interpolator) {
        m7837c().m7811a(interpolator);
    }

    public void setSmoothProgressDrawableColors(int[] iArr) {
        m7837c().m7805a(iArr);
    }

    public void setSmoothProgressDrawableColor(int i) {
        m7837c().m7816a(i);
    }

    public void setSmoothProgressDrawableSpeed(float f) {
        m7837c().m7817a(f);
    }

    public void setSmoothProgressDrawableProgressiveStartSpeed(float f) {
        m7837c().m7803b(f);
    }

    public void setSmoothProgressDrawableProgressiveStopSpeed(float f) {
        m7837c().m7796c(f);
    }

    public void setSmoothProgressDrawableSectionsCount(int i) {
        m7837c().m7802b(i);
    }

    public void setSmoothProgressDrawableSeparatorLength(int i) {
        m7837c().m7795c(i);
    }

    public void setSmoothProgressDrawableStrokeWidth(float f) {
        m7837c().m7791d(f);
    }

    public void setSmoothProgressDrawableReversed(boolean z) {
        m7837c().m7806a(z);
    }

    public void setSmoothProgressDrawableMirrorMode(boolean z) {
        m7837c().m7798b(z);
    }

    public void setProgressiveStartActivated(boolean z) {
        m7837c().m7793c(z);
    }

    public void setSmoothProgressDrawableCallbacks(SmoothProgressDrawable.AbstractC5156b bVar) {
        m7837c().m7810a(bVar);
    }

    public void setSmoothProgressDrawableBackgroundDrawable(Drawable drawable) {
        m7837c().m7812a(drawable);
    }

    public void setSmoothProgressDrawableUseGradients(boolean z) {
        m7837c().m7788d(z);
    }

    /* renamed from: a */
    public void m7840a() {
        m7837c().m7792d();
    }

    /* renamed from: b */
    public void m7838b() {
        m7837c().m7787e();
    }
}
