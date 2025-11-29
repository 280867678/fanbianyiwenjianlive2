package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.C0416f;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import p006b.p021e.p024b.p025k.C0974e;

/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {

    /* renamed from: A */
    private boolean f1385A;

    /* renamed from: m */
    ConstraintLayout f1389m;

    /* renamed from: z */
    private boolean f1402z;

    /* renamed from: j */
    private float f1386j = Float.NaN;

    /* renamed from: k */
    private float f1387k = Float.NaN;

    /* renamed from: l */
    private float f1388l = Float.NaN;

    /* renamed from: n */
    private float f1390n = 1.0f;

    /* renamed from: o */
    private float f1391o = 1.0f;

    /* renamed from: p */
    protected float f1392p = Float.NaN;

    /* renamed from: q */
    protected float f1393q = Float.NaN;

    /* renamed from: r */
    protected float f1394r = Float.NaN;

    /* renamed from: s */
    protected float f1395s = Float.NaN;

    /* renamed from: t */
    protected float f1396t = Float.NaN;

    /* renamed from: u */
    protected float f1397u = Float.NaN;

    /* renamed from: v */
    boolean f1398v = true;

    /* renamed from: w */
    View[] f1399w = null;

    /* renamed from: x */
    private float f1400x = 0.0f;

    /* renamed from: y */
    private float f1401y = 0.0f;

    public Layer(Context context) {
        super(context);
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Layer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: x */
    private void m25378x() {
        int i;
        if (this.f1389m == null || (i = this.f1872b) == 0) {
            return;
        }
        View[] viewArr = this.f1399w;
        if (viewArr == null || viewArr.length != i) {
            this.f1399w = new View[i];
        }
        for (int i2 = 0; i2 < this.f1872b; i2++) {
            this.f1399w[i2] = this.f1389m.m24924j(this.f1871a[i2]);
        }
    }

    /* renamed from: y */
    private void m25377y() {
        if (this.f1389m == null) {
            return;
        }
        if (this.f1399w == null) {
            m25378x();
        }
        m25379w();
        double radians = Float.isNaN(this.f1388l) ? 0.0d : Math.toRadians(this.f1388l);
        float sin = (float) Math.sin(radians);
        float cos = (float) Math.cos(radians);
        float f = this.f1390n;
        float f2 = f * cos;
        float f3 = this.f1391o;
        float f4 = (-f3) * sin;
        float f5 = f * sin;
        float f6 = f3 * cos;
        for (int i = 0; i < this.f1872b; i++) {
            View view = this.f1399w[i];
            float left = ((view.getLeft() + view.getRight()) / 2) - this.f1392p;
            float top = ((view.getTop() + view.getBottom()) / 2) - this.f1393q;
            view.setTranslationX((((f2 * left) + (f4 * top)) - left) + this.f1400x);
            view.setTranslationY((((left * f5) + (f6 * top)) - top) + this.f1401y);
            view.setScaleY(this.f1391o);
            view.setScaleX(this.f1390n);
            if (!Float.isNaN(this.f1388l)) {
                view.setRotation(this.f1388l);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo24900n(AttributeSet attributeSet) {
        super.mo24900n(attributeSet);
        this.f1875e = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416f.f2363a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2433h1) {
                    this.f1402z = true;
                } else if (index == C0416f.f2502o1) {
                    this.f1385A = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1389m = (ConstraintLayout) getParent();
        if (this.f1402z || this.f1385A) {
            int visibility = getVisibility();
            float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
            for (int i = 0; i < this.f1872b; i++) {
                View m24924j = this.f1389m.m24924j(this.f1871a[i]);
                if (m24924j != null) {
                    if (this.f1402z) {
                        m24924j.setVisibility(visibility);
                    }
                    if (this.f1385A && elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                        m24924j.setTranslationZ(m24924j.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: q */
    public void mo24904q(ConstraintLayout constraintLayout) {
        m25378x();
        this.f1392p = Float.NaN;
        this.f1393q = Float.NaN;
        C0974e m24911b = ((ConstraintLayout.C0398b) getLayoutParams()).m24911b();
        m24911b.m22286Y0(0);
        m24911b.m22241z0(0);
        m25379w();
        layout(((int) this.f1396t) - getPaddingLeft(), ((int) this.f1397u) - getPaddingTop(), ((int) this.f1394r) + getPaddingRight(), ((int) this.f1395s) + getPaddingBottom());
        m25377y();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: s */
    public void mo24935s(ConstraintLayout constraintLayout) {
        this.f1389m = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f || !Float.isNaN(this.f1388l)) {
            this.f1388l = rotation;
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        m24944h();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.f1386j = f;
        m25377y();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.f1387k = f;
        m25377y();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.f1388l = f;
        m25377y();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.f1390n = f;
        m25377y();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.f1391o = f;
        m25377y();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.f1400x = f;
        m25377y();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.f1401y = f;
        m25377y();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        m24944h();
    }

    /* renamed from: w */
    protected void m25379w() {
        if (this.f1389m == null) {
            return;
        }
        if (!this.f1398v && !Float.isNaN(this.f1392p) && !Float.isNaN(this.f1393q)) {
            return;
        }
        if (!Float.isNaN(this.f1386j) && !Float.isNaN(this.f1387k)) {
            this.f1393q = this.f1387k;
            this.f1392p = this.f1386j;
            return;
        }
        View[] m24939m = m24939m(this.f1389m);
        int left = m24939m[0].getLeft();
        int top = m24939m[0].getTop();
        int right = m24939m[0].getRight();
        int bottom = m24939m[0].getBottom();
        for (int i = 0; i < this.f1872b; i++) {
            View view = m24939m[i];
            left = Math.min(left, view.getLeft());
            top = Math.min(top, view.getTop());
            right = Math.max(right, view.getRight());
            bottom = Math.max(bottom, view.getBottom());
        }
        this.f1394r = right;
        this.f1395s = bottom;
        this.f1396t = left;
        this.f1397u = top;
        this.f1392p = Float.isNaN(this.f1386j) ? (left + right) / 2 : this.f1386j;
        this.f1393q = Float.isNaN(this.f1387k) ? (top + bottom) / 2 : this.f1387k;
    }
}
