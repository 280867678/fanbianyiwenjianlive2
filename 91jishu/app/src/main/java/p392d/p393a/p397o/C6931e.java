package p392d.p393a.p397o;

/* renamed from: d.a.o.e */
/* loaded from: classes2.dex */
final class C6931e extends AbstractC6930d<Runnable> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C6931e(Runnable runnable) {
        super(runnable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p392d.p393a.p397o.AbstractC6930d
    /* renamed from: c */
    public void mo2423b(Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + m2424a() + ", " + get() + ")";
    }
}
