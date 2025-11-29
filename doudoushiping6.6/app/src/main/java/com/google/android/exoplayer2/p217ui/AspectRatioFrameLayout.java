package com.google.android.exoplayer2.p217ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout */
/* loaded from: classes4.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: a */
    public static final int f21858a = 0;

    /* renamed from: b */
    public static final int f21859b = 1;

    /* renamed from: c */
    public static final int f21860c = 2;

    /* renamed from: d */
    public static final int f21861d = 3;

    /* renamed from: e */
    public static final int f21862e = 4;

    /* renamed from: f */
    private static final float f21863f = 0.01f;

    /* renamed from: g */
    private final RunnableC6696b f21864g;

    /* renamed from: h */
    private AbstractC6695a f21865h;

    /* renamed from: i */
    private float f21866i;

    /* renamed from: j */
    private int f21867j;

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6695a {
        /* renamed from: a */
        void m48303a(float f, float f2, boolean z);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$c */
    /* loaded from: classes3.dex */
    public @interface AbstractC6697c {
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21867j = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C6709R.styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.f21867j = obtainStyledAttributes.getInt(C6709R.styleable.AspectRatioFrameLayout_resize_mode, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f21864g = new RunnableC6696b();
    }

    public void setAspectRatio(float f) {
        if (this.f21866i != f) {
            this.f21866i = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(AbstractC6695a aVar) {
        this.f21865h = aVar;
    }

    public int getResizeMode() {
        return this.f21867j;
    }

    public void setResizeMode(int i) {
        if (this.f21867j != i) {
            this.f21867j = i;
            requestLayout();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        float f;
        float f2;
        super.onMeasure(i, i2);
        if (this.f21866i > 0.0f) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f3 = measuredWidth;
            float f4 = measuredHeight;
            float f5 = f3 / f4;
            float f6 = (this.f21866i / f5) - 1.0f;
            if (Math.abs(f6) <= f21863f) {
                this.f21864g.m48302a(this.f21866i, f5, false);
                return;
            }
            int i3 = this.f21867j;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        f = this.f21866i;
                    } else if (i3 == 4) {
                        if (f6 > 0.0f) {
                            f = this.f21866i;
                        } else {
                            f2 = this.f21866i;
                        }
                    }
                    measuredWidth = (int) (f4 * f);
                } else {
                    f2 = this.f21866i;
                }
                measuredHeight = (int) (f3 / f2);
            } else if (f6 > 0.0f) {
                f2 = this.f21866i;
                measuredHeight = (int) (f3 / f2);
            } else {
                f = this.f21866i;
                measuredWidth = (int) (f4 * f);
            }
            this.f21864g.m48302a(this.f21866i, f5, true);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$b */
    /* loaded from: classes4.dex */
    private final class RunnableC6696b implements Runnable {

        /* renamed from: b */
        private float f21869b;

        /* renamed from: c */
        private float f21870c;

        /* renamed from: d */
        private boolean f21871d;

        /* renamed from: e */
        private boolean f21872e;

        private RunnableC6696b() {
        }

        /* renamed from: a */
        public void m48302a(float f, float f2, boolean z) {
            this.f21869b = f;
            this.f21870c = f2;
            this.f21871d = z;
            if (!this.f21872e) {
                this.f21872e = true;
                AspectRatioFrameLayout.this.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21872e = false;
            if (AspectRatioFrameLayout.this.f21865h != null) {
                AspectRatioFrameLayout.this.f21865h.m48303a(this.f21869b, this.f21870c, this.f21871d);
            }
        }
    }
}
