package android.support.design.transformation;

import android.content.Context;
import android.os.Build;
import android.support.design.C0101a;
import android.support.design.p015a.MotionSpec;
import android.support.design.p015a.Positioning;
import android.support.design.transformation.FabTransformationBehavior;
import android.support.design.widget.CoordinatorLayout;
import android.support.p025v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: a */
    private Map<View, Integer> f1040a;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.transformation.FabTransformationBehavior
    /* renamed from: a */
    protected FabTransformationBehavior.C0138a mo25438a(Context context, boolean z) {
        int i;
        if (z) {
            i = C0101a.C0102a.mtrl_fab_transformation_sheet_expand_spec;
        } else {
            i = C0101a.C0102a.mtrl_fab_transformation_sheet_collapse_spec;
        }
        FabTransformationBehavior.C0138a aVar = new FabTransformationBehavior.C0138a();
        aVar.f1033a = MotionSpec.m25639a(context, i);
        aVar.f1034b = new Positioning(17, 0.0f, 0.0f);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.design.transformation.ExpandableTransformationBehavior, android.support.design.transformation.ExpandableBehavior
    /* renamed from: a */
    public boolean mo25437a(View view, View view2, boolean z, boolean z2) {
        m25436a(view2, z);
        return super.mo25437a(view, view2, z, z2);
    }

    /* renamed from: a */
    private void m25436a(View view, boolean z) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (Build.VERSION.SDK_INT >= 16 && z) {
                this.f1040a = new HashMap(childCount);
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                boolean z2 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0179e) && (((CoordinatorLayout.C0179e) childAt.getLayoutParams()).m25241b() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z2) {
                    if (!z) {
                        Map<View, Integer> map = this.f1040a;
                        if (map != null && map.containsKey(childAt)) {
                            ViewCompat.m23676c(childAt, this.f1040a.get(childAt).intValue());
                        }
                    } else {
                        if (Build.VERSION.SDK_INT >= 16) {
                            this.f1040a.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        }
                        ViewCompat.m23676c(childAt, 4);
                    }
                }
            }
            if (!z) {
                this.f1040a = null;
            }
        }
    }
}
