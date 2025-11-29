package tencent.p768y0;

import android.os.Bundle;
import android.os.Parcelable;
import tencent.p052b1.Lifecycle;
import tencent.p304j1.SavedStateRegistry;

/* renamed from: tencent.y0.n */
/* loaded from: classes.dex */
public class FragmentActivity implements SavedStateRegistry.AbstractC2532b {
    public final /* synthetic */ ActivityC6903p this$0;

    public FragmentActivity(ActivityC6903p pVar) {
        this.this$0 = pVar;
    }

    @Override // tencent.p304j1.SavedStateRegistry.AbstractC2532b
    public Bundle saveState() {
        Bundle bundle = new Bundle();
        do {
        } while (ActivityC6903p.m891q(this.this$0.m892p(), Lifecycle.EnumC0984b.CREATED));
        this.this$0.f26071i.m9808e(Lifecycle.EnumC0983a.ON_STOP);
        Parcelable c0 = this.this$0.f26070h.f26136a.f26167d.m1060c0();
        if (c0 != null) {
            bundle.putParcelable("android:support:fragments", c0);
        }
        return bundle;
    }
}
