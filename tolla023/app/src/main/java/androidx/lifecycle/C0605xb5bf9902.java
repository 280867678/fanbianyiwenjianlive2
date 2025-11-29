package androidx.lifecycle;

import androidx.lifecycle.AbstractC0618e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.lifecycle.CompositeGeneratedAdaptersObserver */
/* loaded from: classes.dex */
public class C0605xb5bf9902 implements AbstractC0621f {

    /* renamed from: a */
    private final AbstractC0617d[] f3289a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0605xb5bf9902(AbstractC0617d[] abstractC0617dArr) {
        this.f3289a = abstractC0617dArr;
    }

    @Override // androidx.lifecycle.AbstractC0621f
    /* renamed from: c */
    public void mo23871c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
        C0629l c0629l = new C0629l();
        for (AbstractC0617d abstractC0617d : this.f3289a) {
            abstractC0617d.m24998a(abstractC0623h, enumC0619a, false, c0629l);
        }
        for (AbstractC0617d abstractC0617d2 : this.f3289a) {
            abstractC0617d2.m24998a(abstractC0623h, enumC0619a, true, c0629l);
        }
    }
}
