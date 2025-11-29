package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import tencent.p020a0.C0820f;
import tencent.p020a0.ConstraintSet;
import tencent.p767y.ConstraintWidget;
import tencent.p767y.ConstraintWidgetContainer;
import tencent.p767y.HelperWidget;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: h */
    public int f676h;

    /* renamed from: i */
    public int f677i;

    /* renamed from: j */
    public tencent.p767y.Barrier f678j;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public int getMargin() {
        return this.f678j.f25611G0;
    }

    public int getType() {
        return this.f676h;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: k */
    public void mo12361k(AttributeSet attributeSet) {
        super.mo12361k(attributeSet);
        this.f678j = new tencent.p767y.Barrier();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0820f.f5256b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 15) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 14) {
                    this.f678j.f25610F0 = obtainStyledAttributes.getBoolean(index, true);
                } else if (index == 16) {
                    this.f678j.f25611G0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
        }
        this.f682d = this.f678j;
        m12379r();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: l */
    public void mo12384l(ConstraintSet.C0814a aVar, HelperWidget iVar, ConstraintLayout.C0102a aVar2, SparseArray<ConstraintWidget> sparseArray) {
        super.mo12384l(aVar, iVar, aVar2, sparseArray);
        if (iVar instanceof tencent.p767y.Barrier) {
            tencent.p767y.Barrier aVar3 = (tencent.p767y.Barrier) iVar;
            m12391s(aVar3, aVar.f5162d.f5195b0, ((ConstraintWidgetContainer) iVar.f25663M).f25737G0);
            ConstraintSet.C0815b bVar = aVar.f5162d;
            aVar3.f25610F0 = bVar.f5211j0;
            aVar3.f25611G0 = bVar.f5197c0;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: m */
    public void mo12383m(ConstraintWidget dVar, boolean z) {
        m12391s(dVar, this.f676h, z);
    }

    /* renamed from: s */
    public final void m12391s(ConstraintWidget dVar, int i, boolean z) {
        this.f677i = i;
        if (z) {
            int i2 = this.f676h;
            if (i2 == 5) {
                this.f677i = 1;
            } else if (i2 == 6) {
                this.f677i = 0;
            }
        } else {
            int i3 = this.f676h;
            if (i3 == 5) {
                this.f677i = 0;
            } else if (i3 == 6) {
                this.f677i = 1;
            }
        }
        if (dVar instanceof tencent.p767y.Barrier) {
            ((tencent.p767y.Barrier) dVar).f25609E0 = this.f677i;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f678j.f25610F0 = z;
    }

    public void setDpMargin(int i) {
        this.f678j.f25611G0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.f678j.f25611G0 = i;
    }

    public void setType(int i) {
        this.f676h = i;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setVisibility(8);
    }
}
