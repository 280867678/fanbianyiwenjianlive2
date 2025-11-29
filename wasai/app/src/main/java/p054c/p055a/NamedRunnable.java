package p054c.p055a;

/* renamed from: c.a.b */
/* loaded from: classes.dex */
public abstract class NamedRunnable implements Runnable {

    /* renamed from: b */
    protected final String f4472b;

    /* renamed from: c */
    protected abstract void mo20894c();

    public NamedRunnable(String str, Object... objArr) {
        this.f4472b = Util.m21471a(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f4472b);
        try {
            mo20894c();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
