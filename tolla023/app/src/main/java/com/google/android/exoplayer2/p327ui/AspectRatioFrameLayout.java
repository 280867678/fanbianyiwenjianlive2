package com.google.android.exoplayer2.p327ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout */
/* loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: a */
    private final RunnableC4460c f16790a;

    /* renamed from: b */
    private AbstractC4459b f16791b;

    /* renamed from: c */
    private float f16792c;

    /* renamed from: d */
    private int f16793d;

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC4459b {
        /* renamed from: a */
        void m12581a(float f, float f2, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$c */
    /* loaded from: classes.dex */
    private final class RunnableC4460c implements Runnable {

        /* renamed from: a */
        private float f16794a;

        /* renamed from: b */
        private float f16795b;

        /* renamed from: c */
        private boolean f16796c;

        /* renamed from: d */
        private boolean f16797d;

        private RunnableC4460c() {
        }

        /* renamed from: a */
        public void m12580a(float f, float f2, boolean z) {
            this.f16794a = f;
            this.f16795b = f2;
            this.f16796c = z;
            if (!this.f16797d) {
                this.f16797d = true;
                AspectRatioFrameLayout.this.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16797d = false;
            if (AspectRatioFrameLayout.this.f16791b == null) {
                return;
            }
            AspectRatioFrameLayout.this.f16791b.m12581a(this.f16794a, this.f16795b, this.f16796c);
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16793d = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4517p0.f17261a, 0, 0);
            try {
                this.f16793d = obtainStyledAttributes.getInt(C4517p0.f17263b, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f16790a = new RunnableC4460c();
    }

    public int getResizeMode() {
        return this.f16793d;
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
        if (this.f16792c <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f = measuredWidth;
        float f2 = measuredHeight;
        float f3 = f / f2;
        float f4 = (this.f16792c / f3) - 1.0f;
        if (Math.abs(f4) <= 0.01f) {
            this.f16790a.m12580a(this.f16792c, f3, false);
            return;
        }
        int i3 = this.f16793d;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 4) {
                    }
                }
                measuredWidth = (int) (f2 * this.f16792c);
            }
            measuredHeight = (int) (f / this.f16792c);
        }
        this.f16790a.m12580a(this.f16792c, f3, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f) {
        if (this.f16792c != f) {
            this.f16792c = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(AbstractC4459b abstractC4459b) {
        this.f16791b = abstractC4459b;
    }

    public void setResizeMode(int i) {
        if (this.f16793d != i) {
            this.f16793d = i;
            requestLayout();
        }
    }
}
