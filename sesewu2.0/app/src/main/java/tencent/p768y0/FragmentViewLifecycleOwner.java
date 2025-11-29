package tencent.p768y0;

import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleRegistry;
import tencent.p052b1.ViewModelStore;
import tencent.p052b1.ViewModelStoreOwner;
import tencent.p304j1.SavedStateRegistry;
import tencent.p304j1.SavedStateRegistryController;
import tencent.p304j1.SavedStateRegistryOwner;

/* renamed from: tencent.y0.v0 */
/* loaded from: classes.dex */
public class FragmentViewLifecycleOwner implements SavedStateRegistryOwner, ViewModelStoreOwner {

    /* renamed from: a */
    public final ViewModelStore f26133a;

    /* renamed from: b */
    public LifecycleRegistry f26134b = null;

    /* renamed from: c */
    public SavedStateRegistryController f26135c = null;

    public FragmentViewLifecycleOwner(Fragment mVar, ViewModelStore tVar) {
        this.f26133a = tVar;
    }

    /* renamed from: a */
    public void m841a(Lifecycle.EnumC0983a aVar) {
        LifecycleRegistry hVar = this.f26134b;
        hVar.m9809d("handleLifecycleEvent");
        hVar.m9806g(aVar.m9814a());
    }

    /* renamed from: b */
    public void m840b() {
        if (this.f26134b == null) {
            this.f26134b = new LifecycleRegistry(this);
            this.f26135c = new SavedStateRegistryController(this);
        }
    }

    @Override // tencent.p052b1.LifecycleOwner
    /* renamed from: e */
    public Lifecycle mo839e() {
        m840b();
        return this.f26134b;
    }

    @Override // tencent.p304j1.SavedStateRegistryOwner
    /* renamed from: h */
    public SavedStateRegistry mo838h() {
        m840b();
        return this.f26135c.f11151b;
    }

    @Override // tencent.p052b1.ViewModelStoreOwner
    /* renamed from: s */
    public ViewModelStore mo837s() {
        m840b();
        return this.f26133a;
    }
}
