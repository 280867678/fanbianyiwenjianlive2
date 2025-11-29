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
    public ConstraintSet f2876a;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    /* renamed from: a */
    public final void m40455a(AttributeSet attributeSet) {
        Log.v("Constraints", " ################# init");
    }

    public ConstraintSet getConstraintSet() {
        if (this.f2876a == null) {
            this.f2876a = new ConstraintSet();
        }
        this.f2876a.m40485a(this);
        return this.f2876a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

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
        m40455a(attributeSet);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40455a(attributeSet);
        super.setVisibility(8);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ConstraintLayout.LayoutParams {

        /* renamed from: Aa */
        public float f2877Aa;

        /* renamed from: Ba */
        public float f2878Ba;

        /* renamed from: pa */
        public float f2879pa;

        /* renamed from: qa */
        public boolean f2880qa;

        /* renamed from: ra */
        public float f2881ra;

        /* renamed from: sa */
        public float f2882sa;

        /* renamed from: ta */
        public float f2883ta;

        /* renamed from: ua */
        public float f2884ua;

        /* renamed from: va */
        public float f2885va;

        /* renamed from: wa */
        public float f2886wa;

        /* renamed from: xa */
        public float f2887xa;

        /* renamed from: ya */
        public float f2888ya;

        /* renamed from: za */
        public float f2889za;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f2879pa = 1.0f;
            this.f2880qa = false;
            this.f2881ra = 0.0f;
            this.f2882sa = 0.0f;
            this.f2883ta = 0.0f;
            this.f2884ua = 0.0f;
            this.f2885va = 1.0f;
            this.f2886wa = 1.0f;
            this.f2887xa = 0.0f;
            this.f2888ya = 0.0f;
            this.f2889za = 0.0f;
            this.f2877Aa = 0.0f;
            this.f2878Ba = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2879pa = 1.0f;
            this.f2880qa = false;
            this.f2881ra = 0.0f;
            this.f2882sa = 0.0f;
            this.f2883ta = 0.0f;
            this.f2884ua = 0.0f;
            this.f2885va = 1.0f;
            this.f2886wa = 1.0f;
            this.f2887xa = 0.0f;
            this.f2888ya = 0.0f;
            this.f2889za = 0.0f;
            this.f2877Aa = 0.0f;
            this.f2878Ba = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0220R.styleable.ConstraintSet);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.ConstraintSet_android_alpha) {
                    this.f2879pa = obtainStyledAttributes.getFloat(index, this.f2879pa);
                } else if (index == C0220R.styleable.ConstraintSet_android_elevation) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        this.f2881ra = obtainStyledAttributes.getFloat(index, this.f2881ra);
                        this.f2880qa = true;
                    }
                } else if (index == C0220R.styleable.ConstraintSet_android_rotationX) {
                    this.f2883ta = obtainStyledAttributes.getFloat(index, this.f2883ta);
                } else if (index == C0220R.styleable.ConstraintSet_android_rotationY) {
                    this.f2884ua = obtainStyledAttributes.getFloat(index, this.f2884ua);
                } else if (index == C0220R.styleable.ConstraintSet_android_rotation) {
                    this.f2882sa = obtainStyledAttributes.getFloat(index, this.f2882sa);
                } else if (index == C0220R.styleable.ConstraintSet_android_scaleX) {
                    this.f2885va = obtainStyledAttributes.getFloat(index, this.f2885va);
                } else if (index == C0220R.styleable.ConstraintSet_android_scaleY) {
                    this.f2886wa = obtainStyledAttributes.getFloat(index, this.f2886wa);
                } else if (index == C0220R.styleable.ConstraintSet_android_transformPivotX) {
                    this.f2887xa = obtainStyledAttributes.getFloat(index, this.f2887xa);
                } else if (index == C0220R.styleable.ConstraintSet_android_transformPivotY) {
                    this.f2888ya = obtainStyledAttributes.getFloat(index, this.f2888ya);
                } else if (index == C0220R.styleable.ConstraintSet_android_translationX) {
                    this.f2889za = obtainStyledAttributes.getFloat(index, this.f2889za);
                } else if (index == C0220R.styleable.ConstraintSet_android_translationY) {
                    this.f2877Aa = obtainStyledAttributes.getFloat(index, this.f2877Aa);
                } else if (index == C0220R.styleable.ConstraintSet_android_translationZ && Build.VERSION.SDK_INT >= 21) {
                    this.f2878Ba = obtainStyledAttributes.getFloat(index, this.f2878Ba);
                }
            }
        }
    }
}
