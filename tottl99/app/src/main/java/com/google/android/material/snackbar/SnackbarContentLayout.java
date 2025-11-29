package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p171p.C2559a;

/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements AbstractC4946a {

    /* renamed from: a */
    private TextView f19203a;

    /* renamed from: b */
    private Button f19204b;

    /* renamed from: c */
    private int f19205c;

    /* renamed from: d */
    private int f19206d;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11335P6);
        this.f19205c = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11345Q6, -1);
        this.f19206d = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11415X6, -1);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    private static void m22108d(View view, int i, int i2) {
        if (C1132w.m6286U(view)) {
            C1132w.m6252C0(view, C1132w.m6259G(view), i, C1132w.m6257F(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    /* renamed from: e */
    private boolean m22109e(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f19203a.getPaddingTop() == i2 && this.f19203a.getPaddingBottom() == i3) {
            return z;
        }
        m22108d(this.f19203a, i2, i3);
        return true;
    }

    @Override // com.google.android.material.snackbar.AbstractC4946a
    /* renamed from: a */
    public void mo17929a(int i, int i2) {
        this.f19203a.setAlpha(0.0f);
        long j = i2;
        long j2 = i;
        this.f19203a.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f19204b.getVisibility() == 0) {
            this.f19204b.setAlpha(0.0f);
            this.f19204b.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    @Override // com.google.android.material.snackbar.AbstractC4946a
    /* renamed from: b */
    public void mo17930b(int i, int i2) {
        this.f19203a.setAlpha(1.0f);
        long j = i2;
        long j2 = i;
        this.f19203a.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f19204b.getVisibility() == 0) {
            this.f19204b.setAlpha(1.0f);
            this.f19204b.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    /* renamed from: c */
    public void mo17931c(float f) {
        if (f != 1.0f) {
            this.f19204b.setTextColor(C2559a.m12744g(C2559a.m12741d(this, C2531b.f10907s), this.f19204b.getCurrentTextColor(), f));
        }
    }

    public Button getActionView() {
        return this.f19204b;
    }

    public TextView getMessageView() {
        return this.f19203a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f19203a = (TextView) findViewById(C2535f.f11035Z);
        this.f19204b = (Button) findViewById(C2535f.f11034Y);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
        if (m22109e(1, r0, r0 - r1) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
        if (m22109e(0, r0, r0) != false) goto L21;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f19205c > 0) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.f19205c;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                super.onMeasure(i, i2);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(C2533d.f10987p);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C2533d.f10985o);
        boolean z = false;
        boolean z2 = this.f19203a.getLayout().getLineCount() > 1;
        if (!z2 || this.f19206d <= 0 || this.f19204b.getMeasuredWidth() <= this.f19206d) {
            if (!z2) {
                dimensionPixelSize = dimensionPixelSize2;
            }
        }
        if (z) {
            super.onMeasure(i, i2);
        }
    }

    public void setMaxInlineActionWidth(int i) {
        this.f19206d = i;
    }
}
