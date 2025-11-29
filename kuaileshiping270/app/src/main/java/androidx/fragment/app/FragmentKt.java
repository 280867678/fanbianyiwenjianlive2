package androidx.fragment.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;

/* loaded from: classes3.dex */
public final class FragmentKt {
    public static final void clearFragmentResult(Fragment fragment, String str) {
        C1907tw.OooO0o0(fragment, "$this$clearFragmentResult");
        C1907tw.OooO0o0(str, "requestKey");
        fragment.getParentFragmentManager().clearFragmentResult(str);
    }

    public static final void clearFragmentResultListener(Fragment fragment, String str) {
        C1907tw.OooO0o0(fragment, "$this$clearFragmentResultListener");
        C1907tw.OooO0o0(str, "requestKey");
        fragment.getParentFragmentManager().clearFragmentResultListener(str);
    }

    public static final void setFragmentResult(Fragment fragment, String str, Bundle bundle) {
        C1907tw.OooO0o0(fragment, "$this$setFragmentResult");
        C1907tw.OooO0o0(str, "requestKey");
        C1907tw.OooO0o0(bundle, "result");
        fragment.getParentFragmentManager().setFragmentResult(str, bundle);
    }

    public static final void setFragmentResultListener(Fragment fragment, String str, final AbstractC1227aw<? super String, ? super Bundle, C2122zs> awVar) {
        C1907tw.OooO0o0(fragment, "$this$setFragmentResultListener");
        C1907tw.OooO0o0(str, "requestKey");
        C1907tw.OooO0o0(awVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        fragment.getParentFragmentManager().setFragmentResultListener(str, fragment, new FragmentResultListener() { // from class: androidx.fragment.app.FragmentKt$sam$androidx_fragment_app_FragmentResultListener$0
            @Override // androidx.fragment.app.FragmentResultListener
            public final /* synthetic */ void onFragmentResult(@NonNull String str2, @NonNull Bundle bundle) {
                C1907tw.OooO0o0(str2, "p0");
                C1907tw.OooO0o0(bundle, "p1");
                C1907tw.OooO0Oo(AbstractC1227aw.this.invoke(str2, bundle), "invoke(...)");
            }
        });
    }
}
