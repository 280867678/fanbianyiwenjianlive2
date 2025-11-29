package com.google.android.exoplayer2.p180ui;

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
    public static final int f17709a = 0;

    /* renamed from: b */
    public static final int f17710b = 1;

    /* renamed from: c */
    public static final int f17711c = 2;

    /* renamed from: d */
    public static final int f17712d = 3;

    /* renamed from: e */
    public static final int f17713e = 4;

    /* renamed from: f */
    private static final float f17714f = 0.01f;

    /* renamed from: g */
    private final RunnableC2442b f17715g;

    /* renamed from: h */
    private AbstractC2441a f17716h;

    /* renamed from: i */
    private float f17717i;

    /* renamed from: j */
    private int f17718j;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$ResizeMode */
    /* loaded from: classes.dex */
    public @interface ResizeMode {
    }

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC2441a {
        /* renamed from: a */
        void m20885a(float f, float f2, boolean z);
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17718j = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2462R.styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.f17718j = obtainStyledAttributes.getInt(C2462R.styleable.AspectRatioFrameLayout_resize_mode, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f17715g = new RunnableC2442b();
    }

    public void setAspectRatio(float f) {
        if (this.f17717i != f) {
            this.f17717i = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(AbstractC2441a aVar) {
        this.f17716h = aVar;
    }

    public int getResizeMode() {
        return this.f17718j;
    }

    public void setResizeMode(int i) {
        if (this.f17718j != i) {
            this.f17718j = i;
            requestLayout();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f17717i > 0.0f) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f = measuredWidth;
            float f2 = measuredHeight;
            float f3 = f / f2;
            float f4 = (this.f17717i / f3) - 1.0f;
            if (Math.abs(f4) <= f17714f) {
                this.f17715g.m20884a(this.f17717i, f3, false);
                return;
            }
            int i3 = this.f17718j;
            if (i3 != 4) {
                switch (i3) {
                    case 0:
                        if (f4 <= 0.0f) {
                            measuredWidth = (int) (f2 * this.f17717i);
                            break;
                        } else {
                            measuredHeight = (int) (f / this.f17717i);
                            break;
                        }
                    case 1:
                        measuredHeight = (int) (f / this.f17717i);
                        break;
                    case 2:
                        measuredWidth = (int) (f2 * this.f17717i);
                        break;
                }
            } else if (f4 > 0.0f) {
                measuredWidth = (int) (f2 * this.f17717i);
            } else {
                measuredHeight = (int) (f / this.f17717i);
            }
            this.f17715g.m20884a(this.f17717i, f3, true);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$b */
    /* loaded from: classes.dex */
    private final class RunnableC2442b implements Runnable {

        /* renamed from: b */
        private float f17720b;

        /* renamed from: c */
        private float f17721c;

        /* renamed from: d */
        private boolean f17722d;

        /* renamed from: e */
        private boolean f17723e;

        private RunnableC2442b() {
        }

        /* renamed from: a */
        public void m20884a(float f, float f2, boolean z) {
            this.f17720b = f;
            this.f17721c = f2;
            this.f17722d = z;
            if (!this.f17723e) {
                this.f17723e = true;
                AspectRatioFrameLayout.this.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17723e = false;
            if (AspectRatioFrameLayout.this.f17716h != null) {
                AspectRatioFrameLayout.this.f17716h.m20885a(this.f17720b, this.f17721c, this.f17722d);
            }
        }
    }
}
