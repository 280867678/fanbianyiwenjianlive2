package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.C0397c;
import androidx.constraintlayout.widget.C0405f;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.C0960g;
import p006b.p021e.p024b.p025k.C0965j;
import p006b.p021e.p024b.p025k.C0967l;

/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: l */
    private C0960g f1384l;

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
    public void mo2032n(AttributeSet attributeSet) {
        super.mo2032n(attributeSet);
        this.f1384l = new C0960g();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0405f.f2363a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0405f.f2373b1) {
                    this.f1384l.mo5712o2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0405f.f2383c1) {
                    this.f1384l.mo5755u1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0405f.f2483m1) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        this.f1384l.mo5760z1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                    }
                } else if (index == C0405f.f2493n1) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        this.f1384l.mo5757w1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                    }
                } else if (index == C0405f.f2393d1) {
                    this.f1384l.mo5758x1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0405f.f2403e1) {
                    this.f1384l.mo5741A1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0405f.f2413f1) {
                    this.f1384l.mo5759y1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0405f.f2423g1) {
                    this.f1384l.mo5756v1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0405f.f2237M1) {
                    this.f1384l.mo5717t2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0405f.f2147C1) {
                    this.f1384l.mo5705i2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0405f.f2228L1) {
                    this.f1384l.mo5716s2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0405f.f2574w1) {
                    this.f1384l.mo5699c2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0405f.f2165E1) {
                    this.f1384l.mo5707k2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0405f.f2592y1) {
                    this.f1384l.mo5701e2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0405f.f2183G1) {
                    this.f1384l.mo5709m2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0405f.f2129A1) {
                    this.f1384l.mo5703g2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0405f.f2565v1) {
                    this.f1384l.mo5698b2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0405f.f2156D1) {
                    this.f1384l.mo5706j2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0405f.f2583x1) {
                    this.f1384l.mo5700d2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0405f.f2174F1) {
                    this.f1384l.mo5708l2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0405f.f2210J1) {
                    this.f1384l.mo5714q2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0405f.f2601z1) {
                    this.f1384l.mo5702f2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == C0405f.f2201I1) {
                    this.f1384l.mo5713p2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == C0405f.f2138B1) {
                    this.f1384l.mo5704h2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0405f.f2219K1) {
                    this.f1384l.mo5715r2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0405f.f2192H1) {
                    this.f1384l.mo5710n2(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f1874d = this.f1384l;
        mo2376v();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    public void mo2033o(C0397c.C0398a c0398a, C0965j c0965j, ConstraintLayout.C0387b c0387b, SparseArray<C0956e> sparseArray) {
        super.mo2033o(c0398a, c0965j, c0387b, sparseArray);
        if (c0965j instanceof C0960g) {
            C0960g c0960g = (C0960g) c0965j;
            int i = c0387b.f1922S;
            if (i == -1) {
                return;
            }
            c0960g.mo5712o2(i);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i, int i2) {
        mo2056w(this.f1384l, i, i2);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: p */
    public void mo2035p(C0956e c0956e, boolean z) {
        this.f1384l.mo5742g1(z);
    }

    public void setFirstHorizontalBias(float f) {
        this.f1384l.mo5698b2(f);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.f1384l.mo5699c2(i);
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.f1384l.mo5700d2(f);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.f1384l.mo5701e2(i);
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.f1384l.mo5702f2(i);
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.f1384l.mo5703g2(f);
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.f1384l.mo5704h2(i);
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.f1384l.mo5705i2(i);
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.f1384l.mo5710n2(i);
        requestLayout();
    }

    public void setOrientation(int i) {
        this.f1384l.mo5712o2(i);
        requestLayout();
    }

    public void setPadding(int i) {
        this.f1384l.mo5755u1(i);
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.f1384l.mo5756v1(i);
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.f1384l.mo5758x1(i);
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.f1384l.mo5759y1(i);
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.f1384l.mo5741A1(i);
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.f1384l.mo5713p2(i);
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.f1384l.mo5714q2(f);
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.f1384l.mo5715r2(i);
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.f1384l.mo5716s2(i);
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.f1384l.mo5717t2(i);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: w */
    public void mo2056w(C0967l c0967l, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (c0967l == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        c0967l.mo5711o1(mode, size, mode2, size2);
        setMeasuredDimension(c0967l.mo5745j1(), c0967l.mo5744i1());
    }
}
