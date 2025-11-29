package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;

/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {
    private static final String P0 = "Layer";
    ConstraintLayout A0;
    private boolean N0;
    private boolean O0;
    private float x0 = Float.NaN;
    private float y0 = Float.NaN;
    private float z0 = Float.NaN;
    private float B0 = 1.0f;
    private float C0 = 1.0f;
    protected float D0 = Float.NaN;
    protected float E0 = Float.NaN;
    protected float F0 = Float.NaN;
    protected float G0 = Float.NaN;
    protected float H0 = Float.NaN;
    protected float I0 = Float.NaN;
    boolean J0 = true;
    View[] K0 = null;
    private float L0 = 0.0f;
    private float M0 = 0.0f;

    public Layer(Context context) {
        super(context);
    }

    private void e() {
        if (this.A0 != null) {
            if (this.K0 == null) {
                d();
            }
            c();
            double radians = Float.isNaN(this.z0) ? 0.0d : Math.toRadians(this.z0);
            float sin = (float) Math.sin(radians);
            float cos = (float) Math.cos(radians);
            float f = this.B0;
            float f2 = f * cos;
            float f3 = this.C0;
            float f4 = (-f3) * sin;
            float f5 = f * sin;
            float f6 = f3 * cos;
            for (int i = 0; i < this.p0; i++) {
                View view = this.K0[i];
                float left = ((view.getLeft() + view.getRight()) / 2) - this.D0;
                float top2 = ((view.getTop() + view.getBottom()) / 2) - this.E0;
                view.setTranslationX((((f2 * left) + (f4 * top2)) - left) + this.L0);
                view.setTranslationY((((left * f5) + (f6 * top2)) - top2) + this.M0);
                view.setScaleY(this.C0);
                view.setScaleX(this.B0);
                if (!Float.isNaN(this.z0)) {
                    view.setRotation(this.z0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void a(AttributeSet attributeSet) {
        super.a(attributeSet);
        this.s0 = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_android_visibility) {
                    this.N0 = true;
                } else if (index == R.styleable.ConstraintLayout_Layout_android_elevation) {
                    this.O0 = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    protected void c() {
        if (this.A0 != null) {
            if (!(this.J0 || Float.isNaN(this.D0) || Float.isNaN(this.E0))) {
                return;
            }
            if (Float.isNaN(this.x0) || Float.isNaN(this.y0)) {
                View[] b2 = b(this.A0);
                int left = b2[0].getLeft();
                int top2 = b2[0].getTop();
                int right = b2[0].getRight();
                int bottom = b2[0].getBottom();
                for (int i = 0; i < this.p0; i++) {
                    View view = b2[i];
                    left = Math.min(left, view.getLeft());
                    top2 = Math.min(top2, view.getTop());
                    right = Math.max(right, view.getRight());
                    bottom = Math.max(bottom, view.getBottom());
                }
                this.F0 = right;
                this.G0 = bottom;
                this.H0 = left;
                this.I0 = top2;
                if (Float.isNaN(this.x0)) {
                    this.D0 = (left + right) / 2;
                } else {
                    this.D0 = this.x0;
                }
                if (Float.isNaN(this.y0)) {
                    this.E0 = (top2 + bottom) / 2;
                } else {
                    this.E0 = this.y0;
                }
            } else {
                this.E0 = this.y0;
                this.D0 = this.x0;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void d(ConstraintLayout constraintLayout) {
        d();
        this.D0 = Float.NaN;
        this.E0 = Float.NaN;
        ConstraintWidget b2 = ((ConstraintLayout.LayoutParams) getLayoutParams()).b();
        b2.w(0);
        b2.o(0);
        c();
        layout(((int) this.H0) - getPaddingLeft(), ((int) this.I0) - getPaddingTop(), ((int) this.F0) + getPaddingRight(), ((int) this.G0) + getPaddingBottom());
        e();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void f(ConstraintLayout constraintLayout) {
        this.A0 = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.z0 = rotation;
        } else if (!Float.isNaN(this.z0)) {
            this.z0 = rotation;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0 = (ConstraintLayout) getParent();
        if (this.N0 || this.O0) {
            int visibility = getVisibility();
            float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
            for (int i = 0; i < this.p0; i++) {
                View a2 = this.A0.a(this.o0[i]);
                if (a2 != null) {
                    if (this.N0) {
                        a2.setVisibility(visibility);
                    }
                    if (this.O0 && elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                        a2.setTranslationZ(a2.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        a();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.x0 = f;
        e();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.y0 = f;
        e();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.z0 = f;
        e();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.B0 = f;
        e();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.C0 = f;
        e();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.L0 = f;
        e();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.M0 = f;
        e();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        a();
    }

    private void d() {
        int i;
        if (!(this.A0 == null || (i = this.p0) == 0)) {
            View[] viewArr = this.K0;
            if (viewArr == null || viewArr.length != i) {
                this.K0 = new View[this.p0];
            }
            for (int i2 = 0; i2 < this.p0; i2++) {
                this.K0[i2] = this.A0.a(this.o0[i2]);
            }
        }
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Layer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
