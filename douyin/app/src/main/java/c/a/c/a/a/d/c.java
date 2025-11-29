package c.a.c.a.a.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c implements Runnable {
    final /* synthetic */ b o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar) {
        this.o0 = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.o0.b();
        } catch (Exception e) {
            d.a(e);
        }
    }
}
