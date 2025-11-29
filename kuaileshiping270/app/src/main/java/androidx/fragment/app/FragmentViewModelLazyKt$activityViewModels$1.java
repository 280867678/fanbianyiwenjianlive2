package androidx.fragment.app;

import androidx.lifecycle.ViewModelStore;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class FragmentViewModelLazyKt$activityViewModels$1 extends AbstractC1943uw implements AbstractC1618lv<ViewModelStore> {
    public final /* synthetic */ Fragment $this_activityViewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentViewModelLazyKt$activityViewModels$1(Fragment fragment) {
        super(0);
        this.$this_activityViewModels = fragment;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.util.AbstractC1618lv
    public final ViewModelStore invoke() {
        FragmentActivity requireActivity = this.$this_activityViewModels.requireActivity();
        C1907tw.OooO0Oo(requireActivity, "requireActivity()");
        ViewModelStore viewModelStore = requireActivity.getViewModelStore();
        C1907tw.OooO0Oo(viewModelStore, "requireActivity().viewModelStore");
        return viewModelStore;
    }
}
