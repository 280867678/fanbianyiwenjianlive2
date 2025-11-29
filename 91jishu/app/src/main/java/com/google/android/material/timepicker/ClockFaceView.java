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
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2550c;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2587c;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ClockFaceView extends C5057c implements ClockHandView.AbstractC5043d {

    /* renamed from: A */
    private final ClockHandView f19519A;

    /* renamed from: B */
    private final Rect f19520B;

    /* renamed from: C */
    private final RectF f19521C;

    /* renamed from: D */
    private final SparseArray<TextView> f19522D;

    /* renamed from: G */
    private final C1083a f19523G;

    /* renamed from: H */
    private final int[] f19524H;

    /* renamed from: I */
    private final float[] f19525I;

    /* renamed from: J */
    private final int f19526J;

    /* renamed from: K */
    private String[] f19527K;

    /* renamed from: L */
    private float f19528L;

    /* renamed from: M */
    private final ColorStateList f19529M;

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$a */
    /* loaded from: classes.dex */
    class ViewTreeObserver$OnPreDrawListenerC5038a implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC5038a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.mo8561C(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f19519A.m8604g()) - ClockFaceView.this.f19526J);
            return true;
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$b */
    /* loaded from: classes.dex */
    class C5039b extends C1083a {
        C5039b() {
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            int intValue = ((Integer) view.getTag(C2553f.f11017B)).intValue();
            if (intValue > 0) {
                c1116c.m21745E0((View) ClockFaceView.this.f19522D.get(intValue - 1));
            }
            c1116c.m21709f0(C1116c.C1119c.m21662a(0, 1, intValue, 1, false, view.isSelected()));
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10872E);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19520B = new Rect();
        this.f19521C = new RectF();
        this.f19522D = new SparseArray<>();
        this.f19525I = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11286K1, i, C2558k.f11150J);
        Resources resources = getResources();
        ColorStateList m16646a = C2587c.m16646a(context, obtainStyledAttributes, C2559l.f11306M1);
        this.f19529M = m16646a;
        LayoutInflater.from(context).inflate(C2555h.f11099p, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(C2553f.f11064n);
        this.f19519A = clockHandView;
        this.f19526J = resources.getDimensionPixelSize(C2551d.f11002u);
        int colorForState = m16646a.getColorForState(new int[]{16842913}, m16646a.getDefaultColor());
        this.f19524H = new int[]{colorForState, colorForState, m16646a.getDefaultColor()};
        clockHandView.m8609b(this);
        int defaultColor = C0873a.m22741c(context, C2550c.f10932l).getDefaultColor();
        ColorStateList m16646a2 = C2587c.m16646a(context, obtainStyledAttributes, C2559l.f11296L1);
        setBackgroundColor(m16646a2 != null ? m16646a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver$OnPreDrawListenerC5038a());
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f19523G = new C5039b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m8612L(strArr, 0);
    }

    /* renamed from: J */
    private void m8614J() {
        RectF m8607d = this.f19519A.m8607d();
        for (int i = 0; i < this.f19522D.size(); i++) {
            TextView textView = this.f19522D.get(i);
            if (textView != null) {
                textView.getDrawingRect(this.f19520B);
                this.f19520B.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, this.f19520B);
                this.f19521C.set(this.f19520B);
                textView.getPaint().setShader(m8613K(m8607d, this.f19521C));
                textView.invalidate();
            }
        }
    }

    /* renamed from: K */
    private RadialGradient m8613K(RectF rectF, RectF rectF2) {
        if (!RectF.intersects(rectF, rectF2)) {
            return null;
        }
        return new RadialGradient(rectF.centerX() - this.f19521C.left, rectF.centerY() - this.f19521C.top, rectF.width() * 0.5f, this.f19524H, this.f19525I, Shader.TileMode.CLAMP);
    }

    /* renamed from: M */
    private void m8611M(int i) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.f19522D.size();
        for (int i2 = 0; i2 < Math.max(this.f19527K.length, size); i2++) {
            TextView textView = this.f19522D.get(i2);
            if (i2 >= this.f19527K.length) {
                removeView(textView);
                this.f19522D.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(C2555h.f11098o, (ViewGroup) this, false);
                    this.f19522D.put(i2, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f19527K[i2]);
                textView.setTag(C2553f.f11017B, Integer.valueOf(i2));
                C1150w.m21529n0(textView, this.f19523G);
                textView.setTextColor(this.f19529M);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.f19527K[i2]));
                }
            }
        }
    }

    @Override // com.google.android.material.timepicker.C5057c
    /* renamed from: C */
    public void mo8561C(int i) {
        if (i != m8562B()) {
            super.mo8561C(i);
            this.f19519A.m8600k(m8562B());
        }
    }

    /* renamed from: L */
    public void m8612L(String[] strArr, int i) {
        this.f19527K = strArr;
        m8611M(i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.AbstractC5043d
    /* renamed from: a */
    public void mo8546a(float f, boolean z) {
        if (Math.abs(this.f19528L - f) > 0.001f) {
            this.f19528L = f;
            m8614J();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1116c.m21739H0(accessibilityNodeInfo).m21711e0(C1116c.C1118b.m21663b(1, this.f19527K.length, false, 1));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m8614J();
    }
}
