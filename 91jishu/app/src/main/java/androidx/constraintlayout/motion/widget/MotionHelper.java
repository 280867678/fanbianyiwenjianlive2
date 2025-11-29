package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0416f;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.AbstractC0314i {

    /* renamed from: j */
    private boolean f1403j = false;

    /* renamed from: k */
    private boolean f1404k = false;

    /* renamed from: l */
    private float f1405l;

    /* renamed from: m */
    protected View[] f1406m;

    public MotionHelper(Context context) {
        super(context);
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mo24900n(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        mo24900n(attributeSet);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0314i
    /* renamed from: a */
    public void mo25287a(MotionLayout motionLayout, int i, int i2, float f) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0314i
    /* renamed from: b */
    public void mo25286b(MotionLayout motionLayout, int i, int i2) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0314i
    /* renamed from: c */
    public void mo25285c(MotionLayout motionLayout, int i, boolean z, float f) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0314i
    /* renamed from: d */
    public void mo25284d(MotionLayout motionLayout, int i) {
    }

    public float getProgress() {
        return this.f1405l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo24900n(AttributeSet attributeSet) {
        super.mo24900n(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416f.f2179F6);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2197H6) {
                    this.f1403j = obtainStyledAttributes.getBoolean(index, this.f1403j);
                } else if (index == C0416f.f2188G6) {
                    this.f1404k = obtainStyledAttributes.getBoolean(index, this.f1404k);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f) {
        this.f1405l = f;
        int i = 0;
        if (this.f1872b > 0) {
            this.f1406m = m24939m((ConstraintLayout) getParent());
            while (i < this.f1872b) {
                m25374y(this.f1406m[i], f);
                i++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i < childCount) {
            View childAt = viewGroup.getChildAt(i);
            if (!(childAt instanceof MotionHelper)) {
                m25374y(childAt, f);
            }
            i++;
        }
    }

    /* renamed from: w */
    public boolean m25376w() {
        return this.f1404k;
    }

    /* renamed from: x */
    public boolean m25375x() {
        return this.f1403j;
    }

    /* renamed from: y */
    public void m25374y(View view, float f) {
    }
}
