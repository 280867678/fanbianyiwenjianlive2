package tencent.p776y8;

import android.view.View;
import com.google.android.material.timepicker.ClockFaceView;
import com.qq.ssw6.R;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;

/* compiled from: ClockFaceView.java */
/* renamed from: tencent.y8.b */
/* loaded from: classes.dex */
public class C6975b extends AccessibilityDelegateCompat {
    public final /* synthetic */ ClockFaceView this$0;

    public C6975b(ClockFaceView clockFaceView) {
        this.this$0 = clockFaceView;
    }

    @Override // tencent.p458o0.AccessibilityDelegateCompat
    /* renamed from: d */
    public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
        this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
        int intValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (intValue > 0) {
            bVar.f16854a.setTraversalAfter(this.this$0.f2573x.get(intValue - 1));
        }
        bVar.m5040t(AccessibilityNodeInfoCompat.C4259c.m5035a(0, 1, intValue, 1, false, view.isSelected()));
    }
}
