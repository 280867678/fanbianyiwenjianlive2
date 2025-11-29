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
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2574c;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p179v.C2611c;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ClockFaceView extends C5130c implements ClockHandView.AbstractC5116d {

    /* renamed from: A */
    private final ClockHandView f19692A;

    /* renamed from: B */
    private final Rect f19693B;

    /* renamed from: C */
    private final RectF f19694C;

    /* renamed from: D */
    private final SparseArray<TextView> f19695D;

    /* renamed from: G */
    private final C1091a f19696G;

    /* renamed from: H */
    private final int[] f19697H;

    /* renamed from: I */
    private final float[] f19698I;

    /* renamed from: J */
    private final int f19699J;

    /* renamed from: K */
    private String[] f19700K;

    /* renamed from: L */
    private float f19701L;

    /* renamed from: M */
    private final ColorStateList f19702M;

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$a */
    /* loaded from: classes.dex */
    class ViewTreeObserver$OnPreDrawListenerC5111a implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC5111a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.mo9471C(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f19692A.m9514g()) - ClockFaceView.this.f19699J);
            return true;
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$b */
    /* loaded from: classes.dex */
    class C5112b extends C1091a {
        C5112b() {
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            int intValue = ((Integer) view.getTag(C2577f.f11045B)).intValue();
            if (intValue > 0) {
                c1124c.m22790E0((View) ClockFaceView.this.f19695D.get(intValue - 1));
            }
            c1124c.m22754f0(C1124c.C1127c.m22707a(0, 1, intValue, 1, false, view.isSelected()));
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10900E);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19693B = new Rect();
        this.f19694C = new RectF();
        this.f19695D = new SparseArray<>();
        this.f19698I = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11314K1, i, C2582k.f11178J);
        Resources resources = getResources();
        ColorStateList m17653a = C2611c.m17653a(context, obtainStyledAttributes, C2583l.f11334M1);
        this.f19702M = m17653a;
        LayoutInflater.from(context).inflate(C2579h.f11127p, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(C2577f.f11092n);
        this.f19692A = clockHandView;
        this.f19699J = resources.getDimensionPixelSize(C2575d.f11030u);
        int colorForState = m17653a.getColorForState(new int[]{16842913}, m17653a.getDefaultColor());
        this.f19697H = new int[]{colorForState, colorForState, m17653a.getDefaultColor()};
        clockHandView.m9519b(this);
        int defaultColor = C0881a.m23786c(context, C2574c.f10960l).getDefaultColor();
        ColorStateList m17653a2 = C2611c.m17653a(context, obtainStyledAttributes, C2583l.f11324L1);
        setBackgroundColor(m17653a2 != null ? m17653a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver$OnPreDrawListenerC5111a());
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f19696G = new C5112b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m9522L(strArr, 0);
    }

    /* renamed from: J */
    private void m9524J() {
        RectF m9517d = this.f19692A.m9517d();
        for (int i = 0; i < this.f19695D.size(); i++) {
            TextView textView = this.f19695D.get(i);
            if (textView != null) {
                textView.getDrawingRect(this.f19693B);
                this.f19693B.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, this.f19693B);
                this.f19694C.set(this.f19693B);
                textView.getPaint().setShader(m9523K(m9517d, this.f19694C));
                textView.invalidate();
            }
        }
    }

    /* renamed from: K */
    private RadialGradient m9523K(RectF rectF, RectF rectF2) {
        if (!RectF.intersects(rectF, rectF2)) {
            return null;
        }
        return new RadialGradient(rectF.centerX() - this.f19694C.left, rectF.centerY() - this.f19694C.top, rectF.width() * 0.5f, this.f19697H, this.f19698I, Shader.TileMode.CLAMP);
    }

    /* renamed from: M */
    private void m9521M(int i) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.f19695D.size();
        for (int i2 = 0; i2 < Math.max(this.f19700K.length, size); i2++) {
            TextView textView = this.f19695D.get(i2);
            if (i2 >= this.f19700K.length) {
                removeView(textView);
                this.f19695D.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(C2579h.f11126o, (ViewGroup) this, false);
                    this.f19695D.put(i2, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f19700K[i2]);
                textView.setTag(C2577f.f11045B, Integer.valueOf(i2));
                C1158w.m22574n0(textView, this.f19696G);
                textView.setTextColor(this.f19702M);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.f19700K[i2]));
                }
            }
        }
    }

    @Override // com.google.android.material.timepicker.C5130c
    /* renamed from: C */
    public void mo9471C(int i) {
        if (i != m9472B()) {
            super.mo9471C(i);
            this.f19692A.m9510k(m9472B());
        }
    }

    /* renamed from: L */
    public void m9522L(String[] strArr, int i) {
        this.f19700K = strArr;
        m9521M(i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.AbstractC5116d
    /* renamed from: a */
    public void mo9456a(float f, boolean z) {
        if (Math.abs(this.f19701L - f) > 0.001f) {
            this.f19701L = f;
            m9524J();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1124c.m22784H0(accessibilityNodeInfo).m22756e0(C1124c.C1126b.m22708b(1, this.f19700K.length, false, 1));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m9524J();
    }
}
