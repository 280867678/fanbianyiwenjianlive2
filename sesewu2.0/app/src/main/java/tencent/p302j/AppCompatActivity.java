package tencent.p302j;

import android.os.Bundle;
import tencent.p304j1.SavedStateRegistry;

/* renamed from: tencent.j.d */
/* loaded from: classes.dex */
public class AppCompatActivity implements SavedStateRegistry.AbstractC2532b {
    public final /* synthetic */ ActivityC2501f this$0;

    public AppCompatActivity(ActivityC2501f fVar) {
        this.this$0 = fVar;
    }

    @Override // tencent.p304j1.SavedStateRegistry.AbstractC2532b
    public Bundle saveState() {
        Bundle bundle = new Bundle();
        this.this$0.m8057u().mo8013p(bundle);
        return bundle;
    }
}
