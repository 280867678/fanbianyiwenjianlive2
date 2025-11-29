package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C0408c;
import androidx.constraintlayout.widget.ConstraintLayout;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2636k;

/* renamed from: com.google.android.material.timepicker.c */
/* loaded from: classes.dex */
class C5130c extends ConstraintLayout {

    /* renamed from: x */
    private final Runnable f19761x;

    /* renamed from: y */
    private int f19762y;

    /* renamed from: z */
    private C2630h f19763z;

    /* renamed from: com.google.android.material.timepicker.c$a */
    /* loaded from: classes.dex */
    class RunnableC5131a implements Runnable {
        RunnableC5131a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5130c.this.m9469E();
        }
    }

    public C5130c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C5130c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C2579h.f11128q, this);
        C1158w.m22566r0(this, m9473A());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11328L5, i, 0);
        this.f19762y = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11338M5, 0);
        this.f19761x = new RunnableC5131a();
        obtainStyledAttributes.recycle();
    }

    /* renamed from: A */
    private Drawable m9473A() {
        C2630h c2630h = new C2630h();
        this.f19763z = c2630h;
        c2630h.m17594Y(new C2636k(0.5f));
        this.f19763z.m17592a0(ColorStateList.valueOf(-1));
        return this.f19763z;
    }

    /* renamed from: D */
    private static boolean m9470D(View view) {
        return "skip".equals(view.getTag());
    }

    /* renamed from: F */
    private void m9468F() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f19761x);
            handler.post(this.f19761x);
        }
    }

    /* renamed from: B */
    public int m9472B() {
        return this.f19762y;
    }

    /* renamed from: C */
    public void mo9471C(int i) {
        this.f19762y = i;
        m9469E();
    }

    /* renamed from: E */
    protected void m9469E() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (m9470D(getChildAt(i2))) {
                i++;
            }
        }
        C0408c c0408c = new C0408c();
        c0408c.m25903j(this);
        float f = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            int i4 = C2577f.f11072b;
            if (id != i4 && !m9470D(childAt)) {
                c0408c.m25901l(childAt.getId(), i4, this.f19762y, f);
                f += 360.0f / (childCount - i);
            }
        }
        c0408c.m25909d(this);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(C1158w.m22581k());
        }
        m9468F();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        m9469E();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m9468F();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f19763z.m17592a0(ColorStateList.valueOf(i));
    }
}
