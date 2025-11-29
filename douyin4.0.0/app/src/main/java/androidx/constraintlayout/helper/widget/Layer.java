package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.C0416R;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {

    /* renamed from: j */
    private static final String f1920j = "Layer";

    /* renamed from: a */
    ConstraintLayout f1921a;

    /* renamed from: y */
    private boolean f1937y;

    /* renamed from: z */
    private boolean f1938z;

    /* renamed from: k */
    private float f1930k = Float.NaN;

    /* renamed from: l */
    private float f1931l = Float.NaN;

    /* renamed from: m */
    private float f1932m = Float.NaN;

    /* renamed from: n */
    private float f1933n = 1.0f;

    /* renamed from: o */
    private float f1934o = 1.0f;

    /* renamed from: b */
    protected float f1922b = Float.NaN;

    /* renamed from: c */
    protected float f1923c = Float.NaN;

    /* renamed from: d */
    protected float f1924d = Float.NaN;

    /* renamed from: e */
    protected float f1925e = Float.NaN;

    /* renamed from: f */
    protected float f1926f = Float.NaN;

    /* renamed from: g */
    protected float f1927g = Float.NaN;

    /* renamed from: h */
    boolean f1928h = true;

    /* renamed from: i */
    View[] f1929i = null;

    /* renamed from: w */
    private float f1935w = 0.0f;

    /* renamed from: x */
    private float f1936x = 0.0f;

    public Layer(Context context) {
        super(context);
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Layer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40655a(AttributeSet attributeSet) {
        super.mo40655a(attributeSet);
        this.f3457t = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.ConstraintLayout_Layout_android_visibility) {
                    this.f1937y = true;
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_android_elevation) {
                    this.f1938z = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1921a = (ConstraintLayout) getParent();
        if (this.f1937y || this.f1938z) {
            int visibility = getVisibility();
            float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
            for (int i = 0; i < this.f3454q; i++) {
                View g = this.f1921a.m40674g(this.f3453p[i]);
                if (g != null) {
                    if (this.f1937y) {
                        g.setVisibility(visibility);
                    }
                    if (this.f1938z && elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                        g.setTranslationZ(g.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40707a(ConstraintLayout constraintLayout) {
        this.f1921a = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f1932m = rotation;
        } else if (!Float.isNaN(this.f1932m)) {
            this.f1932m = rotation;
        }
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.f1932m = f;
        m42084e();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.f1933n = f;
        m42084e();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.f1934o = f;
        m42084e();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.f1930k = f;
        m42084e();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.f1931l = f;
        m42084e();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.f1935w = f;
        m42084e();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.f1936x = f;
        m42084e();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        m40698d();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        m40698d();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: b */
    public void mo40659b(ConstraintLayout constraintLayout) {
        m42085b();
        this.f1922b = Float.NaN;
        this.f1923c = Float.NaN;
        ConstraintWidget a = ((ConstraintLayout.LayoutParams) getLayoutParams()).m40671a();
        a.m41041p(0);
        a.m41039q(0);
        m42086a();
        layout(((int) this.f1926f) - getPaddingLeft(), ((int) this.f1927g) - getPaddingTop(), ((int) this.f1924d) + getPaddingRight(), ((int) this.f1925e) + getPaddingBottom());
        m42084e();
    }

    /* renamed from: b */
    private void m42085b() {
        if (!(this.f1921a == null || this.f3454q == 0)) {
            View[] viewArr = this.f1929i;
            if (viewArr == null || viewArr.length != this.f3454q) {
                this.f1929i = new View[this.f3454q];
            }
            for (int i = 0; i < this.f3454q; i++) {
                this.f1929i[i] = this.f1921a.m40674g(this.f3453p[i]);
            }
        }
    }

    /* renamed from: a */
    protected void m42086a() {
        if (this.f1921a != null) {
            if (!(this.f1928h || Float.isNaN(this.f1922b) || Float.isNaN(this.f1923c))) {
                return;
            }
            if (Float.isNaN(this.f1930k) || Float.isNaN(this.f1931l)) {
                View[] e = m40696e(this.f1921a);
                int left = e[0].getLeft();
                int top2 = e[0].getTop();
                int right = e[0].getRight();
                int bottom = e[0].getBottom();
                for (int i = 0; i < this.f3454q; i++) {
                    View view = e[i];
                    left = Math.min(left, view.getLeft());
                    top2 = Math.min(top2, view.getTop());
                    right = Math.max(right, view.getRight());
                    bottom = Math.max(bottom, view.getBottom());
                }
                this.f1924d = right;
                this.f1925e = bottom;
                this.f1926f = left;
                this.f1927g = top2;
                if (Float.isNaN(this.f1930k)) {
                    this.f1922b = (left + right) / 2;
                } else {
                    this.f1922b = this.f1930k;
                }
                if (Float.isNaN(this.f1931l)) {
                    this.f1923c = (top2 + bottom) / 2;
                } else {
                    this.f1923c = this.f1931l;
                }
            } else {
                this.f1923c = this.f1931l;
                this.f1922b = this.f1930k;
            }
        }
    }

    /* renamed from: e */
    private void m42084e() {
        if (this.f1921a != null) {
            if (this.f1929i == null) {
                m42085b();
            }
            m42086a();
            double radians = Float.isNaN(this.f1932m) ? 0.0d : Math.toRadians(this.f1932m);
            float sin = (float) Math.sin(radians);
            float cos = (float) Math.cos(radians);
            float f = this.f1933n;
            float f2 = f * cos;
            float f3 = this.f1934o;
            float f4 = (-f3) * sin;
            float f5 = f * sin;
            float f6 = f3 * cos;
            for (int i = 0; i < this.f3454q; i++) {
                View view = this.f1929i[i];
                float left = ((view.getLeft() + view.getRight()) / 2) - this.f1922b;
                float top2 = ((view.getTop() + view.getBottom()) / 2) - this.f1923c;
                view.setTranslationX((((f2 * left) + (f4 * top2)) - left) + this.f1935w);
                view.setTranslationY((((left * f5) + (f6 * top2)) - top2) + this.f1936x);
                view.setScaleY(this.f1934o);
                view.setScaleX(this.f1933n);
                if (!Float.isNaN(this.f1932m)) {
                    view.setRotation(this.f1932m);
                }
            }
        }
    }
}
