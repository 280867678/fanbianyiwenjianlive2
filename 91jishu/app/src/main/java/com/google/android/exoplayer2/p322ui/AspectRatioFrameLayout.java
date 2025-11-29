package com.google.android.exoplayer2.p322ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout */
/* loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: a */
    private final RunnableC4387c f16617a;

    /* renamed from: b */
    private AbstractC4386b f16618b;

    /* renamed from: c */
    private float f16619c;

    /* renamed from: d */
    private int f16620d;

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC4386b {
        /* renamed from: a */
        void m11671a(float f, float f2, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$c */
    /* loaded from: classes.dex */
    private final class RunnableC4387c implements Runnable {

        /* renamed from: a */
        private float f16621a;

        /* renamed from: b */
        private float f16622b;

        /* renamed from: c */
        private boolean f16623c;

        /* renamed from: d */
        private boolean f16624d;

        private RunnableC4387c() {
        }

        /* renamed from: a */
        public void m11670a(float f, float f2, boolean z) {
            this.f16621a = f;
            this.f16622b = f2;
            this.f16623c = z;
            if (!this.f16624d) {
                this.f16624d = true;
                AspectRatioFrameLayout.this.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16624d = false;
            if (AspectRatioFrameLayout.this.f16618b == null) {
                return;
            }
            AspectRatioFrameLayout.this.f16618b.m11671a(this.f16621a, this.f16622b, this.f16623c);
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16620d = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4444p0.f17088a, 0, 0);
            try {
                this.f16620d = obtainStyledAttributes.getInt(C4444p0.f17090b, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f16617a = new RunnableC4387c();
    }

    public int getResizeMode() {
        return this.f16620d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
        if (r4 > 0.0f) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
        if (r4 > 0.0f) goto L21;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f16619c <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f = measuredWidth;
        float f2 = measuredHeight;
        float f3 = f / f2;
        float f4 = (this.f16619c / f3) - 1.0f;
        if (Math.abs(f4) <= 0.01f) {
            this.f16617a.m11670a(this.f16619c, f3, false);
            return;
        }
        int i3 = this.f16620d;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 4) {
                    }
                }
                measuredWidth = (int) (f2 * this.f16619c);
            }
            measuredHeight = (int) (f / this.f16619c);
        }
        this.f16617a.m11670a(this.f16619c, f3, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f) {
        if (this.f16619c != f) {
            this.f16619c = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(AbstractC4386b abstractC4386b) {
        this.f16618b = abstractC4386b;
    }

    public void setResizeMode(int i) {
        if (this.f16620d != i) {
            this.f16620d = i;
            requestLayout();
        }
    }
}
