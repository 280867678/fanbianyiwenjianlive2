package defpackage;

/* compiled from: DelayedRunnable.java */
/* renamed from: gn  reason: default package */
/* loaded from: classes2.dex */
public class gn implements Runnable {
    public long a;
    private Runnable b;

    public gn(Runnable runnable, long j) {
        this.b = runnable;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.b != null) {
                this.b.run();
                this.b = null;
            }
        } catch (Throwable th) {
            if (!(th instanceof NoClassDefFoundError)) {
                th.printStackTrace();
            }
        }
    }
}
