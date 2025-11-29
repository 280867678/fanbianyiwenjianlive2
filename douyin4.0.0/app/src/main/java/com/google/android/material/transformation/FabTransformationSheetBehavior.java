package com.google.android.material.transformation;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.CallSuper;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.C4209R;
import com.google.android.material.p222a.MotionSpec;
import com.google.android.material.p222a.Positioning;
import com.google.android.material.transformation.FabTransformationBehavior;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: a */
    private Map<View, Integer> f24865a;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* renamed from: a */
    protected FabTransformationBehavior.C4363a mo16895a(Context context, boolean z) {
        int i;
        if (z) {
            i = C4209R.animator.mtrl_fab_transformation_sheet_expand_spec;
        } else {
            i = C4209R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        }
        FabTransformationBehavior.C4363a aVar = new FabTransformationBehavior.C4363a();
        aVar.f24854a = MotionSpec.m18097a(context, i);
        aVar.f24855b = new Positioning(17, 0.0f, 0.0f);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    @CallSuper
    /* renamed from: a */
    public boolean mo16894a(View view, View view2, boolean z, boolean z2) {
        m16893a(view2, z);
        return super.mo16894a(view, view2, z, z2);
    }

    /* renamed from: a */
    private void m16893a(View view, boolean z) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (Build.VERSION.SDK_INT >= 16 && z) {
                this.f24865a = new HashMap(childCount);
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                boolean z2 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0437c) && (((CoordinatorLayout.C0437c) childAt.getLayoutParams()).m40373b() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z2) {
                    if (!z) {
                        Map<View, Integer> map = this.f24865a;
                        if (map != null && map.containsKey(childAt)) {
                            ViewCompat.m38990e(childAt, this.f24865a.get(childAt).intValue());
                        }
                    } else {
                        if (Build.VERSION.SDK_INT >= 16) {
                            this.f24865a.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        }
                        ViewCompat.m38990e(childAt, 4);
                    }
                }
            }
            if (!z) {
                this.f24865a = null;
            }
        }
    }
}
