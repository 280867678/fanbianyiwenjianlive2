package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p173p.C2601a;

/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements AbstractC5043a {

    /* renamed from: a */
    private TextView f19389a;

    /* renamed from: b */
    private Button f19390b;

    /* renamed from: c */
    private int f19391c;

    /* renamed from: d */
    private int f19392d;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11369P6);
        this.f19391c = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11379Q6, -1);
        this.f19392d = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11449X6, -1);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    private static void m9881d(View view, int i, int i2) {
        if (C1158w.m22607U(view)) {
            C1158w.m22641C0(view, C1158w.m22634G(view), i, C1158w.m22636F(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    /* renamed from: e */
    private boolean m9880e(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f19389a.getPaddingTop() == i2 && this.f19389a.getPaddingBottom() == i3) {
            return z;
        }
        m9881d(this.f19389a, i2, i3);
        return true;
    }

    @Override // com.google.android.material.snackbar.AbstractC5043a
    /* renamed from: a */
    public void mo9879a(int i, int i2) {
        this.f19389a.setAlpha(0.0f);
        long j = i2;
        long j2 = i;
        this.f19389a.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f19390b.getVisibility() == 0) {
            this.f19390b.setAlpha(0.0f);
            this.f19390b.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    @Override // com.google.android.material.snackbar.AbstractC5043a
    /* renamed from: b */
    public void mo9878b(int i, int i2) {
        this.f19389a.setAlpha(1.0f);
        long j = i2;
        long j2 = i;
        this.f19389a.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f19390b.getVisibility() == 0) {
            this.f19390b.setAlpha(1.0f);
            this.f19390b.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    /* renamed from: c */
    public void m9882c(float f) {
        if (f != 1.0f) {
            this.f19390b.setTextColor(C2601a.m17679g(C2601a.m17682d(this, C2573b.f10941s), this.f19390b.getCurrentTextColor(), f));
        }
    }

    public Button getActionView() {
        return this.f19390b;
    }

    public TextView getMessageView() {
        return this.f19389a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f19389a = (TextView) findViewById(C2577f.f11069Z);
        this.f19390b = (Button) findViewById(C2577f.f11068Y);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
        if (m9880e(1, r0, r0 - r1) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
        if (m9880e(0, r0, r0) != false) goto L21;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f19391c > 0) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.f19391c;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                super.onMeasure(i, i2);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(C2575d.f11021p);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C2575d.f11019o);
        boolean z = false;
        boolean z2 = this.f19389a.getLayout().getLineCount() > 1;
        if (!z2 || this.f19392d <= 0 || this.f19390b.getMeasuredWidth() <= this.f19392d) {
            if (!z2) {
                dimensionPixelSize = dimensionPixelSize2;
            }
        }
        if (z) {
            super.onMeasure(i, i2);
        }
    }

    public void setMaxInlineActionWidth(int i) {
        this.f19392d = i;
    }
}
