package okhttp3.internal;

/* loaded from: classes3.dex */
public abstract class NamedRunnable implements Runnable {

    /* renamed from: a */
    public final String f41691a;

    public NamedRunnable(String str, Object... objArr) {
        this.f41691a = Util.m3060a(str, objArr);
    }

    /* renamed from: b */
    public abstract void mo2749b();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f41691a);
        try {
            mo2749b();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
