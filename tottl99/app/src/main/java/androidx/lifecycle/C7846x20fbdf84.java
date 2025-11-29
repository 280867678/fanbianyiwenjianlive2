package androidx.lifecycle;

import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.C0600b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.lifecycle.ReflectiveGenericLifecycleObserver */
/* loaded from: classes.dex */
public class C7846x20fbdf84 implements AbstractC0608f {

    /* renamed from: a */
    private final Object f3310a;

    /* renamed from: b */
    private final C0600b.C0601a f3311b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7846x20fbdf84(Object obj) {
        this.f3310a = obj;
        this.f3311b = C0600b.f3318a.mo3565c(obj.getClass());
    }

    @Override // androidx.lifecycle.AbstractC0608f
    /* renamed from: c */
    public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
        this.f3311b.mo3567a(abstractC0610h, enumC0606a, this.f3310a);
    }
}
