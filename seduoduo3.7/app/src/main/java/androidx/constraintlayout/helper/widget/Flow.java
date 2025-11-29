package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.C0220R;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.VirtualLayout;

/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: k */
    public androidx.constraintlayout.solver.widgets.Flow f1575k;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40541a(ConstraintWidget constraintWidget, boolean z) {
        this.f1575k.m40634d(z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i, int i2) {
        mo40440a(this.f1575k, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.f1575k.m40695e(f);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.f1575k.m40719A(i);
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.f1575k.m40693f(f);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.f1575k.m40718B(i);
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.f1575k.m40717C(i);
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.f1575k.m40690g(f);
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.f1575k.m40716D(i);
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.f1575k.m40715E(i);
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.f1575k.m40712H(i);
        requestLayout();
    }

    public void setOrientation(int i) {
        this.f1575k.m40711I(i);
        requestLayout();
    }

    public void setPadding(int i) {
        this.f1575k.m40632t(i);
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.f1575k.m40631u(i);
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.f1575k.m40629w(i);
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.f1575k.m40628x(i);
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.f1575k.m40626z(i);
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.f1575k.m40710J(i);
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.f1575k.m40684j(f);
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.f1575k.m40709K(i);
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.f1575k.m40708L(i);
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.f1575k.m40707M(i);
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: a */
    public void mo40440a(androidx.constraintlayout.solver.widgets.VirtualLayout virtualLayout, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (virtualLayout != null) {
            virtualLayout.mo40636b(mode, size, mode2, size2);
            setMeasuredDimension(virtualLayout.m40645L(), virtualLayout.m40646K());
            return;
        }
        setMeasuredDimension(0, 0);
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40537a(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        super.mo40537a(constraint, helperWidget, layoutParams, sparseArray);
        if (helperWidget instanceof androidx.constraintlayout.solver.widgets.Flow) {
            androidx.constraintlayout.solver.widgets.Flow flow = (androidx.constraintlayout.solver.widgets.Flow) helperWidget;
            int i = layoutParams.f2700S;
            if (i != -1) {
                flow.m40711I(i);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40441a(AttributeSet attributeSet) {
        super.mo40441a(attributeSet);
        this.f1575k = new androidx.constraintlayout.solver.widgets.Flow();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0220R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.ConstraintLayout_Layout_android_orientation) {
                    this.f1575k.m40711I(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_android_padding) {
                    this.f1575k.m40632t(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_android_paddingStart) {
                    this.f1575k.m40627y(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_android_paddingEnd) {
                    this.f1575k.m40630v(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f1575k.m40629w(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_android_paddingTop) {
                    this.f1575k.m40626z(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_android_paddingRight) {
                    this.f1575k.m40628x(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f1575k.m40631u(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f1575k.m40707M(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f1575k.m40715E(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f1575k.m40708L(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f1575k.m40719A(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f1575k.m40714F(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f1575k.m40718B(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f1575k.m40713G(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f1575k.m40690g(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f1575k.m40695e(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f1575k.m40688h(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f1575k.m40693f(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f1575k.m40686i(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f1575k.m40684j(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f1575k.m40717C(obtainStyledAttributes.getInt(index, 2));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f1575k.m40710J(obtainStyledAttributes.getInt(index, 2));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f1575k.m40716D(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f1575k.m40709K(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f1575k.m40712H(obtainStyledAttributes.getInt(index, -1));
                }
            }
        }
        this.f2652d = this.f1575k;
        m40535b();
    }
}
