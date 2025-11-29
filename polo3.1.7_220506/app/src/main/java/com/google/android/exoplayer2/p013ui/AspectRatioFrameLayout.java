package com.google.android.exoplayer2.p013ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.fastjson.util.AntiCollisionHashMap;

/* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout */
/* loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: b */
    public final RunnableC1492c f3590b;

    /* renamed from: c */
    public AbstractC1491b f3591c;

    /* renamed from: d */
    public float f3592d;

    /* renamed from: e */
    public int f3593e;

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC1491b {
        /* renamed from: a */
        void m19032a(float f, float f2, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$c */
    /* loaded from: classes.dex */
    public final class RunnableC1492c implements Runnable {

        /* renamed from: b */
        public float f3594b;

        /* renamed from: c */
        public float f3595c;

        /* renamed from: d */
        public boolean f3596d;

        /* renamed from: e */
        public boolean f3597e;

        public RunnableC1492c() {
        }

        /* renamed from: a */
        public void m19031a(float f, float f2, boolean z) {
            this.f3594b = f;
            this.f3595c = f2;
            this.f3596d = z;
            if (!this.f3597e) {
                this.f3597e = true;
                AspectRatioFrameLayout.this.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3597e = false;
            if (AspectRatioFrameLayout.this.f3591c != null) {
                AspectRatioFrameLayout.this.f3591c.m19032a(this.f3594b, this.f3595c, this.f3596d);
            }
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public int getResizeMode() {
        return this.f3593e;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        float f;
        float f2;
        super.onMeasure(i, i2);
        if (this.f3592d > 0.0f) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f3 = measuredWidth;
            float f4 = measuredHeight;
            float f5 = f3 / f4;
            float f6 = (this.f3592d / f5) - 1.0f;
            if (Math.abs(f6) <= 0.01f) {
                this.f3590b.m19031a(this.f3592d, f5, false);
                return;
            }
            int i3 = this.f3593e;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        f = this.f3592d;
                    } else if (i3 == 4) {
                        if (f6 > 0.0f) {
                            f = this.f3592d;
                        } else {
                            f2 = this.f3592d;
                        }
                    }
                    measuredWidth = (int) (f4 * f);
                } else {
                    f2 = this.f3592d;
                }
                measuredHeight = (int) (f3 / f2);
            } else if (f6 > 0.0f) {
                f2 = this.f3592d;
                measuredHeight = (int) (f3 / f2);
            } else {
                f = this.f3592d;
                measuredWidth = (int) (f4 * f);
            }
            this.f3590b.m19031a(this.f3592d, f5, true);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(measuredHeight, AntiCollisionHashMap.MAXIMUM_CAPACITY));
        }
    }

    public void setAspectRatio(float f) {
        if (this.f3592d != f) {
            this.f3592d = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(AbstractC1491b bVar) {
        this.f3591c = bVar;
    }

    public void setResizeMode(int i) {
        if (this.f3593e != i) {
            this.f3593e = i;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3593e = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.f3593e = obtainStyledAttributes.getInt(R$styleable.AspectRatioFrameLayout_resize_mode, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f3590b = new RunnableC1492c();
    }
}
