package p397d.p398a.p402o;

/* renamed from: d.a.o.e */
/* loaded from: classes2.dex */
final class C7273e extends AbstractC7272d<Runnable> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C7273e(Runnable runnable) {
        super(runnable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p397d.p398a.p402o.AbstractC7272d
    /* renamed from: c */
    public void mo2552b(Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + m2553a() + ", " + get() + ")";
    }
}
