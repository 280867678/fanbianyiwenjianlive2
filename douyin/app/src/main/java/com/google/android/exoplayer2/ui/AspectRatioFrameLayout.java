package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {
    public static final int s0 = 0;
    public static final int t0 = 1;
    public static final int u0 = 2;
    public static final int v0 = 3;
    public static final int w0 = 4;
    private static final float x0 = 0.01f;
    private final c o0;
    private b p0;
    private float q0;
    private int r0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ResizeMode {
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(float f, float f2, boolean z);
    }

    /* loaded from: classes.dex */
    private final class c implements Runnable {
        private float o0;
        private float p0;
        private boolean q0;
        private boolean r0;

        private c() {
        }

        public void a(float f, float f2, boolean z) {
            this.o0 = f;
            this.p0 = f2;
            this.q0 = z;
            if (!this.r0) {
                this.r0 = true;
                AspectRatioFrameLayout.this.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.r0 = false;
            if (AspectRatioFrameLayout.this.p0 != null) {
                AspectRatioFrameLayout.this.p0.a(this.o0, this.p0, this.q0);
            }
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public int getResizeMode() {
        return this.r0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        float f;
        float f2;
        super.onMeasure(i, i2);
        if (this.q0 > 0.0f) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f3 = measuredWidth;
            float f4 = measuredHeight;
            float f5 = f3 / f4;
            float f6 = (this.q0 / f5) - 1.0f;
            if (Math.abs(f6) <= x0) {
                this.o0.a(this.q0, f5, false);
                return;
            }
            int i3 = this.r0;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        f = this.q0;
                    } else if (i3 == 4) {
                        if (f6 > 0.0f) {
                            f = this.q0;
                        } else {
                            f2 = this.q0;
                        }
                    }
                    measuredWidth = (int) (f4 * f);
                } else {
                    f2 = this.q0;
                }
                measuredHeight = (int) (f3 / f2);
            } else if (f6 > 0.0f) {
                f2 = this.q0;
                measuredHeight = (int) (f3 / f2);
            } else {
                f = this.q0;
                measuredWidth = (int) (f4 * f);
            }
            this.o0.a(this.q0, f5, true);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    public void setAspectRatio(float f) {
        if (this.q0 != f) {
            this.q0 = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(b bVar) {
        this.p0 = bVar;
    }

    public void setResizeMode(int i) {
        if (this.r0 != i) {
            this.r0 = i;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r0 = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.r0 = obtainStyledAttributes.getInt(R.styleable.AspectRatioFrameLayout_resize_mode, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.o0 = new c();
    }
}
