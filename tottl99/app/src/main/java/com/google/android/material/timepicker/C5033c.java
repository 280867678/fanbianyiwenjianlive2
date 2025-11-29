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
import androidx.constraintlayout.widget.C0397c;
import androidx.constraintlayout.widget.ConstraintLayout;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2594k;

/* renamed from: com.google.android.material.timepicker.c */
/* loaded from: classes.dex */
class C5033c extends ConstraintLayout {

    /* renamed from: x */
    private final Runnable f19575x;

    /* renamed from: y */
    private int f19576y;

    /* renamed from: z */
    private C2588h f19577z;

    /* renamed from: com.google.android.material.timepicker.c$a */
    /* loaded from: classes.dex */
    class RunnableC5034a implements Runnable {
        RunnableC5034a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5033c.this.mo18356E();
        }
    }

    public C5033c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C5033c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C2537h.f11094q, this);
        C1132w.m6327r0(this, m22532A());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11294L5, i, 0);
        this.f19576y = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11304M5, 0);
        this.f19575x = new RunnableC5034a();
        obtainStyledAttributes.recycle();
    }

    /* renamed from: A */
    private Drawable m22532A() {
        C2588h c2588h = new C2588h();
        this.f19577z = c2588h;
        c2588h.mo9301Y(new C2594k(0.5f));
        this.f19577z.mo9303a0(ColorStateList.valueOf(-1));
        return this.f19577z;
    }

    /* renamed from: D */
    private static boolean m22533D(View view) {
        return "skip".equals(view.getTag());
    }

    /* renamed from: F */
    private void m22534F() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f19575x);
            handler.post(this.f19575x);
        }
    }

    /* renamed from: B */
    public int mo18355B() {
        return this.f19576y;
    }

    /* renamed from: C */
    public void mo18310C(int i) {
        this.f19576y = i;
        mo18356E();
    }

    /* renamed from: E */
    protected void mo18356E() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (m22533D(getChildAt(i2))) {
                i++;
            }
        }
        C0397c c0397c = new C0397c();
        c0397c.mo2462j(this);
        float f = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            int i4 = C2535f.f11038b;
            if (id != i4 && !m22533D(childAt)) {
                c0397c.mo2464l(childAt.getId(), i4, this.f19576y, f);
                f += 360.0f / (childCount - i);
            }
        }
        c0397c.mo2456d(this);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(C1132w.m6312k());
        }
        m22534F();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        mo18356E();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m22534F();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f19577z.mo9303a0(ColorStateList.valueOf(i));
    }
}
