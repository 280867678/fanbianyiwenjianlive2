package androidx.lifecycle;

import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.C0613b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.lifecycle.ReflectiveGenericLifecycleObserver */
/* loaded from: classes.dex */
public class C0609x20fbdf84 implements AbstractC0621f {

    /* renamed from: a */
    private final Object f3311a;

    /* renamed from: b */
    private final C0613b.C0614a f3312b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0609x20fbdf84(Object obj) {
        this.f3311a = obj;
        this.f3312b = C0613b.f3319a.m23975c(obj.getClass());
    }

    @Override // androidx.lifecycle.AbstractC0621f
    /* renamed from: c */
    public void mo22826c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
        this.f3312b.m23972a(abstractC0623h, enumC0619a, this.f3311a);
    }
}
