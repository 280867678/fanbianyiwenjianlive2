package okhttp3.internal;

/* renamed from: okhttp3.internal.b */
/* loaded from: classes2.dex */
public abstract class NamedRunnable implements Runnable {

    /* renamed from: c */
    protected final String f33206c;

    /* renamed from: d */
    protected abstract void mo1336d();

    public NamedRunnable(String str, Object... objArr) {
        this.f33206c = C6448c.m1630a(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f33206c);
        try {
            mo1336d();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
