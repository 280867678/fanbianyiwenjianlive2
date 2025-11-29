package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p006b.p028g.p038l.AbstractC1152q;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;

/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: a */
    Drawable f18985a;

    /* renamed from: b */
    Rect f18986b;

    /* renamed from: c */
    private Rect f18987c;

    /* renamed from: d */
    private boolean f18988d;

    /* renamed from: e */
    private boolean f18989e;

    /* renamed from: com.google.android.material.internal.ScrimInsetsFrameLayout$a */
    /* loaded from: classes.dex */
    class C4921a implements AbstractC1152q {
        C4921a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1152q
        /* renamed from: a */
        public C1110e0 mo9903a(View view, C1110e0 c1110e0) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.f18986b == null) {
                scrimInsetsFrameLayout.f18986b = new Rect();
            }
            ScrimInsetsFrameLayout.this.f18986b.set(c1110e0.m22836f(), c1110e0.m22834h(), c1110e0.m22835g(), c1110e0.m22837e());
            ScrimInsetsFrameLayout.this.mo10192a(c1110e0);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!c1110e0.m22832j() || ScrimInsetsFrameLayout.this.f18985a == null);
            C1158w.m22594d0(ScrimInsetsFrameLayout.this);
            return c1110e0.m22839c();
        }
    }

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f18987c = new Rect();
        this.f18988d = true;
        this.f18989e = true;
        TypedArray m10214h = C4956n.m10214h(context, attributeSet, C2583l.f11398S5, i, C2582k.f11194n, new int[0]);
        this.f18985a = m10214h.getDrawable(C2583l.f11408T5);
        m10214h.recycle();
        setWillNotDraw(true);
        C1158w.m22643B0(this, new C4921a());
    }

    /* renamed from: a */
    protected void mo10192a(C1110e0 c1110e0) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f18986b == null || this.f18985a == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f18988d) {
            this.f18987c.set(0, 0, width, this.f18986b.top);
            this.f18985a.setBounds(this.f18987c);
            this.f18985a.draw(canvas);
        }
        if (this.f18989e) {
            this.f18987c.set(0, height - this.f18986b.bottom, width, height);
            this.f18985a.setBounds(this.f18987c);
            this.f18985a.draw(canvas);
        }
        Rect rect = this.f18987c;
        Rect rect2 = this.f18986b;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.f18985a.setBounds(this.f18987c);
        this.f18985a.draw(canvas);
        Rect rect3 = this.f18987c;
        Rect rect4 = this.f18986b;
        rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
        this.f18985a.setBounds(this.f18987c);
        this.f18985a.draw(canvas);
        canvas.restoreToCount(save);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f18985a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f18985a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.f18989e = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.f18988d = z;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f18985a = drawable;
    }
}
