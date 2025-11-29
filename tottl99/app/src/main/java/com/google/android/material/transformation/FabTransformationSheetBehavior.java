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
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2528a;
import p063c.p118i.p119a.p166b.p168m.C2549h;
import p063c.p118i.p119a.p166b.p168m.C2551j;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i */
    private Map<View, Integer> f19643i;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: g0 */
    private void m22618g0(View view, boolean z) {
        int i;
        ViewParent parent = view.getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
        int childCount = coordinatorLayout.getChildCount();
        if (Build.VERSION.SDK_INT >= 16 && z) {
            this.f19643i = new HashMap(childCount);
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = coordinatorLayout.getChildAt(i2);
            boolean z2 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0414f) && (((CoordinatorLayout.C0414f) childAt.getLayoutParams()).mo2581f() instanceof FabTransformationScrimBehavior);
            if (childAt != view && !z2) {
                if (!z) {
                    Map<View, Integer> map = this.f19643i;
                    if (map != null && map.containsKey(childAt)) {
                        i = this.f19643i.get(childAt).intValue();
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 16) {
                        this.f19643i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                    i = 4;
                }
                C1132w.m6341y0(childAt, i);
            }
        }
        if (z) {
            return;
        }
        this.f19643i = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.transformation.AbstractC7858x75b6e8af, com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: H */
    public boolean mo18387H(View view, View view2, boolean z, boolean z2) {
        m22618g0(view2, z);
        return super.mo18387H(view, view2, z, z2);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* renamed from: e0 */
    protected FabTransformationBehavior.C5051e mo18391e0(Context context, boolean z) {
        int i = z ? C2528a.f10841l : C2528a.f10840k;
        FabTransformationBehavior.C5051e c5051e = new FabTransformationBehavior.C5051e();
        c5051e.f19636a = C2549h.m12657d(context, i);
        c5051e.f19637b = new C2551j(17, 0.0f, 0.0f);
        return c5051e;
    }
}
