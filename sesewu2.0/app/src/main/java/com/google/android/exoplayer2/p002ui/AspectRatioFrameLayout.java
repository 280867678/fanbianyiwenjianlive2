package com.google.android.exoplayer2.p002ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import tencent.p681v6.C5819i0;

/* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout */
/* loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: a */
    public final RunnableC0306c f1577a;

    /* renamed from: b */
    public AbstractC0305b f1578b;

    /* renamed from: c */
    public float f1579c;

    /* renamed from: d */
    public int f1580d;

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC0305b {
        /* renamed from: a */
        void m12008a(float f, float f2, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$c */
    /* loaded from: classes.dex */
    public final class RunnableC0306c implements Runnable {

        /* renamed from: a */
        public float f1581a;

        /* renamed from: b */
        public float f1582b;

        /* renamed from: c */
        public boolean f1583c;

        /* renamed from: d */
        public boolean f1584d;

        public RunnableC0306c(C0304a aVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1584d = false;
            AbstractC0305b bVar = AspectRatioFrameLayout.this.f1578b;
            if (bVar != null) {
                bVar.m12008a(this.f1581a, this.f1582b, this.f1583c);
            }
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public int getResizeMode() {
        return this.f1580d;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        float f;
        float f2;
        super.onMeasure(i, i2);
        if (this.f1579c > 0.0f) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f3 = measuredWidth;
            float f4 = measuredHeight;
            float f5 = f3 / f4;
            float f6 = (this.f1579c / f5) - 1.0f;
            if (Math.abs(f6) <= 0.01f) {
                RunnableC0306c cVar = this.f1577a;
                cVar.f1581a = this.f1579c;
                cVar.f1582b = f5;
                cVar.f1583c = false;
                if (!cVar.f1584d) {
                    cVar.f1584d = true;
                    AspectRatioFrameLayout.this.post(cVar);
                    return;
                }
                return;
            }
            int i3 = this.f1580d;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        f = this.f1579c;
                    } else if (i3 == 4) {
                        if (f6 > 0.0f) {
                            f = this.f1579c;
                        } else {
                            f2 = this.f1579c;
                        }
                    }
                    measuredWidth = (int) (f4 * f);
                } else {
                    f2 = this.f1579c;
                }
                measuredHeight = (int) (f3 / f2);
            } else if (f6 > 0.0f) {
                f2 = this.f1579c;
                measuredHeight = (int) (f3 / f2);
            } else {
                f = this.f1579c;
                measuredWidth = (int) (f4 * f);
            }
            RunnableC0306c cVar2 = this.f1577a;
            cVar2.f1581a = this.f1579c;
            cVar2.f1582b = f5;
            cVar2.f1583c = true;
            if (!cVar2.f1584d) {
                cVar2.f1584d = true;
                AspectRatioFrameLayout.this.post(cVar2);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    public void setAspectRatio(float f) {
        if (this.f1579c != f) {
            this.f1579c = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(AbstractC0305b bVar) {
        this.f1578b = bVar;
    }

    public void setResizeMode(int i) {
        if (this.f1580d != i) {
            this.f1580d = i;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1580d = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C5819i0.f22367a, 0, 0);
            try {
                this.f1580d = obtainStyledAttributes.getInt(0, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f1577a = new RunnableC0306c(null);
    }
}
