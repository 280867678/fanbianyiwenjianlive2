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
    public static final String p0 = "Constraints";
    c o0;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void a(AttributeSet attributeSet) {
        Log.v(p0, " ################# init");
    }

    public c getConstraintSet() {
        if (this.o0 == null) {
            this.o0 = new c();
        }
        this.o0.a(this);
        return this.o0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(attributeSet);
        super.setVisibility(8);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ConstraintLayout.LayoutParams {
        public float H0;
        public boolean I0;
        public float J0;
        public float K0;
        public float L0;
        public float M0;
        public float N0;
        public float O0;
        public float P0;
        public float Q0;
        public float R0;
        public float S0;
        public float T0;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.H0 = 1.0f;
            this.I0 = false;
            this.J0 = 0.0f;
            this.K0 = 0.0f;
            this.L0 = 0.0f;
            this.M0 = 0.0f;
            this.N0 = 1.0f;
            this.O0 = 1.0f;
            this.P0 = 0.0f;
            this.Q0 = 0.0f;
            this.R0 = 0.0f;
            this.S0 = 0.0f;
            this.T0 = 0.0f;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ConstraintLayout.LayoutParams) layoutParams);
            this.H0 = 1.0f;
            this.I0 = false;
            this.J0 = 0.0f;
            this.K0 = 0.0f;
            this.L0 = 0.0f;
            this.M0 = 0.0f;
            this.N0 = 1.0f;
            this.O0 = 1.0f;
            this.P0 = 0.0f;
            this.Q0 = 0.0f;
            this.R0 = 0.0f;
            this.S0 = 0.0f;
            this.T0 = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.H0 = 1.0f;
            this.I0 = false;
            this.J0 = 0.0f;
            this.K0 = 0.0f;
            this.L0 = 0.0f;
            this.M0 = 0.0f;
            this.N0 = 1.0f;
            this.O0 = 1.0f;
            this.P0 = 0.0f;
            this.Q0 = 0.0f;
            this.R0 = 0.0f;
            this.S0 = 0.0f;
            this.T0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ConstraintSet);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintSet_android_alpha) {
                    this.H0 = obtainStyledAttributes.getFloat(index, this.H0);
                } else if (index == R.styleable.ConstraintSet_android_elevation) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        this.J0 = obtainStyledAttributes.getFloat(index, this.J0);
                        this.I0 = true;
                    }
                } else if (index == R.styleable.ConstraintSet_android_rotationX) {
                    this.L0 = obtainStyledAttributes.getFloat(index, this.L0);
                } else if (index == R.styleable.ConstraintSet_android_rotationY) {
                    this.M0 = obtainStyledAttributes.getFloat(index, this.M0);
                } else if (index == R.styleable.ConstraintSet_android_rotation) {
                    this.K0 = obtainStyledAttributes.getFloat(index, this.K0);
                } else if (index == R.styleable.ConstraintSet_android_scaleX) {
                    this.N0 = obtainStyledAttributes.getFloat(index, this.N0);
                } else if (index == R.styleable.ConstraintSet_android_scaleY) {
                    this.O0 = obtainStyledAttributes.getFloat(index, this.O0);
                } else if (index == R.styleable.ConstraintSet_android_transformPivotX) {
                    this.P0 = obtainStyledAttributes.getFloat(index, this.P0);
                } else if (index == R.styleable.ConstraintSet_android_transformPivotY) {
                    this.Q0 = obtainStyledAttributes.getFloat(index, this.Q0);
                } else if (index == R.styleable.ConstraintSet_android_translationX) {
                    this.R0 = obtainStyledAttributes.getFloat(index, this.R0);
                } else if (index == R.styleable.ConstraintSet_android_translationY) {
                    this.S0 = obtainStyledAttributes.getFloat(index, this.S0);
                } else if (index == R.styleable.ConstraintSet_android_translationZ && Build.VERSION.SDK_INT >= 21) {
                    this.T0 = obtainStyledAttributes.getFloat(index, this.T0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }
}
