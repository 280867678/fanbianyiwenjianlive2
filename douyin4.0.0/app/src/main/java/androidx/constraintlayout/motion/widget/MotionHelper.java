package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0416R;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.AbstractC0318g, Animatable {

    /* renamed from: a */
    protected View[] f2046a;

    /* renamed from: b */
    private boolean f2047b = false;

    /* renamed from: c */
    private boolean f2048c = false;

    /* renamed from: d */
    private float f2049d;

    /* renamed from: a */
    public void m42023a(View view, float f) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0318g
    /* renamed from: a */
    public void mo41466a(MotionLayout motionLayout, int i) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0318g
    /* renamed from: a */
    public void mo41465a(MotionLayout motionLayout, int i, int i2) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0318g
    /* renamed from: a */
    public void mo41464a(MotionLayout motionLayout, int i, int i2, float f) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0318g
    /* renamed from: a */
    public void mo41463a(MotionLayout motionLayout, int i, boolean z, float f) {
    }

    public MotionHelper(Context context) {
        super(context);
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mo40655a(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        mo40655a(attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40655a(AttributeSet attributeSet) {
        super.mo40655a(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416R.styleable.MotionHelper);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.MotionHelper_onShow) {
                    this.f2047b = obtainStyledAttributes.getBoolean(index, this.f2047b);
                } else if (index == C0416R.styleable.MotionHelper_onHide) {
                    this.f2048c = obtainStyledAttributes.getBoolean(index, this.f2048c);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    public boolean m42024a() {
        return this.f2047b;
    }

    /* renamed from: b */
    public boolean m42022b() {
        return this.f2048c;
    }

    @Override // androidx.constraintlayout.motion.widget.Animatable
    public float getProgress() {
        return this.f2049d;
    }

    @Override // androidx.constraintlayout.motion.widget.Animatable
    public void setProgress(float f) {
        this.f2049d = f;
        int i = 0;
        if (this.f3454q > 0) {
            this.f2046a = m40696e((ConstraintLayout) getParent());
            while (i < this.f3454q) {
                m42023a(this.f2046a[i], f);
                i++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i < childCount) {
            View childAt = viewGroup.getChildAt(i);
            if (!(childAt instanceof MotionHelper)) {
                m42023a(childAt, f);
            }
            i++;
        }
    }
}
