package androidx.fragment.app;

import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1656mx;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class FragmentViewModelLazyKt {
    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> AbstractC1615ls<VM> activityViewModels(Fragment fragment, AbstractC1618lv<? extends ViewModelProvider.Factory> lvVar) {
        C1907tw.OooO0o0(fragment, "$this$activityViewModels");
        C1907tw.OooO(4, "VM");
        throw null;
    }

    public static /* synthetic */ AbstractC1615ls activityViewModels$default(Fragment fragment, AbstractC1618lv lvVar, int i, Object obj) {
        int i2 = i & 1;
        C1907tw.OooO0o0(fragment, "$this$activityViewModels");
        C1907tw.OooO(4, "VM");
        throw null;
    }

    @MainThread
    public static final <VM extends ViewModel> AbstractC1615ls<VM> createViewModelLazy(Fragment fragment, AbstractC1656mx<VM> mxVar, AbstractC1618lv<? extends ViewModelStore> lvVar, AbstractC1618lv<? extends ViewModelProvider.Factory> lvVar2) {
        C1907tw.OooO0o0(fragment, "$this$createViewModelLazy");
        C1907tw.OooO0o0(mxVar, "viewModelClass");
        C1907tw.OooO0o0(lvVar, "storeProducer");
        if (lvVar2 == null) {
            lvVar2 = new FragmentViewModelLazyKt$createViewModelLazy$factoryPromise$1(fragment);
        }
        return new ViewModelLazy(mxVar, lvVar, lvVar2);
    }

    public static /* synthetic */ AbstractC1615ls createViewModelLazy$default(Fragment fragment, AbstractC1656mx mxVar, AbstractC1618lv lvVar, AbstractC1618lv lvVar2, int i, Object obj) {
        if ((i & 4) != 0) {
            lvVar2 = null;
        }
        return createViewModelLazy(fragment, mxVar, lvVar, lvVar2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> AbstractC1615ls<VM> viewModels(Fragment fragment, AbstractC1618lv<? extends ViewModelStoreOwner> lvVar, AbstractC1618lv<? extends ViewModelProvider.Factory> lvVar2) {
        C1907tw.OooO0o0(fragment, "$this$viewModels");
        C1907tw.OooO0o0(lvVar, "ownerProducer");
        C1907tw.OooO(4, "VM");
        throw null;
    }

    public static /* synthetic */ AbstractC1615ls viewModels$default(Fragment fragment, AbstractC1618lv lvVar, AbstractC1618lv lvVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            lvVar = new FragmentViewModelLazyKt$viewModels$1(fragment);
        }
        int i2 = i & 2;
        C1907tw.OooO0o0(fragment, "$this$viewModels");
        C1907tw.OooO0o0(lvVar, "ownerProducer");
        C1907tw.OooO(4, "VM");
        throw null;
    }
}
