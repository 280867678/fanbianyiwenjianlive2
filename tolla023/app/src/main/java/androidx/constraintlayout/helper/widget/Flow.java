package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.C0408c;
import androidx.constraintlayout.widget.C0416f;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.C0986g;
import p006b.p021e.p024b.p025k.C0991j;
import p006b.p021e.p024b.p025k.C0993l;

/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: l */
    private C0986g f1384l;

    public Flow(Context context) {
        super(context);
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo25935n(AttributeSet attributeSet) {
        super.mo25935n(attributeSet);
        this.f1384l = new C0986g();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416f.f2363a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2373b1) {
                    this.f1384l.m23214o2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416f.f2383c1) {
                    this.f1384l.m23159u1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416f.f2483m1) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        this.f1384l.m23154z1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                    }
                } else if (index == C0416f.f2493n1) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        this.f1384l.m23157w1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                    }
                } else if (index == C0416f.f2393d1) {
                    this.f1384l.m23156x1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416f.f2403e1) {
                    this.f1384l.m23175A1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416f.f2413f1) {
                    this.f1384l.m23155y1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416f.f2423g1) {
                    this.f1384l.m23158v1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416f.f2237M1) {
                    this.f1384l.m23209t2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416f.f2147C1) {
                    this.f1384l.m23220i2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416f.f2228L1) {
                    this.f1384l.m23210s2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416f.f2574w1) {
                    this.f1384l.m23226c2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416f.f2165E1) {
                    this.f1384l.m23218k2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416f.f2592y1) {
                    this.f1384l.m23224e2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416f.f2183G1) {
                    this.f1384l.m23216m2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416f.f2129A1) {
                    this.f1384l.m23222g2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416f.f2565v1) {
                    this.f1384l.m23227b2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416f.f2156D1) {
                    this.f1384l.m23219j2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416f.f2583x1) {
                    this.f1384l.m23225d2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416f.f2174F1) {
                    this.f1384l.m23217l2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416f.f2210J1) {
                    this.f1384l.m23212q2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0416f.f2601z1) {
                    this.f1384l.m23223f2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == C0416f.f2201I1) {
                    this.f1384l.m23213p2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == C0416f.f2138B1) {
                    this.f1384l.m23221h2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416f.f2219K1) {
                    this.f1384l.m23211r2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0416f.f2192H1) {
                    this.f1384l.m23215n2(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f1874d = this.f1384l;
        m25967v();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    public void mo25973o(C0408c.C0409a c0409a, C0991j c0991j, ConstraintLayout.C0398b c0398b, SparseArray<C0982e> sparseArray) {
        super.mo25973o(c0409a, c0991j, c0398b, sparseArray);
        if (c0991j instanceof C0986g) {
            C0986g c0986g = (C0986g) c0991j;
            int i = c0398b.f1922S;
            if (i == -1) {
                return;
            }
            c0986g.m23214o2(i);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i, int i2) {
        mo25934w(this.f1384l, i, i2);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: p */
    public void mo25972p(C0982e c0982e, boolean z) {
        this.f1384l.m23173g1(z);
    }

    public void setFirstHorizontalBias(float f) {
        this.f1384l.m23227b2(f);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.f1384l.m23226c2(i);
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.f1384l.m23225d2(f);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.f1384l.m23224e2(i);
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.f1384l.m23223f2(i);
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.f1384l.m23222g2(f);
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.f1384l.m23221h2(i);
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.f1384l.m23220i2(i);
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.f1384l.m23215n2(i);
        requestLayout();
    }

    public void setOrientation(int i) {
        this.f1384l.m23214o2(i);
        requestLayout();
    }

    public void setPadding(int i) {
        this.f1384l.m23159u1(i);
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.f1384l.m23158v1(i);
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.f1384l.m23156x1(i);
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.f1384l.m23155y1(i);
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.f1384l.m23175A1(i);
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.f1384l.m23213p2(i);
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.f1384l.m23212q2(f);
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.f1384l.m23211r2(i);
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.f1384l.m23210s2(i);
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.f1384l.m23209t2(i);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: w */
    public void mo25934w(C0993l c0993l, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (c0993l == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        c0993l.mo23165o1(mode, size, mode2, size2);
        setMeasuredDimension(c0993l.m23170j1(), c0993l.m23171i1());
    }
}
