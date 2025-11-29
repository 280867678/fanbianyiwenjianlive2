package androidx.activity;

import androidx.lifecycle.ViewModelStore;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes7.dex */
public final class ActivityViewModelLazyKt$viewModels$1 extends AbstractC1943uw implements AbstractC1618lv<ViewModelStore> {
    public final /* synthetic */ ComponentActivity $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityViewModelLazyKt$viewModels$1(ComponentActivity componentActivity) {
        super(0);
        this.$this_viewModels = componentActivity;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.util.AbstractC1618lv
    public final ViewModelStore invoke() {
        ViewModelStore viewModelStore = this.$this_viewModels.getViewModelStore();
        C1907tw.OooO0Oo(viewModelStore, "viewModelStore");
        return viewModelStore;
    }
}
