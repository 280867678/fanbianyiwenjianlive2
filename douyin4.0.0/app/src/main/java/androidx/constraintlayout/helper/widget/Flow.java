package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.C0416R;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.VirtualLayout;

/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: a */
    public static final int f1903a = 0;

    /* renamed from: b */
    public static final int f1904b = 1;

    /* renamed from: c */
    public static final int f1905c = 0;

    /* renamed from: d */
    public static final int f1906d = 1;

    /* renamed from: e */
    public static final int f1907e = 2;

    /* renamed from: f */
    public static final int f1908f = 0;

    /* renamed from: g */
    public static final int f1909g = 1;

    /* renamed from: h */
    public static final int f1910h = 2;

    /* renamed from: i */
    public static final int f1911i = 0;

    /* renamed from: j */
    public static final int f1912j = 1;

    /* renamed from: k */
    public static final int f1913k = 2;

    /* renamed from: l */
    public static final int f1914l = 0;

    /* renamed from: m */
    public static final int f1915m = 1;

    /* renamed from: n */
    public static final int f1916n = 2;

    /* renamed from: o */
    public static final int f1917o = 3;

    /* renamed from: w */
    private static final String f1918w = "Flow";

    /* renamed from: x */
    private androidx.constraintlayout.solver.widgets.Flow f1919x;

    public Flow(Context context) {
        super(context);
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40709a(ConstraintWidget constraintWidget, boolean z) {
        this.f1919x.m40765a(z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i, int i2) {
        mo40654a(this.f1919x, i, i2);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: a */
    public void mo40654a(androidx.constraintlayout.solver.widgets.VirtualLayout kVar, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (kVar != null) {
            kVar.mo40760b(mode, size, mode2, size2);
            setMeasuredDimension(kVar.m40764aq(), kVar.m40763ar());
            return;
        }
        setMeasuredDimension(0, 0);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40705a(ConstraintSet.C0422a aVar, HelperWidget hVar, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        super.mo40705a(aVar, hVar, layoutParams, sparseArray);
        if (hVar instanceof androidx.constraintlayout.solver.widgets.Flow) {
            androidx.constraintlayout.solver.widgets.Flow eVar = (androidx.constraintlayout.solver.widgets.Flow) hVar;
            if (layoutParams.f3554ak != -1) {
                eVar.m40856a(layoutParams.f3554ak);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40655a(AttributeSet attributeSet) {
        super.mo40655a(attributeSet);
        this.f1919x = new androidx.constraintlayout.solver.widgets.Flow();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.ConstraintLayout_Layout_android_orientation) {
                    this.f1919x.m40856a(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_android_padding) {
                    this.f1919x.m40774N(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_android_paddingStart) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        this.f1919x.m40773O(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                    }
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_android_paddingEnd) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        this.f1919x.m40772P(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                    }
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f1919x.m40771Q(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_android_paddingTop) {
                    this.f1919x.m40770R(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_android_paddingRight) {
                    this.f1919x.m40769S(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f1919x.m40768T(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f1919x.m40860I(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f1919x.m40864E(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f1919x.m40863F(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f1919x.m40851b(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f1919x.m40866C(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f1919x.m40867B(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f1919x.m40865D(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f1919x.m40843e(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f1919x.m40839g(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f1919x.m40835i(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f1919x.m40837h(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f1919x.m40832j(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f1919x.m40841f(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f1919x.m40862G(obtainStyledAttributes.getInt(index, 2));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f1919x.m40861H(obtainStyledAttributes.getInt(index, 2));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f1919x.m40859J(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f1919x.m40858K(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f1919x.m40857L(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f3456s = this.f1919x;
        m40701c();
    }

    public void setOrientation(int i) {
        this.f1919x.m40856a(i);
        requestLayout();
    }

    public void setPadding(int i) {
        this.f1919x.m40774N(i);
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.f1919x.m40771Q(i);
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.f1919x.m40770R(i);
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.f1919x.m40769S(i);
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.f1919x.m40768T(i);
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.f1919x.m40860I(i);
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.f1919x.m40864E(i);
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.f1919x.m40863F(i);
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.f1919x.m40843e(f);
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.f1919x.m40841f(f);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.f1919x.m40851b(i);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.f1919x.m40867B(i);
        requestLayout();
    }

    public void setFirstHorizontalBias(float f) {
        this.f1919x.m40839g(f);
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.f1919x.m40837h(f);
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.f1919x.m40862G(i);
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.f1919x.m40861H(i);
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.f1919x.m40859J(i);
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.f1919x.m40858K(i);
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.f1919x.m40857L(i);
        requestLayout();
    }
}
