package androidx.lifecycle;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1656mx;
import com.google.android.exoplayer2.util.C1548jv;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class ViewModelLazy<VM extends ViewModel> implements AbstractC1615ls<VM> {
    public VM cached;
    public final AbstractC1618lv<ViewModelProvider.Factory> factoryProducer;
    public final AbstractC1618lv<ViewModelStore> storeProducer;
    public final AbstractC1656mx<VM> viewModelClass;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewModelLazy(AbstractC1656mx<VM> mxVar, AbstractC1618lv<? extends ViewModelStore> lvVar, AbstractC1618lv<? extends ViewModelProvider.Factory> lvVar2) {
        C1907tw.OooO0o0(mxVar, "viewModelClass");
        C1907tw.OooO0o0(lvVar, "storeProducer");
        C1907tw.OooO0o0(lvVar2, "factoryProducer");
        this.viewModelClass = mxVar;
        this.storeProducer = lvVar;
        this.factoryProducer = lvVar2;
    }

    public boolean isInitialized() {
        return this.cached != null;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1615ls
    public VM getValue() {
        VM vm = this.cached;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) new ViewModelProvider(this.storeProducer.invoke(), this.factoryProducer.invoke()).get(C1548jv.OooO00o(this.viewModelClass));
        this.cached = vm2;
        C1907tw.OooO0Oo(vm2, "ViewModelProvider(store,…ed = it\n                }");
        return vm2;
    }
}
