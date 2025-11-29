package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class ActivityResultCallerKt {
    public static final <I, O> ActivityResultLauncher<C2122zs> registerForActivityResult(ActivityResultCaller activityResultCaller, ActivityResultContract<I, O> activityResultContract, I i, ActivityResultRegistry activityResultRegistry, final AbstractC2015wv<? super O, C2122zs> wvVar) {
        C1907tw.OooO0o0(activityResultCaller, "$this$registerForActivityResult");
        C1907tw.OooO0o0(activityResultContract, "contract");
        C1907tw.OooO0o0(activityResultRegistry, "registry");
        C1907tw.OooO0o0(wvVar, "callback");
        ActivityResultLauncher<I> registerForActivityResult = activityResultCaller.registerForActivityResult(activityResultContract, activityResultRegistry, new ActivityResultCallback<O>() { // from class: androidx.activity.result.ActivityResultCallerKt$registerForActivityResult$resultLauncher$1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(O o) {
                AbstractC2015wv.this.invoke(o);
            }
        });
        C1907tw.OooO0Oo(registerForActivityResult, "registerForActivityResul…egistry) { callback(it) }");
        return new ActivityResultCallerLauncher(registerForActivityResult, activityResultContract, i);
    }

    public static final <I, O> ActivityResultLauncher<C2122zs> registerForActivityResult(ActivityResultCaller activityResultCaller, ActivityResultContract<I, O> activityResultContract, I i, final AbstractC2015wv<? super O, C2122zs> wvVar) {
        C1907tw.OooO0o0(activityResultCaller, "$this$registerForActivityResult");
        C1907tw.OooO0o0(activityResultContract, "contract");
        C1907tw.OooO0o0(wvVar, "callback");
        ActivityResultLauncher<I> registerForActivityResult = activityResultCaller.registerForActivityResult(activityResultContract, new ActivityResultCallback<O>() { // from class: androidx.activity.result.ActivityResultCallerKt$registerForActivityResult$resultLauncher$2
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(O o) {
                AbstractC2015wv.this.invoke(o);
            }
        });
        C1907tw.OooO0Oo(registerForActivityResult, "registerForActivityResul…ontract) { callback(it) }");
        return new ActivityResultCallerLauncher(registerForActivityResult, activityResultContract, i);
    }
}
