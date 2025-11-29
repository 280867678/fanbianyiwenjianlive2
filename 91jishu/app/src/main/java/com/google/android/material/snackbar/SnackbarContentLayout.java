package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p171p.C2577a;

/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements AbstractC4970a {

    /* renamed from: a */
    private TextView f19216a;

    /* renamed from: b */
    private Button f19217b;

    /* renamed from: c */
    private int f19218c;

    /* renamed from: d */
    private int f19219d;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11341P6);
        this.f19218c = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11351Q6, -1);
        this.f19219d = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11421X6, -1);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    private static void m8971d(View view, int i, int i2) {
        if (C1150w.m21562U(view)) {
            C1150w.m21596C0(view, C1150w.m21589G(view), i, C1150w.m21591F(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    /* renamed from: e */
    private boolean m8970e(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f19216a.getPaddingTop() == i2 && this.f19216a.getPaddingBottom() == i3) {
            return z;
        }
        m8971d(this.f19216a, i2, i3);
        return true;
    }

    @Override // com.google.android.material.snackbar.AbstractC4970a
    /* renamed from: a */
    public void mo8969a(int i, int i2) {
        this.f19216a.setAlpha(0.0f);
        long j = i2;
        long j2 = i;
        this.f19216a.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f19217b.getVisibility() == 0) {
            this.f19217b.setAlpha(0.0f);
            this.f19217b.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    @Override // com.google.android.material.snackbar.AbstractC4970a
    /* renamed from: b */
    public void mo8968b(int i, int i2) {
        this.f19216a.setAlpha(1.0f);
        long j = i2;
        long j2 = i;
        this.f19216a.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f19217b.getVisibility() == 0) {
            this.f19217b.setAlpha(1.0f);
            this.f19217b.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    /* renamed from: c */
    public void m8972c(float f) {
        if (f != 1.0f) {
            this.f19217b.setTextColor(C2577a.m16672g(C2577a.m16675d(this, C2549b.f10913s), this.f19217b.getCurrentTextColor(), f));
        }
    }

    public Button getActionView() {
        return this.f19217b;
    }

    public TextView getMessageView() {
        return this.f19216a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f19216a = (TextView) findViewById(C2553f.f11041Z);
        this.f19217b = (Button) findViewById(C2553f.f11040Y);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
        if (m8970e(1, r0, r0 - r1) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
        if (m8970e(0, r0, r0) != false) goto L21;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f19218c > 0) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.f19218c;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                super.onMeasure(i, i2);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(C2551d.f10993p);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C2551d.f10991o);
        boolean z = false;
        boolean z2 = this.f19216a.getLayout().getLineCount() > 1;
        if (!z2 || this.f19219d <= 0 || this.f19217b.getMeasuredWidth() <= this.f19219d) {
            if (!z2) {
                dimensionPixelSize = dimensionPixelSize2;
            }
        }
        if (z) {
            super.onMeasure(i, i2);
        }
    }

    public void setMaxInlineActionWidth(int i) {
        this.f19219d = i;
    }
}
