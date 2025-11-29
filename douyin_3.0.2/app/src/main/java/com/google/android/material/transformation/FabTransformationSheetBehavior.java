package com.google.android.material.transformation;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.CallSuper;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3846R;
import com.google.android.material.p202a.MotionSpec;
import com.google.android.material.p202a.Positioning;
import com.google.android.material.transformation.FabTransformationBehavior;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: a */
    private Map<View, Integer> f22839a;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* renamed from: a */
    protected FabTransformationBehavior.C4000a mo14310a(Context context, boolean z) {
        int i;
        if (z) {
            i = C3846R.animator.mtrl_fab_transformation_sheet_expand_spec;
        } else {
            i = C3846R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        }
        FabTransformationBehavior.C4000a aVar = new FabTransformationBehavior.C4000a();
        aVar.f22828a = MotionSpec.m15512a(context, i);
        aVar.f22829b = new Positioning(17, 0.0f, 0.0f);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    @CallSuper
    /* renamed from: a */
    public boolean mo14309a(View view, View view2, boolean z, boolean z2) {
        m14308a(view2, z);
        return super.mo14309a(view, view2, z, z2);
    }

    /* renamed from: a */
    private void m14308a(View view, boolean z) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (Build.VERSION.SDK_INT >= 16 && z) {
                this.f22839a = new HashMap(childCount);
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                boolean z2 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0324c) && (((CoordinatorLayout.C0324c) childAt.getLayoutParams()).m36538b() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z2) {
                    if (!z) {
                        Map<View, Integer> map = this.f22839a;
                        if (map != null && map.containsKey(childAt)) {
                            ViewCompat.m35228e(childAt, this.f22839a.get(childAt).intValue());
                        }
                    } else {
                        if (Build.VERSION.SDK_INT >= 16) {
                            this.f22839a.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        }
                        ViewCompat.m35228e(childAt, 4);
                    }
                }
            }
            if (!z) {
                this.f22839a = null;
            }
        }
    }
}
