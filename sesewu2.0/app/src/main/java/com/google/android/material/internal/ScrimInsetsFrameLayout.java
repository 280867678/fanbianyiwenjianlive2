package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p241h0.Insets;
import tencent.p342k8.ThemeEnforcement;
import tencent.p458o0.OnApplyWindowInsetsListener;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p651u7.C5582a;

/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: a */
    public Drawable f2278a;

    /* renamed from: b */
    public Rect f2279b;

    /* renamed from: c */
    public Rect f2280c;

    /* renamed from: d */
    public boolean f2281d;

    /* renamed from: e */
    public boolean f2282e;

    /* renamed from: com.google.android.material.internal.ScrimInsetsFrameLayout$a */
    /* loaded from: classes.dex */
    public class C0403a implements OnApplyWindowInsetsListener {
        public C0403a() {
        }

        @Override // tencent.p458o0.OnApplyWindowInsetsListener
        /* renamed from: a */
        public WindowInsetsCompat mo6541a(View view, WindowInsetsCompat b0Var) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.f2279b == null) {
                scrimInsetsFrameLayout.f2279b = new Rect();
            }
            ScrimInsetsFrameLayout.this.f2279b.set(b0Var.m6590c(), b0Var.m6588e(), b0Var.m6589d(), b0Var.m6591b());
            ScrimInsetsFrameLayout.this.mo11743a(b0Var);
            ScrimInsetsFrameLayout scrimInsetsFrameLayout2 = ScrimInsetsFrameLayout.this;
            boolean z = true;
            if ((!b0Var.f15234a.mo6571h().equals(Insets.f10029e)) && ScrimInsetsFrameLayout.this.f2278a != null) {
                z = false;
            }
            scrimInsetsFrameLayout2.setWillNotDraw(z);
            ScrimInsetsFrameLayout scrimInsetsFrameLayout3 = ScrimInsetsFrameLayout.this;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            scrimInsetsFrameLayout3.postInvalidateOnAnimation();
            return b0Var.m6592a();
        }
    }

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void mo11743a(WindowInsetsCompat b0Var) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f2279b != null && this.f2278a != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            if (this.f2281d) {
                this.f2280c.set(0, 0, width, this.f2279b.top);
                this.f2278a.setBounds(this.f2280c);
                this.f2278a.draw(canvas);
            }
            if (this.f2282e) {
                this.f2280c.set(0, height - this.f2279b.bottom, width, height);
                this.f2278a.setBounds(this.f2280c);
                this.f2278a.draw(canvas);
            }
            Rect rect = this.f2280c;
            Rect rect2 = this.f2279b;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f2278a.setBounds(this.f2280c);
            this.f2278a.draw(canvas);
            Rect rect3 = this.f2280c;
            Rect rect4 = this.f2279b;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.f2278a.setBounds(this.f2280c);
            this.f2278a.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f2278a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f2278a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.f2282e = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.f2281d = z;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f2278a = drawable;
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2280c = new Rect();
        this.f2281d = true;
        this.f2282e = true;
        int[] iArr = C5582a.f21225O;
        ThemeEnforcement.m7404a(context, attributeSet, i, 2131755720);
        ThemeEnforcement.m7403b(context, attributeSet, iArr, i, 2131755720, new int[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 2131755720);
        this.f2278a = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        setWillNotDraw(true);
        ViewCompat.m6521r(this, new C0403a());
    }
}
