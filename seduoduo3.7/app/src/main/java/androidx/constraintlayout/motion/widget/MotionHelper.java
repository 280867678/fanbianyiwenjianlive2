package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0220R;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements Animatable, MotionLayout.TransitionListener {

    /* renamed from: i */
    public boolean f1847i = false;

    /* renamed from: j */
    public boolean f1848j = false;

    /* renamed from: k */
    public float f1849k;

    /* renamed from: l */
    public View[] f1850l;

    public MotionHelper(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40441a(AttributeSet attributeSet) {
        super.mo40441a(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0220R.styleable.MotionHelper);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.MotionHelper_onShow) {
                    this.f1847i = obtainStyledAttributes.getBoolean(index, this.f1847i);
                } else if (index == C0220R.styleable.MotionHelper_onHide) {
                    this.f1848j = obtainStyledAttributes.getBoolean(index, this.f1848j);
                }
            }
        }
    }

    /* renamed from: a */
    public void m41179a(View view, float f) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    /* renamed from: a */
    public void mo40950a(MotionLayout motionLayout, int i) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    /* renamed from: a */
    public void mo40949a(MotionLayout motionLayout, int i, int i2) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    /* renamed from: a */
    public void mo40948a(MotionLayout motionLayout, int i, int i2, float f) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    /* renamed from: a */
    public void mo40947a(MotionLayout motionLayout, int i, boolean z, float f) {
    }

    /* renamed from: c */
    public boolean m41178c() {
        return this.f1848j;
    }

    /* renamed from: d */
    public boolean m41177d() {
        return this.f1847i;
    }

    public float getProgress() {
        return this.f1849k;
    }

    public void setProgress(float f) {
        this.f1849k = f;
        int i = 0;
        if (this.f2650b > 0) {
            this.f1850l = m40534b((ConstraintLayout) getParent());
            while (i < this.f2650b) {
                m41179a(this.f1850l[i], f);
                i++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i < childCount) {
            View childAt = viewGroup.getChildAt(i);
            if (!(childAt instanceof MotionHelper)) {
                m41179a(childAt, f);
            }
            i++;
        }
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mo40441a(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        mo40441a(attributeSet);
    }
}
