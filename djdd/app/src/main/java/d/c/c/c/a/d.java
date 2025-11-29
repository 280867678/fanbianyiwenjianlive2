package d.c.c.c.a;

import d.c.c.c.i.g;
import d.c.c.c.i.h;
import java.io.File;

/* compiled from: ANRThread.java */
/* loaded from: classes.dex */
public class d implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    private final c f7504b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f7505c = false;

    /* renamed from: d  reason: collision with root package name */
    private Runnable f7506d = new a();

    /* renamed from: a  reason: collision with root package name */
    private long f7503a = a();

    /* compiled from: ANRThread.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f7505c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar) {
        this.f7504b = cVar;
        h.a(2L);
        g.b().a(4500L, this.f7506d);
        g.b().a(5000L, this, 40, 5000L);
    }

    private boolean b() {
        File file = new File("/data/anr/traces.txt");
        return file.exists() && file.canRead();
    }

    @Override // java.lang.Runnable
    public void run() {
        int i2;
        if (!this.f7505c) {
            String str = null;
            if (b()) {
                i2 = 200;
                str = "/data/anr/traces.txt";
            } else {
                i2 = 100;
            }
            if (this.f7504b.a(i2, str, 25)) {
                this.f7505c = true;
            }
        }
    }

    private long a() {
        File file = new File("/data/anr/traces.txt");
        if (file.exists()) {
            return file.lastModified();
        }
        return 0L;
    }
}
