package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import tencent.p020a0.C0820f;
import tencent.p767y.ConstraintWidget;

/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {

    /* renamed from: k */
    public ConstraintLayout f516k;

    /* renamed from: x */
    public boolean f529x;

    /* renamed from: y */
    public boolean f530y;

    /* renamed from: h */
    public float f513h = Float.NaN;

    /* renamed from: i */
    public float f514i = Float.NaN;

    /* renamed from: j */
    public float f515j = Float.NaN;

    /* renamed from: l */
    public float f517l = 1.0f;

    /* renamed from: m */
    public float f518m = 1.0f;

    /* renamed from: n */
    public float f519n = Float.NaN;

    /* renamed from: o */
    public float f520o = Float.NaN;

    /* renamed from: p */
    public float f521p = Float.NaN;

    /* renamed from: q */
    public float f522q = Float.NaN;

    /* renamed from: r */
    public float f523r = Float.NaN;

    /* renamed from: s */
    public float f524s = Float.NaN;

    /* renamed from: t */
    public boolean f525t = true;

    /* renamed from: u */
    public View[] f526u = null;

    /* renamed from: v */
    public float f527v = 0.0f;

    /* renamed from: w */
    public float f528w = 0.0f;

    public Layer(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: k */
    public void mo12361k(AttributeSet attributeSet) {
        super.mo12361k(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0820f.f5256b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 6) {
                    this.f529x = true;
                } else if (index == 13) {
                    this.f530y = true;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo12364n(ConstraintLayout constraintLayout) {
        m12430t();
        this.f519n = Float.NaN;
        this.f520o = Float.NaN;
        ConstraintWidget dVar = ((ConstraintLayout.C0102a) getLayoutParams()).f752l0;
        dVar.m1166I(0);
        dVar.m1171D(0);
        m12431s();
        layout(((int) this.f523r) - getPaddingLeft(), ((int) this.f524s) - getPaddingTop(), getPaddingRight() + ((int) this.f521p), getPaddingBottom() + ((int) this.f522q));
        if (!Float.isNaN(this.f515j)) {
            m12429u();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f516k = (ConstraintLayout) getParent();
        if (this.f529x || this.f530y) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i = 0; i < this.f680b; i++) {
                View f = this.f516k.m12375f(this.f679a[i]);
                if (f != null) {
                    if (this.f529x) {
                        f.setVisibility(visibility);
                    }
                    if (this.f530y && elevation > 0.0f) {
                        f.setTranslationZ(f.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: p */
    public void mo12381p(ConstraintLayout constraintLayout) {
        this.f516k = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f515j = rotation;
        } else if (!Float.isNaN(this.f515j)) {
            this.f515j = rotation;
        }
    }

    /* renamed from: s */
    public void m12431s() {
        if (this.f516k != null) {
            if (!(this.f525t || Float.isNaN(this.f519n) || Float.isNaN(this.f520o))) {
                return;
            }
            if (Float.isNaN(this.f513h) || Float.isNaN(this.f514i)) {
                View[] j = m12385j(this.f516k);
                int left = j[0].getLeft();
                int top = j[0].getTop();
                int right = j[0].getRight();
                int bottom = j[0].getBottom();
                for (int i = 0; i < this.f680b; i++) {
                    View view = j[i];
                    left = Math.min(left, view.getLeft());
                    top = Math.min(top, view.getTop());
                    right = Math.max(right, view.getRight());
                    bottom = Math.max(bottom, view.getBottom());
                }
                this.f521p = right;
                this.f522q = bottom;
                this.f523r = left;
                this.f524s = top;
                if (Float.isNaN(this.f513h)) {
                    this.f519n = (left + right) / 2;
                } else {
                    this.f519n = this.f513h;
                }
                if (Float.isNaN(this.f514i)) {
                    this.f520o = (top + bottom) / 2;
                } else {
                    this.f520o = this.f514i;
                }
            } else {
                this.f520o = this.f514i;
                this.f519n = this.f513h;
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        m12388g();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.f513h = f;
        m12429u();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.f514i = f;
        m12429u();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.f515j = f;
        m12429u();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.f517l = f;
        m12429u();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.f518m = f;
        m12429u();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.f527v = f;
        m12429u();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.f528w = f;
        m12429u();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        m12388g();
    }

    /* renamed from: t */
    public final void m12430t() {
        int i;
        if (!(this.f516k == null || (i = this.f680b) == 0)) {
            View[] viewArr = this.f526u;
            if (viewArr == null || viewArr.length != i) {
                this.f526u = new View[i];
            }
            for (int i2 = 0; i2 < this.f680b; i2++) {
                this.f526u[i2] = this.f516k.m12375f(this.f679a[i2]);
            }
        }
    }

    /* renamed from: u */
    public final void m12429u() {
        if (this.f516k != null) {
            if (this.f526u == null) {
                m12430t();
            }
            m12431s();
            double radians = Math.toRadians(this.f515j);
            float sin = (float) Math.sin(radians);
            float cos = (float) Math.cos(radians);
            float f = this.f517l;
            float f2 = f * cos;
            float f3 = this.f518m;
            float f4 = (-f3) * sin;
            float f5 = f * sin;
            float f6 = f3 * cos;
            for (int i = 0; i < this.f680b; i++) {
                View view = this.f526u[i];
                int left = view.getLeft();
                int top = view.getTop();
                float right = ((view.getRight() + left) / 2) - this.f519n;
                float bottom = ((view.getBottom() + top) / 2) - this.f520o;
                view.setTranslationX((((f4 * bottom) + (f2 * right)) - right) + this.f527v);
                view.setTranslationY((((f6 * bottom) + (right * f5)) - bottom) + this.f528w);
                view.setScaleY(this.f518m);
                view.setScaleX(this.f517l);
                view.setRotation(this.f515j);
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
