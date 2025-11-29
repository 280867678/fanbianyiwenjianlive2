package tencent.p363kt;

/* renamed from: tencent.kt.d */
/* loaded from: classes.dex */
public abstract class NamedRunnable implements Runnable {

    /* renamed from: a */
    public final String f12974a;

    public NamedRunnable(String str, Object... objArr) {
        this.f12974a = C3002e.m7296l(str, objArr);
    }

    /* renamed from: a */
    public abstract void mo4855a();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f12974a);
        try {
            mo4855a();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
