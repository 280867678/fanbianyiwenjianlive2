package com.google.android.exoplayer2.p338ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.lody.virtual.remote.InstalledAppInfo;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout */
/* loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: a */
    public final AspectRatioUpdateDispatcher f18673a;
    @Nullable

    /* renamed from: b */
    public AspectRatioListener f18674b;

    /* renamed from: c */
    public float f18675c;

    /* renamed from: d */
    public int f18676d;

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$AspectRatioListener */
    /* loaded from: classes.dex */
    public interface AspectRatioListener {
        /* renamed from: a */
        void m26423a(float f, float f2, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$AspectRatioUpdateDispatcher */
    /* loaded from: classes.dex */
    private final class AspectRatioUpdateDispatcher implements Runnable {

        /* renamed from: a */
        public float f18677a;

        /* renamed from: b */
        public float f18678b;

        /* renamed from: c */
        public boolean f18679c;

        /* renamed from: d */
        public boolean f18680d;

        public AspectRatioUpdateDispatcher() {
        }

        /* renamed from: a */
        public void m26422a(float f, float f2, boolean z) {
            this.f18677a = f;
            this.f18678b = f2;
            this.f18679c = z;
            if (!this.f18680d) {
                this.f18680d = true;
                AspectRatioFrameLayout.this.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18680d = false;
            if (AspectRatioFrameLayout.this.f18674b != null) {
                AspectRatioFrameLayout.this.f18674b.m26423a(this.f18677a, this.f18678b, this.f18679c);
            }
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$ResizeMode */
    /* loaded from: classes.dex */
    public @interface ResizeMode {
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public int getResizeMode() {
        return this.f18676d;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        float f;
        float f2;
        super.onMeasure(i, i2);
        if (this.f18675c > 0.0f) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f3 = measuredWidth;
            float f4 = measuredHeight;
            float f5 = f3 / f4;
            float f6 = (this.f18675c / f5) - 1.0f;
            if (Math.abs(f6) <= 0.01f) {
                this.f18673a.m26422a(this.f18675c, f5, false);
                return;
            }
            int i3 = this.f18676d;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        f = this.f18675c;
                    } else if (i3 == 4) {
                        if (f6 > 0.0f) {
                            f = this.f18675c;
                        } else {
                            f2 = this.f18675c;
                        }
                    }
                    measuredWidth = (int) (f4 * f);
                } else {
                    f2 = this.f18675c;
                }
                measuredHeight = (int) (f3 / f2);
            } else if (f6 > 0.0f) {
                f2 = this.f18675c;
                measuredHeight = (int) (f3 / f2);
            } else {
                f = this.f18675c;
                measuredWidth = (int) (f4 * f);
            }
            this.f18673a.m26422a(this.f18675c, f5, true);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec(measuredHeight, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
        }
    }

    public void setAspectRatio(float f) {
        if (this.f18675c != f) {
            this.f18675c = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(@Nullable AspectRatioListener aspectRatioListener) {
        this.f18674b = aspectRatioListener;
    }

    public void setResizeMode(int i) {
        if (this.f18676d != i) {
            this.f18676d = i;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18676d = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C3120R.styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.f18676d = obtainStyledAttributes.getInt(C3120R.styleable.AspectRatioFrameLayout_resize_mode, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f18673a = new AspectRatioUpdateDispatcher();
    }
}
