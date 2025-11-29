package tencent.p187f8;

import android.view.View;
import com.qq.ssw6.R;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;

/* compiled from: MaterialCalendar.java */
/* renamed from: tencent.f8.i */
/* loaded from: classes.dex */
public class C1916i extends AccessibilityDelegateCompat {
    public final /* synthetic */ MaterialCalendar this$0;

    public C1916i(MaterialCalendar gVar) {
        this.this$0 = gVar;
    }

    @Override // tencent.p458o0.AccessibilityDelegateCompat
    /* renamed from: d */
    public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
        String str;
        this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
        if (this.this$0.f9083o0.getVisibility() == 0) {
            str = this.this$0.m931U(R.string.mtrl_picker_toggle_to_year_selection);
        } else {
            str = this.this$0.m931U(R.string.mtrl_picker_toggle_to_day_selection);
        }
        bVar.f16854a.setHintText(str);
    }
}
