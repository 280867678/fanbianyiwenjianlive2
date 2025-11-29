package okhttp3.internal;

/* renamed from: okhttp3.internal.b */
/* loaded from: classes3.dex */
public abstract class AbstractRunnableC20010b implements Runnable {

    /* renamed from: c */
    protected final String f61595c;

    /* renamed from: d */
    protected abstract void mo8043d();

    public AbstractRunnableC20010b(String str, Object... objArr) {
        this.f61595c = C20026c.m8325a(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f61595c);
        try {
            mo8043d();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
