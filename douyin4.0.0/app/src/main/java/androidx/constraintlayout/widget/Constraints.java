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
    public static final String f3639a = "Constraints";

    /* renamed from: b */
    ConstraintSet f3640b;

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m40660b(attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40660b(attributeSet);
        super.setVisibility(8);
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ConstraintLayout.LayoutParams {

        /* renamed from: aH */
        public float f3641aH;

        /* renamed from: aI */
        public boolean f3642aI;

        /* renamed from: aJ */
        public float f3643aJ;

        /* renamed from: aK */
        public float f3644aK;

        /* renamed from: aL */
        public float f3645aL;

        /* renamed from: aM */
        public float f3646aM;

        /* renamed from: aN */
        public float f3647aN;

        /* renamed from: aO */
        public float f3648aO;

        /* renamed from: aP */
        public float f3649aP;

        /* renamed from: aQ */
        public float f3650aQ;

        /* renamed from: aR */
        public float f3651aR;

        /* renamed from: aS */
        public float f3652aS;

        /* renamed from: aT */
        public float f3653aT;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f3641aH = 1.0f;
            this.f3642aI = false;
            this.f3643aJ = 0.0f;
            this.f3644aK = 0.0f;
            this.f3645aL = 0.0f;
            this.f3646aM = 0.0f;
            this.f3647aN = 1.0f;
            this.f3648aO = 1.0f;
            this.f3649aP = 0.0f;
            this.f3650aQ = 0.0f;
            this.f3651aR = 0.0f;
            this.f3652aS = 0.0f;
            this.f3653aT = 0.0f;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ConstraintLayout.LayoutParams) layoutParams);
            this.f3641aH = 1.0f;
            this.f3642aI = false;
            this.f3643aJ = 0.0f;
            this.f3644aK = 0.0f;
            this.f3645aL = 0.0f;
            this.f3646aM = 0.0f;
            this.f3647aN = 1.0f;
            this.f3648aO = 1.0f;
            this.f3649aP = 0.0f;
            this.f3650aQ = 0.0f;
            this.f3651aR = 0.0f;
            this.f3652aS = 0.0f;
            this.f3653aT = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3641aH = 1.0f;
            this.f3642aI = false;
            this.f3643aJ = 0.0f;
            this.f3644aK = 0.0f;
            this.f3645aL = 0.0f;
            this.f3646aM = 0.0f;
            this.f3647aN = 1.0f;
            this.f3648aO = 1.0f;
            this.f3649aP = 0.0f;
            this.f3650aQ = 0.0f;
            this.f3651aR = 0.0f;
            this.f3652aS = 0.0f;
            this.f3653aT = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416R.styleable.ConstraintSet);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.ConstraintSet_android_alpha) {
                    this.f3641aH = obtainStyledAttributes.getFloat(index, this.f3641aH);
                } else if (index == C0416R.styleable.ConstraintSet_android_elevation) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        this.f3643aJ = obtainStyledAttributes.getFloat(index, this.f3643aJ);
                        this.f3642aI = true;
                    }
                } else if (index == C0416R.styleable.ConstraintSet_android_rotationX) {
                    this.f3645aL = obtainStyledAttributes.getFloat(index, this.f3645aL);
                } else if (index == C0416R.styleable.ConstraintSet_android_rotationY) {
                    this.f3646aM = obtainStyledAttributes.getFloat(index, this.f3646aM);
                } else if (index == C0416R.styleable.ConstraintSet_android_rotation) {
                    this.f3644aK = obtainStyledAttributes.getFloat(index, this.f3644aK);
                } else if (index == C0416R.styleable.ConstraintSet_android_scaleX) {
                    this.f3647aN = obtainStyledAttributes.getFloat(index, this.f3647aN);
                } else if (index == C0416R.styleable.ConstraintSet_android_scaleY) {
                    this.f3648aO = obtainStyledAttributes.getFloat(index, this.f3648aO);
                } else if (index == C0416R.styleable.ConstraintSet_android_transformPivotX) {
                    this.f3649aP = obtainStyledAttributes.getFloat(index, this.f3649aP);
                } else if (index == C0416R.styleable.ConstraintSet_android_transformPivotY) {
                    this.f3650aQ = obtainStyledAttributes.getFloat(index, this.f3650aQ);
                } else if (index == C0416R.styleable.ConstraintSet_android_translationX) {
                    this.f3651aR = obtainStyledAttributes.getFloat(index, this.f3651aR);
                } else if (index == C0416R.styleable.ConstraintSet_android_translationY) {
                    this.f3652aS = obtainStyledAttributes.getFloat(index, this.f3652aS);
                } else if (index == C0416R.styleable.ConstraintSet_android_translationZ && Build.VERSION.SDK_INT >= 21) {
                    this.f3653aT = obtainStyledAttributes.getFloat(index, this.f3653aT);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    /* renamed from: b */
    private void m40660b(AttributeSet attributeSet) {
        Log.v(f3639a, " ################# init");
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public ConstraintSet getConstraintSet() {
        if (this.f3640b == null) {
            this.f3640b = new ConstraintSet();
        }
        this.f3640b.m40566a(this);
        return this.f3640b;
    }
}
