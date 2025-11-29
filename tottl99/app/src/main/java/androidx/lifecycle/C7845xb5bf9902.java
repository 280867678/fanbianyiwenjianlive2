package androidx.lifecycle;

import androidx.lifecycle.AbstractC0605e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.lifecycle.CompositeGeneratedAdaptersObserver */
/* loaded from: classes.dex */
public class C7845xb5bf9902 implements AbstractC0608f {

    /* renamed from: a */
    private final AbstractC0604d[] f3288a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7845xb5bf9902(AbstractC0604d[] abstractC0604dArr) {
        this.f3288a = abstractC0604dArr;
    }

    @Override // androidx.lifecycle.AbstractC0608f
    /* renamed from: c */
    public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
        C0616l c0616l = new C0616l();
        for (AbstractC0604d abstractC0604d : this.f3288a) {
            abstractC0604d.mo3577a(abstractC0610h, enumC0606a, false, c0616l);
        }
        for (AbstractC0604d abstractC0604d2 : this.f3288a) {
            abstractC0604d2.mo3577a(abstractC0610h, enumC0606a, true, c0616l);
        }
    }
}
