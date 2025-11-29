package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p006b.p028g.p038l.AbstractC1126q;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;

/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: a */
    Drawable f18799a;

    /* renamed from: b */
    Rect f18800b;

    /* renamed from: c */
    private Rect f18801c;

    /* renamed from: d */
    private boolean f18802d;

    /* renamed from: e */
    private boolean f18803e;

    /* renamed from: com.google.android.material.internal.ScrimInsetsFrameLayout$a */
    /* loaded from: classes.dex */
    class C4824a implements AbstractC1126q {
        C4824a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1126q
        /* renamed from: a */
        public C1084e0 mo332a(View view, C1084e0 c1084e0) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.f18800b == null) {
                scrimInsetsFrameLayout.f18800b = new Rect();
            }
            ScrimInsetsFrameLayout.this.f18800b.set(c1084e0.mo5957f(), c1084e0.mo5959h(), c1084e0.mo5958g(), c1084e0.mo5955e());
            ScrimInsetsFrameLayout.this.mo17467a(c1084e0);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!c1084e0.mo5962j() || ScrimInsetsFrameLayout.this.f18799a == null);
            C1132w.m6299d0(ScrimInsetsFrameLayout.this);
            return c1084e0.mo5953c();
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
        this.f18801c = new Rect();
        this.f18802d = true;
        this.f18803e = true;
        TypedArray m21717h = C4859n.m21717h(context, attributeSet, C2541l.f11364S5, i, C2540k.f11160n, new int[0]);
        this.f18799a = m21717h.getDrawable(C2541l.f11374T5);
        m21717h.recycle();
        setWillNotDraw(true);
        C1132w.m6250B0(this, new C4824a());
    }

    /* renamed from: a */
    protected void mo17467a(C1084e0 c1084e0) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f18800b == null || this.f18799a == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f18802d) {
            this.f18801c.set(0, 0, width, this.f18800b.top);
            this.f18799a.setBounds(this.f18801c);
            this.f18799a.draw(canvas);
        }
        if (this.f18803e) {
            this.f18801c.set(0, height - this.f18800b.bottom, width, height);
            this.f18799a.setBounds(this.f18801c);
            this.f18799a.draw(canvas);
        }
        Rect rect = this.f18801c;
        Rect rect2 = this.f18800b;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.f18799a.setBounds(this.f18801c);
        this.f18799a.draw(canvas);
        Rect rect3 = this.f18801c;
        Rect rect4 = this.f18800b;
        rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
        this.f18799a.setBounds(this.f18801c);
        this.f18799a.draw(canvas);
        canvas.restoreToCount(save);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f18799a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f18799a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.f18803e = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.f18802d = z;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f18799a = drawable;
    }
}
