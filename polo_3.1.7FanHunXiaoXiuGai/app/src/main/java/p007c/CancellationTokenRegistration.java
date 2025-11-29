package p007c;

import java.io.Closeable;

/* renamed from: c.d */
/* loaded from: classes.dex */
public class CancellationTokenRegistration implements Closeable {

    /* renamed from: b */
    public final Object f86b;

    /* renamed from: c */
    public CancellationTokenSource f87c;

    /* renamed from: d */
    public Runnable f88d;

    /* renamed from: e */
    public boolean f89e;

    /* renamed from: a */
    public void m21535a() {
        synchronized (this.f86b) {
            m21534b();
            this.f88d.run();
            close();
        }
    }

    /* renamed from: b */
    public final void m21534b() {
        if (this.f89e) {
            throw new IllegalStateException("Object already closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f86b) {
            if (!this.f89e) {
                this.f89e = true;
                this.f87c.m21532a(this);
                this.f87c = null;
                this.f88d = null;
            }
        }
    }
}
