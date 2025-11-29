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
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2612k;

/* renamed from: com.google.android.material.timepicker.c */
/* loaded from: classes.dex */
class C5057c extends ConstraintLayout {

    /* renamed from: x */
    private final Runnable f19588x;

    /* renamed from: y */
    private int f19589y;

    /* renamed from: z */
    private C2606h f19590z;

    /* renamed from: com.google.android.material.timepicker.c$a */
    /* loaded from: classes.dex */
    class RunnableC5058a implements Runnable {
        RunnableC5058a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5057c.this.m8559E();
        }
    }

    public C5057c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C5057c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C2555h.f11100q, this);
        C1150w.m21521r0(this, m8563A());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11300L5, i, 0);
        this.f19589y = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11310M5, 0);
        this.f19588x = new RunnableC5058a();
        obtainStyledAttributes.recycle();
    }

    /* renamed from: A */
    private Drawable m8563A() {
        C2606h c2606h = new C2606h();
        this.f19590z = c2606h;
        c2606h.m16587Y(new C2612k(0.5f));
        this.f19590z.m16585a0(ColorStateList.valueOf(-1));
        return this.f19590z;
    }

    /* renamed from: D */
    private static boolean m8560D(View view) {
        return "skip".equals(view.getTag());
    }

    /* renamed from: F */
    private void m8558F() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f19588x);
            handler.post(this.f19588x);
        }
    }

    /* renamed from: B */
    public int m8562B() {
        return this.f19589y;
    }

    /* renamed from: C */
    public void mo8561C(int i) {
        this.f19589y = i;
        m8559E();
    }

    /* renamed from: E */
    protected void m8559E() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (m8560D(getChildAt(i2))) {
                i++;
            }
        }
        C0408c c0408c = new C0408c();
        c0408c.m24868j(this);
        float f = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            int i4 = C2553f.f11044b;
            if (id != i4 && !m8560D(childAt)) {
                c0408c.m24866l(childAt.getId(), i4, this.f19589y, f);
                f += 360.0f / (childCount - i);
            }
        }
        c0408c.m24874d(this);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(C1150w.m21536k());
        }
        m8558F();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        m8559E();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m8558F();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f19590z.m16585a0(ColorStateList.valueOf(i));
    }
}
