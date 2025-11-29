package androidx.activity.result;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.contract.ActivityResultContract;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class ActivityResultCallerLauncher$resultContract$2 extends AbstractC1943uw implements AbstractC1618lv<C00261> {
    public final /* synthetic */ ActivityResultCallerLauncher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityResultCallerLauncher$resultContract$2(ActivityResultCallerLauncher activityResultCallerLauncher) {
        super(0);
        this.this$0 = activityResultCallerLauncher;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1] */
    @Override // com.google.android.exoplayer2.util.AbstractC1618lv
    public final C00261 invoke() {
        return new ActivityResultContract<C2122zs, O>() { // from class: androidx.activity.result.ActivityResultCallerLauncher$resultContract$2.1
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, O] */
            @Override // androidx.activity.result.contract.ActivityResultContract
            public O parseResult(int i, Intent intent) {
                return ActivityResultCallerLauncher$resultContract$2.this.this$0.getCallerContract().parseResult(i, intent);
            }

            public Intent createIntent(Context context, C2122zs zsVar) {
                C1907tw.OooO0o0(context, "context");
                Intent createIntent = ActivityResultCallerLauncher$resultContract$2.this.this$0.getCallerContract().createIntent(context, ActivityResultCallerLauncher$resultContract$2.this.this$0.getInput());
                C1907tw.OooO0Oo(createIntent, "callerContract.createIntent(context, input)");
                return createIntent;
            }
        };
    }
}
