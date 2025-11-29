package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.C0220R;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {

    /* renamed from: l */
    public ConstraintLayout f1579l;

    /* renamed from: y */
    public boolean f1592y;

    /* renamed from: z */
    public boolean f1593z;

    /* renamed from: i */
    public float f1576i = Float.NaN;

    /* renamed from: j */
    public float f1577j = Float.NaN;

    /* renamed from: k */
    public float f1578k = Float.NaN;

    /* renamed from: m */
    public float f1580m = 1.0f;

    /* renamed from: n */
    public float f1581n = 1.0f;

    /* renamed from: o */
    public float f1582o = Float.NaN;

    /* renamed from: p */
    public float f1583p = Float.NaN;

    /* renamed from: q */
    public float f1584q = Float.NaN;

    /* renamed from: r */
    public float f1585r = Float.NaN;

    /* renamed from: s */
    public float f1586s = Float.NaN;

    /* renamed from: t */
    public float f1587t = Float.NaN;

    /* renamed from: u */
    public boolean f1588u = true;

    /* renamed from: v */
    public View[] f1589v = null;

    /* renamed from: w */
    public float f1590w = 0.0f;

    /* renamed from: x */
    public float f1591x = 0.0f;

    public Layer(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40441a(AttributeSet attributeSet) {
        super.mo40441a(attributeSet);
        this.f2653e = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0220R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.ConstraintLayout_Layout_android_visibility) {
                    this.f1592y = true;
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_android_elevation) {
                    this.f1593z = true;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: c */
    public void mo40452c(ConstraintLayout constraintLayout) {
        m41409d();
        this.f1582o = Float.NaN;
        this.f1583p = Float.NaN;
        ConstraintWidget b = ((ConstraintLayout.LayoutParams) getLayoutParams()).m40512b();
        b.m40755q(0);
        b.m40771i(0);
        m41410c();
        layout(((int) this.f1586s) - getPaddingLeft(), ((int) this.f1587t) - getPaddingTop(), ((int) this.f1584q) + getPaddingRight(), ((int) this.f1585r) + getPaddingBottom());
        if (!Float.isNaN(this.f1578k)) {
            m41408e();
        }
    }

    /* renamed from: d */
    public final void m41409d() {
        int i;
        if (!(this.f1579l == null || (i = this.f2650b) == 0)) {
            View[] viewArr = this.f1589v;
            if (viewArr == null || viewArr.length != i) {
                this.f1589v = new View[this.f2650b];
            }
            for (int i2 = 0; i2 < this.f2650b; i2++) {
                this.f1589v[i2] = this.f1579l.m40517b(this.f2649a[i2]);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: e */
    public void mo40531e(ConstraintLayout constraintLayout) {
        this.f1579l = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f1578k = rotation;
        } else if (!Float.isNaN(this.f1578k)) {
            this.f1578k = rotation;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1579l = (ConstraintLayout) getParent();
        if (this.f1592y || this.f1593z) {
            int visibility = getVisibility();
            float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
            for (int i = 0; i < this.f2650b; i++) {
                View b = this.f1579l.m40517b(this.f2649a[i]);
                if (b != null) {
                    if (this.f1592y) {
                        b.setVisibility(visibility);
                    }
                    if (this.f1593z && elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                        b.setTranslationZ(b.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        m40544a();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.f1576i = f;
        m41408e();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.f1577j = f;
        m41408e();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.f1578k = f;
        m41408e();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.f1580m = f;
        m41408e();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.f1581n = f;
        m41408e();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.f1590w = f;
        m41408e();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.f1591x = f;
        m41408e();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        m40544a();
    }

    /* renamed from: e */
    public final void m41408e() {
        if (this.f1579l != null) {
            if (this.f1589v == null) {
                m41409d();
            }
            m41410c();
            double radians = Math.toRadians(this.f1578k);
            float sin = (float) Math.sin(radians);
            float cos = (float) Math.cos(radians);
            float f = this.f1580m;
            float f2 = f * cos;
            float f3 = this.f1581n;
            float f4 = (-f3) * sin;
            float f5 = f * sin;
            float f6 = f3 * cos;
            for (int i = 0; i < this.f2650b; i++) {
                View view = this.f1589v[i];
                float left = ((view.getLeft() + view.getRight()) / 2) - this.f1582o;
                float top = ((view.getTop() + view.getBottom()) / 2) - this.f1583p;
                view.setTranslationX((((f2 * left) + (f4 * top)) - left) + this.f1590w);
                view.setTranslationY((((left * f5) + (f6 * top)) - top) + this.f1591x);
                view.setScaleY(this.f1581n);
                view.setScaleX(this.f1580m);
                view.setRotation(this.f1578k);
            }
        }
    }

    /* renamed from: c */
    public void m41410c() {
        if (this.f1579l != null) {
            if (!(this.f1588u || Float.isNaN(this.f1582o) || Float.isNaN(this.f1583p))) {
                return;
            }
            if (Float.isNaN(this.f1576i) || Float.isNaN(this.f1577j)) {
                View[] b = m40534b(this.f1579l);
                int left = b[0].getLeft();
                int top = b[0].getTop();
                int right = b[0].getRight();
                int bottom = b[0].getBottom();
                for (int i = 0; i < this.f2650b; i++) {
                    View view = b[i];
                    left = Math.min(left, view.getLeft());
                    top = Math.min(top, view.getTop());
                    right = Math.max(right, view.getRight());
                    bottom = Math.max(bottom, view.getBottom());
                }
                this.f1584q = right;
                this.f1585r = bottom;
                this.f1586s = left;
                this.f1587t = top;
                if (Float.isNaN(this.f1576i)) {
                    this.f1582o = (left + right) / 2;
                } else {
                    this.f1582o = this.f1576i;
                }
                if (Float.isNaN(this.f1577j)) {
                    this.f1583p = (top + bottom) / 2;
                } else {
                    this.f1583p = this.f1577j;
                }
            } else {
                this.f1583p = this.f1577j;
                this.f1582o = this.f1576i;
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
