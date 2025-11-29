package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import tencent.p020a0.C0820f;
import tencent.p020a0.ConstraintSet;
import tencent.p767y.ConstraintWidget;
import tencent.p767y.HelperWidget;

/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: j */
    public tencent.p767y.Flow f512j;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: k */
    public void mo12361k(AttributeSet attributeSet) {
        super.mo12361k(attributeSet);
        this.f512j = new tencent.p767y.Flow();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0820f.f5256b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f512j.f25766h1 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    tencent.p767y.Flow fVar = this.f512j;
                    int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    fVar.f25798E0 = dimensionPixelSize;
                    fVar.f25799F0 = dimensionPixelSize;
                    fVar.f25800G0 = dimensionPixelSize;
                    fVar.f25801H0 = dimensionPixelSize;
                } else if (index == 11) {
                    tencent.p767y.Flow fVar2 = this.f512j;
                    int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    fVar2.f25800G0 = dimensionPixelSize2;
                    fVar2.f25802I0 = dimensionPixelSize2;
                    fVar2.f25803J0 = dimensionPixelSize2;
                } else if (index == 12) {
                    this.f512j.f25801H0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f512j.f25802I0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f512j.f25798E0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f512j.f25803J0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f512j.f25799F0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 37) {
                    this.f512j.f25764f1 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 27) {
                    this.f512j.f25748P0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 36) {
                    this.f512j.f25749Q0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 21) {
                    this.f512j.f25750R0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 29) {
                    this.f512j.f25752T0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 23) {
                    this.f512j.f25751S0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 31) {
                    this.f512j.f25753U0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 25) {
                    this.f512j.f25754V0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 20) {
                    this.f512j.f25756X0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 28) {
                    this.f512j.f25758Z0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 22) {
                    this.f512j.f25757Y0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 30) {
                    this.f512j.f25759a1 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 34) {
                    this.f512j.f25755W0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 24) {
                    this.f512j.f25762d1 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 33) {
                    this.f512j.f25763e1 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 26) {
                    this.f512j.f25760b1 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 35) {
                    this.f512j.f25761c1 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 32) {
                    this.f512j.f25765g1 = obtainStyledAttributes.getInt(index, -1);
                }
            }
        }
        this.f682d = this.f512j;
        m12379r();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: l */
    public void mo12384l(ConstraintSet.C0814a aVar, HelperWidget iVar, ConstraintLayout.C0102a aVar2, SparseArray<ConstraintWidget> sparseArray) {
        super.mo12384l(aVar, iVar, aVar2, sparseArray);
        if (iVar instanceof tencent.p767y.Flow) {
            tencent.p767y.Flow fVar = (tencent.p767y.Flow) iVar;
            int i = aVar2.f720R;
            if (i != -1) {
                fVar.f25766h1 = i;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: m */
    public void mo12383m(ConstraintWidget dVar, boolean z) {
        tencent.p767y.Flow fVar = this.f512j;
        int i = fVar.f25800G0;
        if (i <= 0 && fVar.f25801H0 <= 0) {
            return;
        }
        if (z) {
            fVar.f25802I0 = fVar.f25801H0;
            fVar.f25803J0 = i;
            return;
        }
        fVar.f25802I0 = i;
        fVar.f25803J0 = fVar.f25801H0;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i, int i2) {
        mo12360s(this.f512j, i, i2);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: s */
    public void mo12360s(tencent.p767y.VirtualLayout kVar, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (kVar != null) {
            kVar.mo1122L(mode, size, mode2, size2);
            setMeasuredDimension(kVar.f25805L0, kVar.f25806M0);
            return;
        }
        setMeasuredDimension(0, 0);
    }

    public void setFirstHorizontalBias(float f) {
        this.f512j.f25756X0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.f512j.f25750R0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.f512j.f25757Y0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.f512j.f25751S0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.f512j.f25762d1 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.f512j.f25754V0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.f512j.f25760b1 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.f512j.f25748P0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.f512j.f25765g1 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.f512j.f25766h1 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        tencent.p767y.Flow fVar = this.f512j;
        fVar.f25798E0 = i;
        fVar.f25799F0 = i;
        fVar.f25800G0 = i;
        fVar.f25801H0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.f512j.f25799F0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.f512j.f25802I0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.f512j.f25803J0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.f512j.f25798E0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.f512j.f25763e1 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.f512j.f25755W0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.f512j.f25761c1 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.f512j.f25749Q0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.f512j.f25764f1 = i;
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
