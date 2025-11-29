package c;

import java.io.Closeable;

/* compiled from: CancellationTokenRegistration.java */
/* loaded from: classes.dex */
public class d implements Closeable {

    /* renamed from: b  reason: collision with root package name */
    public final Object f27b;

    /* renamed from: c  reason: collision with root package name */
    public e f28c;

    /* renamed from: d  reason: collision with root package name */
    public Runnable f29d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f30e;

    public void a() {
        synchronized (this.f27b) {
            b();
            this.f29d.run();
            close();
        }
    }

    public final void b() {
        if (this.f30e) {
            throw new IllegalStateException("Object already closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f27b) {
            if (!this.f30e) {
                this.f30e = true;
                this.f28c.a(this);
                this.f28c = null;
                this.f29d = null;
            }
        }
    }
}
