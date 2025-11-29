package androidx.activity;

import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes7.dex */
public final class ActivityViewModelLazyKt {
    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> AbstractC1615ls<VM> viewModels(ComponentActivity componentActivity, AbstractC1618lv<? extends ViewModelProvider.Factory> lvVar) {
        C1907tw.OooO0o0(componentActivity, "$this$viewModels");
        if (lvVar == null) {
            new ActivityViewModelLazyKt$viewModels$factoryPromise$1(componentActivity);
        }
        C1907tw.OooO(4, "VM");
        throw null;
    }

    public static /* synthetic */ AbstractC1615ls viewModels$default(ComponentActivity componentActivity, AbstractC1618lv lvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            lvVar = null;
        }
        C1907tw.OooO0o0(componentActivity, "$this$viewModels");
        if (lvVar == null) {
            new ActivityViewModelLazyKt$viewModels$factoryPromise$1(componentActivity);
        }
        C1907tw.OooO(4, "VM");
        throw null;
    }
}
