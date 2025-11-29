package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public class Constraints extends ViewGroup {

    /* renamed from: a */
    public static final String f407a = "Constraints";

    /* renamed from: b */
    C0267b f408b;

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m72180b(attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m72180b(attributeSet);
        super.setVisibility(8);
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* loaded from: classes3.dex */
    public static class LayoutParams extends ConstraintLayout.LayoutParams {

        /* renamed from: aF */
        public float f409aF;

        /* renamed from: aG */
        public boolean f410aG;

        /* renamed from: aH */
        public float f411aH;

        /* renamed from: aI */
        public float f412aI;

        /* renamed from: aJ */
        public float f413aJ;

        /* renamed from: aK */
        public float f414aK;

        /* renamed from: aL */
        public float f415aL;

        /* renamed from: aM */
        public float f416aM;

        /* renamed from: aN */
        public float f417aN;

        /* renamed from: aO */
        public float f418aO;

        /* renamed from: aP */
        public float f419aP;

        /* renamed from: aQ */
        public float f420aQ;

        /* renamed from: aR */
        public float f421aR;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f409aF = 1.0f;
            this.f410aG = false;
            this.f411aH = 0.0f;
            this.f412aI = 0.0f;
            this.f413aJ = 0.0f;
            this.f414aK = 0.0f;
            this.f415aL = 1.0f;
            this.f416aM = 1.0f;
            this.f417aN = 0.0f;
            this.f418aO = 0.0f;
            this.f419aP = 0.0f;
            this.f420aQ = 0.0f;
            this.f421aR = 0.0f;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ConstraintLayout.LayoutParams) layoutParams);
            this.f409aF = 1.0f;
            this.f410aG = false;
            this.f411aH = 0.0f;
            this.f412aI = 0.0f;
            this.f413aJ = 0.0f;
            this.f414aK = 0.0f;
            this.f415aL = 1.0f;
            this.f416aM = 1.0f;
            this.f417aN = 0.0f;
            this.f418aO = 0.0f;
            this.f419aP = 0.0f;
            this.f420aQ = 0.0f;
            this.f421aR = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f409aF = 1.0f;
            this.f410aG = false;
            this.f411aH = 0.0f;
            this.f412aI = 0.0f;
            this.f413aJ = 0.0f;
            this.f414aK = 0.0f;
            this.f415aL = 1.0f;
            this.f416aM = 1.0f;
            this.f417aN = 0.0f;
            this.f418aO = 0.0f;
            this.f419aP = 0.0f;
            this.f420aQ = 0.0f;
            this.f421aR = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0264R.styleable.ConstraintSet);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0264R.styleable.ConstraintSet_android_alpha) {
                    this.f409aF = obtainStyledAttributes.getFloat(index, this.f409aF);
                } else if (index == C0264R.styleable.ConstraintSet_android_elevation) {
                    this.f411aH = obtainStyledAttributes.getFloat(index, this.f411aH);
                    this.f410aG = true;
                } else if (index == C0264R.styleable.ConstraintSet_android_rotationX) {
                    this.f413aJ = obtainStyledAttributes.getFloat(index, this.f413aJ);
                } else if (index == C0264R.styleable.ConstraintSet_android_rotationY) {
                    this.f414aK = obtainStyledAttributes.getFloat(index, this.f414aK);
                } else if (index == C0264R.styleable.ConstraintSet_android_rotation) {
                    this.f412aI = obtainStyledAttributes.getFloat(index, this.f412aI);
                } else if (index == C0264R.styleable.ConstraintSet_android_scaleX) {
                    this.f415aL = obtainStyledAttributes.getFloat(index, this.f415aL);
                } else if (index == C0264R.styleable.ConstraintSet_android_scaleY) {
                    this.f416aM = obtainStyledAttributes.getFloat(index, this.f416aM);
                } else if (index == C0264R.styleable.ConstraintSet_android_transformPivotX) {
                    this.f417aN = obtainStyledAttributes.getFloat(index, this.f417aN);
                } else if (index == C0264R.styleable.ConstraintSet_android_transformPivotY) {
                    this.f418aO = obtainStyledAttributes.getFloat(index, this.f418aO);
                } else if (index == C0264R.styleable.ConstraintSet_android_translationX) {
                    this.f419aP = obtainStyledAttributes.getFloat(index, this.f419aP);
                } else if (index == C0264R.styleable.ConstraintSet_android_translationY) {
                    this.f420aQ = obtainStyledAttributes.getFloat(index, this.f420aQ);
                } else if (index == C0264R.styleable.ConstraintSet_android_translationZ) {
                    this.f419aP = obtainStyledAttributes.getFloat(index, this.f421aR);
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
    private void m72180b(AttributeSet attributeSet) {
        Log.v(f407a, " ################# init");
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public C0267b getConstraintSet() {
        if (this.f408b == null) {
            this.f408b = new C0267b();
        }
        this.f408b.m72155a(this);
        return this.f408b;
    }
}
