package com.smartcity.commonbase.widget.pagestatus.p301a;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.smartcity.commonbase.widget.pagestatus.LayoutParams;

/* renamed from: com.smartcity.commonbase.widget.pagestatus.a.a */
/* loaded from: classes2.dex */
public class ConstraintLayoutViewStatusImp extends ViewGroupViewStatusImp {
    @Override // com.smartcity.commonbase.widget.pagestatus.p301a.ViewGroupViewStatusImp, com.smartcity.commonbase.widget.pagestatus.p301a.ViewStatusInterface
    /* renamed from: a */
    public void mo5013a(View view, View view2, LayoutParams dVar) {
        super.mo5013a(view, view2, dVar);
    }

    @Override // com.smartcity.commonbase.widget.pagestatus.p301a.ViewGroupViewStatusImp
    /* renamed from: a */
    protected void mo5019a(ViewGroup.LayoutParams layoutParams) {
        int i;
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, 0);
        ConstraintLayout constraintLayout = (ConstraintLayout) this.f30649b.getParent();
        for (int i2 = 0; i2 < constraintLayout.getChildCount(); i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            if (childAt.getId() == -1) {
                childAt.setId(View.generateViewId());
            }
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f30649b.getLayoutParams();
        ConstraintSet aVar = new ConstraintSet();
        aVar.m36673a(constraintLayout);
        if (layoutParams2.leftMargin == layoutParams2.rightMargin && layoutParams2.f2421v == -1 && layoutParams2.f2422w == -1 && layoutParams2.f2424y == -1 && layoutParams2.f2423x == -1) {
            layoutParams2.f2421v = 0;
            layoutParams2.f2424y = 0;
            layoutParams2.leftMargin = 0;
            layoutParams2.f2424y = 0;
        }
        if (layoutParams2.topMargin == layoutParams2.bottomMargin && layoutParams2.f2425z == -1 && layoutParams2.f2361A == -1 && layoutParams2.f2363C == -1 && layoutParams2.f2362B == -1) {
            layoutParams2.f2425z = 0;
            layoutParams2.f2363C = 0;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
        }
        if (layoutParams2.f2421v == -1 && layoutParams2.f2369I == -1) {
            i = 0;
        } else {
            aVar.m36684a(this.f30648a.getId(), 6, layoutParams2.f2421v != -1 ? layoutParams2.f2421v : layoutParams2.f2369I, 6, layoutParams2.leftMargin);
            i = 1;
        }
        if (!(layoutParams2.f2424y == -1 && layoutParams2.f2371K == -1)) {
            aVar.m36684a(this.f30648a.getId(), 7, layoutParams2.f2424y != -1 ? layoutParams2.f2424y : layoutParams2.f2371K, 7, layoutParams2.rightMargin);
            i++;
        }
        if (layoutParams2.f2425z != -1) {
            aVar.m36684a(this.f30648a.getId(), 3, layoutParams2.f2425z, 3, layoutParams2.topMargin);
            i++;
        }
        if (layoutParams2.f2363C != -1) {
            aVar.m36684a(this.f30648a.getId(), 4, layoutParams2.f2363C, 4, layoutParams2.bottomMargin);
            i++;
        }
        if (!(layoutParams2.f2422w == -1 && layoutParams2.f2368H == -1)) {
            aVar.m36684a(this.f30648a.getId(), 1, layoutParams2.f2424y != -1 ? layoutParams2.f2424y : layoutParams2.f2368H, 2, layoutParams2.leftMargin);
            i++;
        }
        if (!(layoutParams2.f2423x == -1 || layoutParams2.f2370J == -1)) {
            aVar.m36684a(this.f30648a.getId(), 2, layoutParams2.f2423x != -1 ? layoutParams2.f2423x : layoutParams2.f2370J, 1, layoutParams2.rightMargin);
            i++;
        }
        if (layoutParams2.f2361A != -1) {
            aVar.m36684a(this.f30648a.getId(), 3, layoutParams2.f2361A, 4, layoutParams2.topMargin);
            i++;
        }
        if (layoutParams2.f2362B != -1) {
            aVar.m36684a(this.f30648a.getId(), 4, layoutParams2.f2362B, 3, layoutParams2.bottomMargin);
            i++;
        }
        if (i < 3) {
            aVar.m36684a(this.f30648a.getId(), 3, 0, 3, 0);
            aVar.m36684a(this.f30648a.getId(), 4, 0, 4, 0);
            aVar.m36684a(this.f30648a.getId(), 6, 0, 6, 0);
            aVar.m36684a(this.f30648a.getId(), 7, 0, 7, 0);
        }
        if (layoutParams.width == -1 && layoutParams.height == -1 && i >= 4) {
            aVar.m36639g(this.f30648a.getId(), 0);
            aVar.m36642f(this.f30648a.getId(), 0);
        }
        aVar.m36661b(constraintLayout);
    }
}
