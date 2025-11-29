package com.google.android.exoplayer2.p200ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout */
/* loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: a */
    public static final int f19735a = 0;

    /* renamed from: b */
    public static final int f19736b = 1;

    /* renamed from: c */
    public static final int f19737c = 2;

    /* renamed from: d */
    public static final int f19738d = 3;

    /* renamed from: e */
    public static final int f19739e = 4;

    /* renamed from: f */
    private static final float f19740f = 0.01f;

    /* renamed from: g */
    private final RunnableC2804b f19741g;

    /* renamed from: h */
    private AbstractC2803a f19742h;

    /* renamed from: i */
    private float f19743i;

    /* renamed from: j */
    private int f19744j;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$ResizeMode */
    /* loaded from: classes.dex */
    public @interface ResizeMode {
    }

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC2803a {
        /* renamed from: a */
        void m23470a(float f, float f2, boolean z);
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19744j = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2824R.styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.f19744j = obtainStyledAttributes.getInt(C2824R.styleable.AspectRatioFrameLayout_resize_mode, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f19741g = new RunnableC2804b();
    }

    public void setAspectRatio(float f) {
        if (this.f19743i != f) {
            this.f19743i = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(AbstractC2803a aVar) {
        this.f19742h = aVar;
    }

    public int getResizeMode() {
        return this.f19744j;
    }

    public void setResizeMode(int i) {
        if (this.f19744j != i) {
            this.f19744j = i;
            requestLayout();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f19743i > 0.0f) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f = measuredWidth;
            float f2 = measuredHeight;
            float f3 = f / f2;
            float f4 = (this.f19743i / f3) - 1.0f;
            if (Math.abs(f4) <= f19740f) {
                this.f19741g.m23469a(this.f19743i, f3, false);
                return;
            }
            int i3 = this.f19744j;
            if (i3 != 4) {
                switch (i3) {
                    case 0:
                        if (f4 <= 0.0f) {
                            measuredWidth = (int) (f2 * this.f19743i);
                            break;
                        } else {
                            measuredHeight = (int) (f / this.f19743i);
                            break;
                        }
                    case 1:
                        measuredHeight = (int) (f / this.f19743i);
                        break;
                    case 2:
                        measuredWidth = (int) (f2 * this.f19743i);
                        break;
                }
            } else if (f4 > 0.0f) {
                measuredWidth = (int) (f2 * this.f19743i);
            } else {
                measuredHeight = (int) (f / this.f19743i);
            }
            this.f19741g.m23469a(this.f19743i, f3, true);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$b */
    /* loaded from: classes.dex */
    private final class RunnableC2804b implements Runnable {

        /* renamed from: b */
        private float f19746b;

        /* renamed from: c */
        private float f19747c;

        /* renamed from: d */
        private boolean f19748d;

        /* renamed from: e */
        private boolean f19749e;

        private RunnableC2804b() {
        }

        /* renamed from: a */
        public void m23469a(float f, float f2, boolean z) {
            this.f19746b = f;
            this.f19747c = f2;
            this.f19748d = z;
            if (!this.f19749e) {
                this.f19749e = true;
                AspectRatioFrameLayout.this.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19749e = false;
            if (AspectRatioFrameLayout.this.f19742h != null) {
                AspectRatioFrameLayout.this.f19742h.m23470a(this.f19746b, this.f19747c, this.f19748d);
            }
        }
    }
}
