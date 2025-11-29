package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.fastjson.util.AntiCollisionHashMap;

/* loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public final c f2568b;

    /* renamed from: c  reason: collision with root package name */
    public b f2569c;

    /* renamed from: d  reason: collision with root package name */
    public float f2570d;

    /* renamed from: e  reason: collision with root package name */
    public int f2571e;

    /* loaded from: classes.dex */
    public interface b {
        void a(float f2, float f3, boolean z);
    }

    /* loaded from: classes.dex */
    public final class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public float f2572b;

        /* renamed from: c  reason: collision with root package name */
        public float f2573c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f2574d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f2575e;

        public c() {
        }

        public void a(float f2, float f3, boolean z) {
            this.f2572b = f2;
            this.f2573c = f3;
            this.f2574d = z;
            if (!this.f2575e) {
                this.f2575e = true;
                AspectRatioFrameLayout.this.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2575e = false;
            if (AspectRatioFrameLayout.this.f2569c != null) {
                AspectRatioFrameLayout.this.f2569c.a(this.f2572b, this.f2573c, this.f2574d);
            }
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public int getResizeMode() {
        return this.f2571e;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        float f2;
        float f3;
        super.onMeasure(i2, i3);
        if (this.f2570d > 0.0f) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f4 = measuredWidth;
            float f5 = measuredHeight;
            float f6 = f4 / f5;
            float f7 = (this.f2570d / f6) - 1.0f;
            if (Math.abs(f7) <= 0.01f) {
                this.f2568b.a(this.f2570d, f6, false);
                return;
            }
            int i4 = this.f2571e;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 2) {
                        f2 = this.f2570d;
                    } else if (i4 == 4) {
                        if (f7 > 0.0f) {
                            f2 = this.f2570d;
                        } else {
                            f3 = this.f2570d;
                        }
                    }
                    measuredWidth = (int) (f5 * f2);
                } else {
                    f3 = this.f2570d;
                }
                measuredHeight = (int) (f4 / f3);
            } else if (f7 > 0.0f) {
                f3 = this.f2570d;
                measuredHeight = (int) (f4 / f3);
            } else {
                f2 = this.f2570d;
                measuredWidth = (int) (f5 * f2);
            }
            this.f2568b.a(this.f2570d, f6, true);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(measuredHeight, AntiCollisionHashMap.MAXIMUM_CAPACITY));
        }
    }

    public void setAspectRatio(float f2) {
        if (this.f2570d != f2) {
            this.f2570d = f2;
            requestLayout();
        }
    }

    public void setAspectRatioListener(b bVar) {
        this.f2569c = bVar;
    }

    public void setResizeMode(int i2) {
        if (this.f2571e != i2) {
            this.f2571e = i2;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2571e = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.f2571e = obtainStyledAttributes.getInt(R$styleable.AspectRatioFrameLayout_resize_mode, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f2568b = new c();
    }
}
