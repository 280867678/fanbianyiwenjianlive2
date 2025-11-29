package com.smartcity.commonbase.widget.pagestatus.p330a;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.smartcity.commonbase.widget.pagestatus.LayoutParams;

/* renamed from: com.smartcity.commonbase.widget.pagestatus.a.a */
/* loaded from: classes2.dex */
public class ConstraintLayoutViewStatusImp extends ViewGroupViewStatusImp {
    @Override // com.smartcity.commonbase.widget.pagestatus.p330a.ViewGroupViewStatusImp, com.smartcity.commonbase.widget.pagestatus.p330a.ViewStatusInterface
    /* renamed from: a */
    public void mo4929a(View view, View view2, LayoutParams dVar) {
        super.mo4929a(view, view2, dVar);
    }

    @Override // com.smartcity.commonbase.widget.pagestatus.p330a.ViewGroupViewStatusImp
    /* renamed from: a */
    protected void mo4935a(ViewGroup.LayoutParams layoutParams) {
        int i;
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, 0);
        ConstraintLayout constraintLayout = (ConstraintLayout) this.f34282b.getParent();
        for (int i2 = 0; i2 < constraintLayout.getChildCount(); i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            if (childAt.getId() == -1) {
                childAt.setId(View.generateViewId());
            }
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f34282b.getLayoutParams();
        ConstraintSet cVar = new ConstraintSet();
        cVar.m40548b(constraintLayout);
        if (layoutParams2.leftMargin == layoutParams2.rightMargin && layoutParams2.f3573v == -1 && layoutParams2.f3574w == -1 && layoutParams2.f3576y == -1 && layoutParams2.f3575x == -1) {
            layoutParams2.f3573v = 0;
            layoutParams2.f3576y = 0;
            layoutParams2.leftMargin = 0;
            layoutParams2.f3576y = 0;
        }
        if (layoutParams2.topMargin == layoutParams2.bottomMargin && layoutParams2.f3577z == -1 && layoutParams2.f3511A == -1 && layoutParams2.f3513C == -1 && layoutParams2.f3512B == -1) {
            layoutParams2.f3577z = 0;
            layoutParams2.f3513C = 0;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
        }
        if (layoutParams2.f3573v == -1 && layoutParams2.f3519I == -1) {
            i = 0;
        } else {
            cVar.m40589a(this.f34281a.getId(), 6, layoutParams2.f3573v != -1 ? layoutParams2.f3573v : layoutParams2.f3519I, 6, layoutParams2.leftMargin);
            i = 1;
        }
        if (!(layoutParams2.f3576y == -1 && layoutParams2.f3521K == -1)) {
            cVar.m40589a(this.f34281a.getId(), 7, layoutParams2.f3576y != -1 ? layoutParams2.f3576y : layoutParams2.f3521K, 7, layoutParams2.rightMargin);
            i++;
        }
        if (layoutParams2.f3577z != -1) {
            cVar.m40589a(this.f34281a.getId(), 3, layoutParams2.f3577z, 3, layoutParams2.topMargin);
            i++;
        }
        if (layoutParams2.f3513C != -1) {
            cVar.m40589a(this.f34281a.getId(), 4, layoutParams2.f3513C, 4, layoutParams2.bottomMargin);
            i++;
        }
        if (!(layoutParams2.f3574w == -1 && layoutParams2.f3518H == -1)) {
            cVar.m40589a(this.f34281a.getId(), 1, layoutParams2.f3576y != -1 ? layoutParams2.f3576y : layoutParams2.f3518H, 2, layoutParams2.leftMargin);
            i++;
        }
        if (!(layoutParams2.f3575x == -1 || layoutParams2.f3520J == -1)) {
            cVar.m40589a(this.f34281a.getId(), 2, layoutParams2.f3575x != -1 ? layoutParams2.f3575x : layoutParams2.f3520J, 1, layoutParams2.rightMargin);
            i++;
        }
        if (layoutParams2.f3511A != -1) {
            cVar.m40589a(this.f34281a.getId(), 3, layoutParams2.f3511A, 4, layoutParams2.topMargin);
            i++;
        }
        if (layoutParams2.f3512B != -1) {
            cVar.m40589a(this.f34281a.getId(), 4, layoutParams2.f3512B, 3, layoutParams2.bottomMargin);
            i++;
        }
        if (i < 3) {
            cVar.m40589a(this.f34281a.getId(), 3, 0, 3, 0);
            cVar.m40589a(this.f34281a.getId(), 4, 0, 4, 0);
            cVar.m40589a(this.f34281a.getId(), 6, 0, 6, 0);
            cVar.m40589a(this.f34281a.getId(), 7, 0, 7, 0);
        }
        if (layoutParams.width == -1 && layoutParams.height == -1 && i >= 4) {
            cVar.m40503j(this.f34281a.getId(), 0);
            cVar.m40506i(this.f34281a.getId(), 0);
        }
        cVar.m40534c(constraintLayout);
    }
}
