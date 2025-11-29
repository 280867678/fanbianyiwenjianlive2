package p007c;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;

/* renamed from: c.e */
/* loaded from: classes.dex */
public class CancellationTokenSource implements Closeable {

    /* renamed from: b */
    public final Object f90b = new Object();

    /* renamed from: c */
    public final List<CancellationTokenRegistration> f91c = new ArrayList();

    /* renamed from: d */
    public ScheduledFuture<?> f92d;

    /* renamed from: e */
    public boolean f93e;

    /* renamed from: f */
    public boolean f94f;

    public CancellationTokenSource() {
        BoltsExecutors.m21539d();
    }

    /* renamed from: a */
    public void m21533a() {
        synchronized (this.f90b) {
            m21527e();
            if (!this.f93e) {
                m21530b();
                this.f93e = true;
                m21531a(new ArrayList(this.f91c));
            }
        }
    }

    /* renamed from: b */
    public final void m21530b() {
        ScheduledFuture<?> scheduledFuture = this.f92d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f92d = null;
        }
    }

    /* renamed from: c */
    public CancellationToken m21529c() {
        CancellationToken cVar;
        synchronized (this.f90b) {
            m21527e();
            cVar = new CancellationToken(this);
        }
        return cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f90b) {
            if (!this.f94f) {
                m21530b();
                for (CancellationTokenRegistration dVar : this.f91c) {
                    dVar.close();
                }
                this.f91c.clear();
                this.f94f = true;
            }
        }
    }

    /* renamed from: d */
    public boolean m21528d() {
        boolean z;
        synchronized (this.f90b) {
            m21527e();
            z = this.f93e;
        }
        return z;
    }

    /* renamed from: e */
    public final void m21527e() {
        if (this.f94f) {
            throw new IllegalStateException("Object already closed");
        }
    }

    public String toString() {
        return String.format(Locale.US, "%s@%s[cancellationRequested=%s]", CancellationTokenSource.class.getName(), Integer.toHexString(hashCode()), Boolean.toString(m21528d()));
    }

    /* renamed from: a */
    public void m21532a(CancellationTokenRegistration dVar) {
        synchronized (this.f90b) {
            m21527e();
            this.f91c.remove(dVar);
        }
    }

    /* renamed from: a */
    public final void m21531a(List<CancellationTokenRegistration> list) {
        for (CancellationTokenRegistration dVar : list) {
            dVar.m21535a();
        }
    }
}
