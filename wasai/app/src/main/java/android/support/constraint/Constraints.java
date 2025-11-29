package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.constraint.C0061g;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* renamed from: android.support.constraint.d */
/* loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* renamed from: a */
    ConstraintSet f622a;

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    /* renamed from: a */
    public C0059a generateLayoutParams(AttributeSet attributeSet) {
        return new C0059a(getContext(), attributeSet);
    }

    /* compiled from: Constraints.java */
    /* renamed from: android.support.constraint.d$a */
    /* loaded from: classes.dex */
    public static class C0059a extends ConstraintLayout.C0042a {

        /* renamed from: an */
        public float f623an;

        /* renamed from: ao */
        public boolean f624ao;

        /* renamed from: ap */
        public float f625ap;

        /* renamed from: aq */
        public float f626aq;

        /* renamed from: ar */
        public float f627ar;

        /* renamed from: as */
        public float f628as;

        /* renamed from: at */
        public float f629at;

        /* renamed from: au */
        public float f630au;

        /* renamed from: av */
        public float f631av;

        /* renamed from: aw */
        public float f632aw;

        /* renamed from: ax */
        public float f633ax;

        /* renamed from: ay */
        public float f634ay;

        /* renamed from: az */
        public float f635az;

        public C0059a(int i, int i2) {
            super(i, i2);
            this.f623an = 1.0f;
            this.f624ao = false;
            this.f625ap = 0.0f;
            this.f626aq = 0.0f;
            this.f627ar = 0.0f;
            this.f628as = 0.0f;
            this.f629at = 1.0f;
            this.f630au = 1.0f;
            this.f631av = 0.0f;
            this.f632aw = 0.0f;
            this.f633ax = 0.0f;
            this.f634ay = 0.0f;
            this.f635az = 0.0f;
        }

        public C0059a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f623an = 1.0f;
            this.f624ao = false;
            this.f625ap = 0.0f;
            this.f626aq = 0.0f;
            this.f627ar = 0.0f;
            this.f628as = 0.0f;
            this.f629at = 1.0f;
            this.f630au = 1.0f;
            this.f631av = 0.0f;
            this.f632aw = 0.0f;
            this.f633ax = 0.0f;
            this.f634ay = 0.0f;
            this.f635az = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0061g.C0063b.ConstraintSet);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0061g.C0063b.ConstraintSet_android_alpha) {
                    this.f623an = obtainStyledAttributes.getFloat(index, this.f623an);
                } else if (index == C0061g.C0063b.ConstraintSet_android_elevation) {
                    this.f625ap = obtainStyledAttributes.getFloat(index, this.f625ap);
                    this.f624ao = true;
                } else if (index == C0061g.C0063b.ConstraintSet_android_rotationX) {
                    this.f627ar = obtainStyledAttributes.getFloat(index, this.f627ar);
                } else if (index == C0061g.C0063b.ConstraintSet_android_rotationY) {
                    this.f628as = obtainStyledAttributes.getFloat(index, this.f628as);
                } else if (index == C0061g.C0063b.ConstraintSet_android_rotation) {
                    this.f626aq = obtainStyledAttributes.getFloat(index, this.f626aq);
                } else if (index == C0061g.C0063b.ConstraintSet_android_scaleX) {
                    this.f629at = obtainStyledAttributes.getFloat(index, this.f629at);
                } else if (index == C0061g.C0063b.ConstraintSet_android_scaleY) {
                    this.f630au = obtainStyledAttributes.getFloat(index, this.f630au);
                } else if (index == C0061g.C0063b.ConstraintSet_android_transformPivotX) {
                    this.f631av = obtainStyledAttributes.getFloat(index, this.f631av);
                } else if (index == C0061g.C0063b.ConstraintSet_android_transformPivotY) {
                    this.f632aw = obtainStyledAttributes.getFloat(index, this.f632aw);
                } else if (index == C0061g.C0063b.ConstraintSet_android_translationX) {
                    this.f633ax = obtainStyledAttributes.getFloat(index, this.f633ax);
                } else if (index == C0061g.C0063b.ConstraintSet_android_translationY) {
                    this.f634ay = obtainStyledAttributes.getFloat(index, this.f634ay);
                } else if (index == C0061g.C0063b.ConstraintSet_android_translationZ) {
                    this.f633ax = obtainStyledAttributes.getFloat(index, this.f635az);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C0059a generateDefaultLayoutParams() {
        return new C0059a(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.C0042a(layoutParams);
    }

    public ConstraintSet getConstraintSet() {
        if (this.f622a == null) {
            this.f622a = new ConstraintSet();
        }
        this.f622a.m25833a(this);
        return this.f622a;
    }
}
