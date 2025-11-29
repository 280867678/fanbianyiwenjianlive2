package com.google.android.material.transformation;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.transformation.FabTransformationBehavior;
import java.util.HashMap;
import java.util.Map;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2570a;
import p063c.p120j.p121a.p168b.p170m.C2591h;
import p063c.p120j.p121a.p168b.p170m.C2593j;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i */
    private Map<View, Integer> f19829i;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: g0 */
    private void m9394g0(View view, boolean z) {
        int i;
        ViewParent parent = view.getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
        int childCount = coordinatorLayout.getChildCount();
        if (Build.VERSION.SDK_INT >= 16 && z) {
            this.f19829i = new HashMap(childCount);
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = coordinatorLayout.getChildAt(i2);
            boolean z2 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0425f) && (((CoordinatorLayout.C0425f) childAt.getLayoutParams()).m25802f() instanceof FabTransformationScrimBehavior);
            if (childAt != view && !z2) {
                if (!z) {
                    Map<View, Integer> map = this.f19829i;
                    if (map != null && map.containsKey(childAt)) {
                        i = this.f19829i.get(childAt).intValue();
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 16) {
                        this.f19829i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                    i = 4;
                }
                C1158w.m22552y0(childAt, i);
            }
        }
        if (z) {
            return;
        }
        this.f19829i = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.transformation.AbstractC5143x75b6e8af, com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: H */
    public boolean mo9396H(View view, View view2, boolean z, boolean z2) {
        m9394g0(view2, z);
        return super.mo9396H(view, view2, z, z2);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* renamed from: e0 */
    protected FabTransformationBehavior.C5149e mo9395e0(Context context, boolean z) {
        int i = z ? C2570a.f10875l : C2570a.f10874k;
        FabTransformationBehavior.C5149e c5149e = new FabTransformationBehavior.C5149e();
        c5149e.f19822a = C2591h.m17763d(context, i);
        c5149e.f19823b = new C2593j(17, 0.0f, 0.0f);
        return c5149e;
    }
}
