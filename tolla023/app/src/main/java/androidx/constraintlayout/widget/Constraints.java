package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* renamed from: a */
    C0408c f1980a;

    /* renamed from: androidx.constraintlayout.widget.Constraints$a */
    /* loaded from: classes.dex */
    public static class C0401a extends ConstraintLayout.C0398b {

        /* renamed from: A0 */
        public float f1981A0;

        /* renamed from: B0 */
        public float f1982B0;

        /* renamed from: p0 */
        public float f1983p0;

        /* renamed from: q0 */
        public boolean f1984q0;

        /* renamed from: r0 */
        public float f1985r0;

        /* renamed from: s0 */
        public float f1986s0;

        /* renamed from: t0 */
        public float f1987t0;

        /* renamed from: u0 */
        public float f1988u0;

        /* renamed from: v0 */
        public float f1989v0;

        /* renamed from: w0 */
        public float f1990w0;

        /* renamed from: x0 */
        public float f1991x0;

        /* renamed from: y0 */
        public float f1992y0;

        /* renamed from: z0 */
        public float f1993z0;

        public C0401a(int i, int i2) {
            super(i, i2);
            this.f1983p0 = 1.0f;
            this.f1984q0 = false;
            this.f1985r0 = 0.0f;
            this.f1986s0 = 0.0f;
            this.f1987t0 = 0.0f;
            this.f1988u0 = 0.0f;
            this.f1989v0 = 1.0f;
            this.f1990w0 = 1.0f;
            this.f1991x0 = 0.0f;
            this.f1992y0 = 0.0f;
            this.f1993z0 = 0.0f;
            this.f1981A0 = 0.0f;
            this.f1982B0 = 0.0f;
        }

        public C0401a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1983p0 = 1.0f;
            this.f1984q0 = false;
            this.f1985r0 = 0.0f;
            this.f1986s0 = 0.0f;
            this.f1987t0 = 0.0f;
            this.f1988u0 = 0.0f;
            this.f1989v0 = 1.0f;
            this.f1990w0 = 1.0f;
            this.f1991x0 = 0.0f;
            this.f1992y0 = 0.0f;
            this.f1993z0 = 0.0f;
            this.f1981A0 = 0.0f;
            this.f1982B0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416f.f2274Q2);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2283R2) {
                    this.f1983p0 = obtainStyledAttributes.getFloat(index, this.f1983p0);
                } else if (index == C0416f.f2385c3) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        this.f1985r0 = obtainStyledAttributes.getFloat(index, this.f1985r0);
                        this.f1984q0 = true;
                    }
                } else if (index == C0416f.f2355Z2) {
                    this.f1987t0 = obtainStyledAttributes.getFloat(index, this.f1987t0);
                } else if (index == C0416f.f2365a3) {
                    this.f1988u0 = obtainStyledAttributes.getFloat(index, this.f1988u0);
                } else if (index == C0416f.f2346Y2) {
                    this.f1986s0 = obtainStyledAttributes.getFloat(index, this.f1986s0);
                } else if (index == C0416f.f2328W2) {
                    this.f1989v0 = obtainStyledAttributes.getFloat(index, this.f1989v0);
                } else if (index == C0416f.f2337X2) {
                    this.f1990w0 = obtainStyledAttributes.getFloat(index, this.f1990w0);
                } else if (index == C0416f.f2292S2) {
                    this.f1991x0 = obtainStyledAttributes.getFloat(index, this.f1991x0);
                } else if (index == C0416f.f2301T2) {
                    this.f1992y0 = obtainStyledAttributes.getFloat(index, this.f1992y0);
                } else if (index == C0416f.f2310U2) {
                    this.f1993z0 = obtainStyledAttributes.getFloat(index, this.f1993z0);
                } else if (index == C0416f.f2319V2) {
                    this.f1981A0 = obtainStyledAttributes.getFloat(index, this.f1981A0);
                } else if (index == C0416f.f2375b3 && Build.VERSION.SDK_INT >= 21) {
                    this.f1982B0 = obtainStyledAttributes.getFloat(index, this.f1982B0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25940c(attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m25940c(attributeSet);
        super.setVisibility(8);
    }

    /* renamed from: c */
    private void m25940c(AttributeSet attributeSet) {
        Log.v("Constraints", " ################# init");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: a */
    public C0401a generateDefaultLayoutParams() {
        return new C0401a(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: b */
    public C0401a generateLayoutParams(AttributeSet attributeSet) {
        return new C0401a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.C0398b(layoutParams);
    }

    public C0408c getConstraintSet() {
        if (this.f1980a == null) {
            this.f1980a = new C0408c();
        }
        this.f1980a.m25902k(this);
        return this.f1980a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
