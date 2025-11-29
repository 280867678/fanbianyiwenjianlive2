package c;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;

/* compiled from: CancellationTokenSource.java */
/* loaded from: classes.dex */
public class e implements Closeable {

    /* renamed from: b  reason: collision with root package name */
    public final Object f31b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final List<d> f32c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public ScheduledFuture<?> f33d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f34e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f35f;

    public e() {
        b.d();
    }

    public void a() {
        synchronized (this.f31b) {
            e();
            if (!this.f34e) {
                b();
                this.f34e = true;
                a(new ArrayList(this.f32c));
            }
        }
    }

    public final void b() {
        ScheduledFuture<?> scheduledFuture = this.f33d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f33d = null;
        }
    }

    public c c() {
        c cVar;
        synchronized (this.f31b) {
            e();
            cVar = new c(this);
        }
        return cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f31b) {
            if (!this.f35f) {
                b();
                for (d dVar : this.f32c) {
                    dVar.close();
                }
                this.f32c.clear();
                this.f35f = true;
            }
        }
    }

    public boolean d() {
        boolean z;
        synchronized (this.f31b) {
            e();
            z = this.f34e;
        }
        return z;
    }

    public final void e() {
        if (this.f35f) {
            throw new IllegalStateException("Object already closed");
        }
    }

    public String toString() {
        return String.format(Locale.US, "%s@%s[cancellationRequested=%s]", e.class.getName(), Integer.toHexString(hashCode()), Boolean.toString(d()));
    }

    public void a(d dVar) {
        synchronized (this.f31b) {
            e();
            this.f32c.remove(dVar);
        }
    }

    public final void a(List<d> list) {
        for (d dVar : list) {
            dVar.a();
        }
    }
}
