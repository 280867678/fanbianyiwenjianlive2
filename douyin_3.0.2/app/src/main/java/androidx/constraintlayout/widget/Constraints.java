package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* renamed from: a */
    public static final String f2478a = "Constraints";

    /* renamed from: b */
    ConstraintSet f2479b;

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m36698b(attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m36698b(attributeSet);
        super.setVisibility(8);
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ConstraintLayout.LayoutParams {

        /* renamed from: aF */
        public float f2480aF;

        /* renamed from: aG */
        public boolean f2481aG;

        /* renamed from: aH */
        public float f2482aH;

        /* renamed from: aI */
        public float f2483aI;

        /* renamed from: aJ */
        public float f2484aJ;

        /* renamed from: aK */
        public float f2485aK;

        /* renamed from: aL */
        public float f2486aL;

        /* renamed from: aM */
        public float f2487aM;

        /* renamed from: aN */
        public float f2488aN;

        /* renamed from: aO */
        public float f2489aO;

        /* renamed from: aP */
        public float f2490aP;

        /* renamed from: aQ */
        public float f2491aQ;

        /* renamed from: aR */
        public float f2492aR;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f2480aF = 1.0f;
            this.f2481aG = false;
            this.f2482aH = 0.0f;
            this.f2483aI = 0.0f;
            this.f2484aJ = 0.0f;
            this.f2485aK = 0.0f;
            this.f2486aL = 1.0f;
            this.f2487aM = 1.0f;
            this.f2488aN = 0.0f;
            this.f2489aO = 0.0f;
            this.f2490aP = 0.0f;
            this.f2491aQ = 0.0f;
            this.f2492aR = 0.0f;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ConstraintLayout.LayoutParams) layoutParams);
            this.f2480aF = 1.0f;
            this.f2481aG = false;
            this.f2482aH = 0.0f;
            this.f2483aI = 0.0f;
            this.f2484aJ = 0.0f;
            this.f2485aK = 0.0f;
            this.f2486aL = 1.0f;
            this.f2487aM = 1.0f;
            this.f2488aN = 0.0f;
            this.f2489aO = 0.0f;
            this.f2490aP = 0.0f;
            this.f2491aQ = 0.0f;
            this.f2492aR = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2480aF = 1.0f;
            this.f2481aG = false;
            this.f2482aH = 0.0f;
            this.f2483aI = 0.0f;
            this.f2484aJ = 0.0f;
            this.f2485aK = 0.0f;
            this.f2486aL = 1.0f;
            this.f2487aM = 1.0f;
            this.f2488aN = 0.0f;
            this.f2489aO = 0.0f;
            this.f2490aP = 0.0f;
            this.f2491aQ = 0.0f;
            this.f2492aR = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0312R.styleable.ConstraintSet);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0312R.styleable.ConstraintSet_android_alpha) {
                    this.f2480aF = obtainStyledAttributes.getFloat(index, this.f2480aF);
                } else if (index == C0312R.styleable.ConstraintSet_android_elevation) {
                    this.f2482aH = obtainStyledAttributes.getFloat(index, this.f2482aH);
                    this.f2481aG = true;
                } else if (index == C0312R.styleable.ConstraintSet_android_rotationX) {
                    this.f2484aJ = obtainStyledAttributes.getFloat(index, this.f2484aJ);
                } else if (index == C0312R.styleable.ConstraintSet_android_rotationY) {
                    this.f2485aK = obtainStyledAttributes.getFloat(index, this.f2485aK);
                } else if (index == C0312R.styleable.ConstraintSet_android_rotation) {
                    this.f2483aI = obtainStyledAttributes.getFloat(index, this.f2483aI);
                } else if (index == C0312R.styleable.ConstraintSet_android_scaleX) {
                    this.f2486aL = obtainStyledAttributes.getFloat(index, this.f2486aL);
                } else if (index == C0312R.styleable.ConstraintSet_android_scaleY) {
                    this.f2487aM = obtainStyledAttributes.getFloat(index, this.f2487aM);
                } else if (index == C0312R.styleable.ConstraintSet_android_transformPivotX) {
                    this.f2488aN = obtainStyledAttributes.getFloat(index, this.f2488aN);
                } else if (index == C0312R.styleable.ConstraintSet_android_transformPivotY) {
                    this.f2489aO = obtainStyledAttributes.getFloat(index, this.f2489aO);
                } else if (index == C0312R.styleable.ConstraintSet_android_translationX) {
                    this.f2490aP = obtainStyledAttributes.getFloat(index, this.f2490aP);
                } else if (index == C0312R.styleable.ConstraintSet_android_translationY) {
                    this.f2491aQ = obtainStyledAttributes.getFloat(index, this.f2491aQ);
                } else if (index == C0312R.styleable.ConstraintSet_android_translationZ) {
                    this.f2490aP = obtainStyledAttributes.getFloat(index, this.f2492aR);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    /* renamed from: b */
    private void m36698b(AttributeSet attributeSet) {
        Log.v(f2478a, " ################# init");
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public ConstraintSet getConstraintSet() {
        if (this.f2479b == null) {
            this.f2479b = new ConstraintSet();
        }
        this.f2479b.m36672a(this);
        return this.f2479b;
    }
}
