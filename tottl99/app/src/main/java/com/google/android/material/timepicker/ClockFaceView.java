package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Arrays;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2532c;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2569c;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ClockFaceView extends C5033c implements ClockHandView.AbstractC5019d {

    /* renamed from: A */
    private final ClockHandView f19506A;

    /* renamed from: B */
    private final Rect f19507B;

    /* renamed from: C */
    private final RectF f19508C;

    /* renamed from: D */
    private final SparseArray<TextView> f19509D;

    /* renamed from: G */
    private final C1065a f19510G;

    /* renamed from: H */
    private final int[] f19511H;

    /* renamed from: I */
    private final float[] f19512I;

    /* renamed from: J */
    private final int f19513J;

    /* renamed from: K */
    private String[] f19514K;

    /* renamed from: L */
    private float f19515L;

    /* renamed from: M */
    private final ColorStateList f19516M;

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$a */
    /* loaded from: classes.dex */
    class ViewTreeObserver$OnPreDrawListenerC5014a implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC5014a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.mo18310C(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f19506A.mo18318g()) - ClockFaceView.this.f19513J);
            return true;
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$b */
    /* loaded from: classes.dex */
    class C5015b extends C1065a {
        C5015b() {
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            int intValue = ((Integer) view.getTag(C2535f.f11011B)).intValue();
            if (intValue > 0) {
                c1098c.mo5994E0((View) ClockFaceView.this.f19509D.get(intValue - 1));
            }
            c1098c.mo6024f0(C1098c.C1101c.m6181a(0, 1, intValue, 1, false, view.isSelected()));
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10866E);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19507B = new Rect();
        this.f19508C = new RectF();
        this.f19509D = new SparseArray<>();
        this.f19512I = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11280K1, i, C2540k.f11144J);
        Resources resources = getResources();
        ColorStateList m12773a = C2569c.m12773a(context, obtainStyledAttributes, C2541l.f11300M1);
        this.f19516M = m12773a;
        LayoutInflater.from(context).inflate(C2537h.f11093p, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(C2535f.f11058n);
        this.f19506A = clockHandView;
        this.f19513J = resources.getDimensionPixelSize(C2533d.f10996u);
        int colorForState = m12773a.getColorForState(new int[]{16842913}, m12773a.getDefaultColor());
        this.f19511H = new int[]{colorForState, colorForState, m12773a.getDefaultColor()};
        clockHandView.mo18315b(this);
        int defaultColor = C0855a.m4859c(context, C2532c.f10926l).getDefaultColor();
        ColorStateList m12773a2 = C2569c.m12773a(context, obtainStyledAttributes, C2541l.f11290L1);
        setBackgroundColor(m12773a2 != null ? m12773a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver$OnPreDrawListenerC5014a());
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f19510G = new C5015b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        mo18311L(strArr, 0);
    }

    /* renamed from: J */
    private void m22472J() {
        RectF mo18316d = this.f19506A.mo18316d();
        for (int i = 0; i < this.f19509D.size(); i++) {
            TextView textView = this.f19509D.get(i);
            if (textView != null) {
                textView.getDrawingRect(this.f19507B);
                this.f19507B.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, this.f19507B);
                this.f19508C.set(this.f19507B);
                textView.getPaint().setShader(m22473K(mo18316d, this.f19508C));
                textView.invalidate();
            }
        }
    }

    /* renamed from: K */
    private RadialGradient m22473K(RectF rectF, RectF rectF2) {
        if (!RectF.intersects(rectF, rectF2)) {
            return null;
        }
        return new RadialGradient(rectF.centerX() - this.f19508C.left, rectF.centerY() - this.f19508C.top, rectF.width() * 0.5f, this.f19511H, this.f19512I, Shader.TileMode.CLAMP);
    }

    /* renamed from: M */
    private void m22474M(int i) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.f19509D.size();
        for (int i2 = 0; i2 < Math.max(this.f19514K.length, size); i2++) {
            TextView textView = this.f19509D.get(i2);
            if (i2 >= this.f19514K.length) {
                removeView(textView);
                this.f19509D.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(C2537h.f11092o, (ViewGroup) this, false);
                    this.f19509D.put(i2, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f19514K[i2]);
                textView.setTag(C2535f.f11011B, Integer.valueOf(i2));
                C1132w.m6319n0(textView, this.f19510G);
                textView.setTextColor(this.f19516M);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.f19514K[i2]));
                }
            }
        }
    }

    @Override // com.google.android.material.timepicker.C5033c
    /* renamed from: C */
    public void mo18310C(int i) {
        if (i != mo18355B()) {
            super.mo18310C(i);
            this.f19506A.mo18320k(mo18355B());
        }
    }

    /* renamed from: L */
    public void mo18311L(String[] strArr, int i) {
        this.f19514K = strArr;
        m22474M(i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.AbstractC5019d
    /* renamed from: a */
    public void mo18312a(float f, boolean z) {
        if (Math.abs(this.f19515L - f) > 0.001f) {
            this.f19515L = f;
            m22472J();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1098c.m6090H0(accessibilityNodeInfo).mo6021e0(C1098c.C1100b.m6180b(1, this.f19514K.length, false, 1));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m22472J();
    }
}
