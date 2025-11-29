package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p006b.p028g.p038l.AbstractC1144q;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;

/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: a */
    Drawable f18812a;

    /* renamed from: b */
    Rect f18813b;

    /* renamed from: c */
    private Rect f18814c;

    /* renamed from: d */
    private boolean f18815d;

    /* renamed from: e */
    private boolean f18816e;

    /* renamed from: com.google.android.material.internal.ScrimInsetsFrameLayout$a */
    /* loaded from: classes.dex */
    class C4848a implements AbstractC1144q {
        C4848a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1144q
        /* renamed from: a */
        public C1102e0 mo8993a(View view, C1102e0 c1102e0) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.f18813b == null) {
                scrimInsetsFrameLayout.f18813b = new Rect();
            }
            ScrimInsetsFrameLayout.this.f18813b.set(c1102e0.m21791f(), c1102e0.m21789h(), c1102e0.m21790g(), c1102e0.m21792e());
            ScrimInsetsFrameLayout.this.mo9282a(c1102e0);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!c1102e0.m21787j() || ScrimInsetsFrameLayout.this.f18812a == null);
            C1150w.m21549d0(ScrimInsetsFrameLayout.this);
            return c1102e0.m21794c();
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
        this.f18814c = new Rect();
        this.f18815d = true;
        this.f18816e = true;
        TypedArray m9304h = C4883n.m9304h(context, attributeSet, C2559l.f11370S5, i, C2558k.f11166n, new int[0]);
        this.f18812a = m9304h.getDrawable(C2559l.f11380T5);
        m9304h.recycle();
        setWillNotDraw(true);
        C1150w.m21598B0(this, new C4848a());
    }

    /* renamed from: a */
    protected void mo9282a(C1102e0 c1102e0) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f18813b == null || this.f18812a == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f18815d) {
            this.f18814c.set(0, 0, width, this.f18813b.top);
            this.f18812a.setBounds(this.f18814c);
            this.f18812a.draw(canvas);
        }
        if (this.f18816e) {
            this.f18814c.set(0, height - this.f18813b.bottom, width, height);
            this.f18812a.setBounds(this.f18814c);
            this.f18812a.draw(canvas);
        }
        Rect rect = this.f18814c;
        Rect rect2 = this.f18813b;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.f18812a.setBounds(this.f18814c);
        this.f18812a.draw(canvas);
        Rect rect3 = this.f18814c;
        Rect rect4 = this.f18813b;
        rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
        this.f18812a.setBounds(this.f18814c);
        this.f18812a.draw(canvas);
        canvas.restoreToCount(save);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f18812a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f18812a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.f18816e = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.f18815d = z;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f18812a = drawable;
    }
}
