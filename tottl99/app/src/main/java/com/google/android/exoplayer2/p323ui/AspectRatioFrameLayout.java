package com.google.android.exoplayer2.p323ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout */
/* loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: a */
    private final RunnableC4365c f16604a;

    /* renamed from: b */
    private AbstractC4364b f16605b;

    /* renamed from: c */
    private float f16606c;

    /* renamed from: d */
    private int f16607d;

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC4364b {
        /* renamed from: a */
        void mo15348a(float f, float f2, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$c */
    /* loaded from: classes.dex */
    private final class RunnableC4365c implements Runnable {

        /* renamed from: a */
        private float f16608a;

        /* renamed from: b */
        private float f16609b;

        /* renamed from: c */
        private boolean f16610c;

        /* renamed from: d */
        private boolean f16611d;

        private RunnableC4365c() {
        }

        /* renamed from: a */
        public void mo15349a(float f, float f2, boolean z) {
            this.f16608a = f;
            this.f16609b = f2;
            this.f16610c = z;
            if (!this.f16611d) {
                this.f16611d = true;
                AspectRatioFrameLayout.this.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16611d = false;
            if (AspectRatioFrameLayout.this.f16605b == null) {
                return;
            }
            AspectRatioFrameLayout.this.f16605b.mo15348a(this.f16608a, this.f16609b, this.f16610c);
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16607d = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4422p0.f17075a, 0, 0);
            try {
                this.f16607d = obtainStyledAttributes.getInt(C4422p0.f17077b, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f16604a = new RunnableC4365c();
    }

    public int getResizeMode() {
        return this.f16607d;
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
        if (this.f16606c <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f = measuredWidth;
        float f2 = measuredHeight;
        float f3 = f / f2;
        float f4 = (this.f16606c / f3) - 1.0f;
        if (Math.abs(f4) <= 0.01f) {
            this.f16604a.mo15349a(this.f16606c, f3, false);
            return;
        }
        int i3 = this.f16607d;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 4) {
                    }
                }
                measuredWidth = (int) (f2 * this.f16606c);
            }
            measuredHeight = (int) (f / this.f16606c);
        }
        this.f16604a.mo15349a(this.f16606c, f3, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f) {
        if (this.f16606c != f) {
            this.f16606c = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(AbstractC4364b abstractC4364b) {
        this.f16605b = abstractC4364b;
    }

    public void setResizeMode(int i) {
        if (this.f16607d != i) {
            this.f16607d = i;
            requestLayout();
        }
    }
}
