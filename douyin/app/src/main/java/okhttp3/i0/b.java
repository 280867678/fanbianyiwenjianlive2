package okhttp3.i0;

/* compiled from: NamedRunnable.java */
/* loaded from: classes2.dex */
public abstract class b implements Runnable {
    protected final String o0;

    public b(String str, Object... objArr) {
        this.o0 = c.a(str, objArr);
    }

    protected abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.o0);
        try {
            b();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
