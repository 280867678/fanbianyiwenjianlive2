package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: i */
    public int f2630i;

    /* renamed from: j */
    public int f2631j;

    /* renamed from: k */
    public androidx.constraintlayout.solver.widgets.Barrier f2632k;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    /* renamed from: a */
    public final void m40556a(ConstraintWidget constraintWidget, int i, boolean z) {
        this.f2631j = i;
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = this.f2630i;
            if (i2 == 5) {
                this.f2631j = 0;
            } else if (i2 == 6) {
                this.f2631j = 1;
            }
        } else if (z) {
            int i3 = this.f2630i;
            if (i3 == 5) {
                this.f2631j = 1;
            } else if (i3 == 6) {
                this.f2631j = 0;
            }
        } else {
            int i4 = this.f2630i;
            if (i4 == 5) {
                this.f2631j = 0;
            } else if (i4 == 6) {
                this.f2631j = 1;
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.Barrier) {
            ((androidx.constraintlayout.solver.widgets.Barrier) constraintWidget).m40842t(this.f2631j);
        }
    }

    /* renamed from: c */
    public boolean m40555c() {
        return this.f2632k.m40847J();
    }

    public int getMargin() {
        return this.f2632k.m40845L();
    }

    public int getType() {
        return this.f2630i;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f2632k.m40843d(z);
    }

    public void setDpMargin(int i) {
        androidx.constraintlayout.solver.widgets.Barrier barrier = this.f2632k;
        barrier.m40841u((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.f2632k.m40841u(i);
    }

    public void setType(int i) {
        this.f2630i = i;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40541a(ConstraintWidget constraintWidget, boolean z) {
        m40556a(constraintWidget, this.f2630i, z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40441a(AttributeSet attributeSet) {
        super.mo40441a(attributeSet);
        this.f2632k = new androidx.constraintlayout.solver.widgets.Barrier();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0220R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f2632k.m40843d(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.f2632k.m40841u(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
        }
        this.f2652d = this.f2632k;
        m40535b();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40537a(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        super.mo40537a(constraint, helperWidget, layoutParams, sparseArray);
        if (helperWidget instanceof androidx.constraintlayout.solver.widgets.Barrier) {
            androidx.constraintlayout.solver.widgets.Barrier barrier = (androidx.constraintlayout.solver.widgets.Barrier) helperWidget;
            m40556a(barrier, constraint.f2783d.f2817ca, ((ConstraintWidgetContainer) helperWidget.m40750t()).m40737S());
            barrier.m40843d(constraint.f2783d.f2833ka);
            barrier.m40841u(constraint.f2783d.f2819da);
        }
    }
}
