package p393d.p394a.p398o;

/* renamed from: d.a.o.e */
/* loaded from: classes2.dex */
final class C6904e extends AbstractC6903d<Runnable> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C6904e(Runnable runnable) {
        super(runnable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p393d.p394a.p398o.AbstractC6903d
    /* renamed from: c */
    public void mo24633b(Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + mo24632a() + ", " + get() + ")";
    }
}
