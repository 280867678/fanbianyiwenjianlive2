package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

import com.qq.ssw6.R;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p682v7.MotionSpec;
import tencent.p682v7.Positioning;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i */
    public Map<View, Integer> f2617i;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: C */
    public boolean mo11636C(View view, View view2, boolean z, boolean z2) {
        ViewParent parent = view2.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                this.f2617i = new HashMap(childCount);
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                boolean z3 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0111f) && (((CoordinatorLayout.C0111f) childAt.getLayoutParams()).f819a instanceof FabTransformationScrimBehavior);
                if (childAt != view2 && !z3) {
                    if (!z) {
                        Map<View, Integer> map = this.f2617i;
                        if (map != null && map.containsKey(childAt)) {
                            int intValue = this.f2617i.get(childAt).intValue();
                            AtomicInteger atomicInteger = ViewCompat.f15283a;
                            childAt.setImportantForAccessibility(intValue);
                        }
                    } else {
                        this.f2617i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                        childAt.setImportantForAccessibility(4);
                    }
                }
            }
            if (!z) {
                this.f2617i = null;
            }
        }
        super.mo11636C(view, view2, z, z2);
        return true;
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* renamed from: N */
    public FabTransformationBehavior.C0453b mo11635N(Context context, boolean z) {
        int i = z ? R.animator.mtrl_fab_transformation_sheet_expand_spec : R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        FabTransformationBehavior.C0453b bVar = new FabTransformationBehavior.C0453b();
        bVar.f2611a = MotionSpec.m2301b(context, i);
        bVar.f2612b = new Positioning(17, 0.0f, 0.0f);
        return bVar;
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
