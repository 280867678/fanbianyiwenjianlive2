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
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2546a;
import p063c.p118i.p119a.p166b.p168m.C2567h;
import p063c.p118i.p119a.p166b.p168m.C2569j;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i */
    private Map<View, Integer> f19656i;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: g0 */
    private void m8484g0(View view, boolean z) {
        int i;
        ViewParent parent = view.getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
        int childCount = coordinatorLayout.getChildCount();
        if (Build.VERSION.SDK_INT >= 16 && z) {
            this.f19656i = new HashMap(childCount);
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = coordinatorLayout.getChildAt(i2);
            boolean z2 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0425f) && (((CoordinatorLayout.C0425f) childAt.getLayoutParams()).m24767f() instanceof FabTransformationScrimBehavior);
            if (childAt != view && !z2) {
                if (!z) {
                    Map<View, Integer> map = this.f19656i;
                    if (map != null && map.containsKey(childAt)) {
                        i = this.f19656i.get(childAt).intValue();
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 16) {
                        this.f19656i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                    i = 4;
                }
                C1150w.m21507y0(childAt, i);
            }
        }
        if (z) {
            return;
        }
        this.f19656i = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.transformation.AbstractC5070x75b6e8af, com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: H */
    public boolean mo8486H(View view, View view2, boolean z, boolean z2) {
        m8484g0(view2, z);
        return super.mo8486H(view, view2, z, z2);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* renamed from: e0 */
    protected FabTransformationBehavior.C5076e mo8485e0(Context context, boolean z) {
        int i = z ? C2546a.f10847l : C2546a.f10846k;
        FabTransformationBehavior.C5076e c5076e = new FabTransformationBehavior.C5076e();
        c5076e.f19649a = C2567h.m16756d(context, i);
        c5076e.f19650b = new C2569j(17, 0.0f, 0.0f);
        return c5076e;
    }
}
