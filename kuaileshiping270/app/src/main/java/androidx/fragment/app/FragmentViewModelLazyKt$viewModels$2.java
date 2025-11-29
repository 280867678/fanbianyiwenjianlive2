package androidx.fragment.app;

import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class FragmentViewModelLazyKt$viewModels$2 extends AbstractC1943uw implements AbstractC1618lv<ViewModelStore> {
    public final /* synthetic */ AbstractC1618lv $ownerProducer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentViewModelLazyKt$viewModels$2(AbstractC1618lv lvVar) {
        super(0);
        this.$ownerProducer = lvVar;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.util.AbstractC1618lv
    public final ViewModelStore invoke() {
        ViewModelStore viewModelStore = ((ViewModelStoreOwner) this.$ownerProducer.invoke()).getViewModelStore();
        C1907tw.OooO0Oo(viewModelStore, "ownerProducer().viewModelStore");
        return viewModelStore;
    }
}
