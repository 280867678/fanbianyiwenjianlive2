package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import tencent.p020a0.C0820f;

/* loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.AbstractC0095h {

    /* renamed from: h */
    public boolean f531h = false;

    /* renamed from: i */
    public boolean f532i = false;

    /* renamed from: j */
    public float f533j;

    /* renamed from: k */
    public View[] f534k;

    public MotionHelper(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0095h
    /* renamed from: a */
    public void mo12400a(MotionLayout motionLayout, int i, int i2, float f) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0095h
    /* renamed from: b */
    public void mo12399b(MotionLayout motionLayout, int i, int i2) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0095h
    /* renamed from: c */
    public void mo12398c(MotionLayout motionLayout, int i, boolean z, float f) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0095h
    /* renamed from: d */
    public void mo12397d(MotionLayout motionLayout, int i) {
    }

    public float getProgress() {
        return this.f533j;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: k */
    public void mo12361k(AttributeSet attributeSet) {
        super.mo12361k(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0820f.f5269o);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 1) {
                    this.f531h = obtainStyledAttributes.getBoolean(index, this.f531h);
                } else if (index == 0) {
                    this.f532i = obtainStyledAttributes.getBoolean(index, this.f532i);
                }
            }
        }
    }

    /* renamed from: s */
    public void m12428s() {
    }

    public void setProgress(float f) {
        this.f533j = f;
        int i = 0;
        if (this.f680b > 0) {
            this.f534k = m12385j((ConstraintLayout) getParent());
            while (i < this.f680b) {
                View view = this.f534k[i];
                m12428s();
                i++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i < childCount) {
            if (!(viewGroup.getChildAt(i) instanceof MotionHelper)) {
                m12428s();
            }
            i++;
        }
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mo12361k(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        mo12361k(attributeSet);
    }
}
