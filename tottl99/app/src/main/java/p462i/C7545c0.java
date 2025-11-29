package p462i;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: i.c0 */
/* loaded from: classes2.dex */
public class C7545c0 {

    /* renamed from: c */
    private boolean f27383c;

    /* renamed from: d */
    private long f27384d;

    /* renamed from: e */
    private long f27385e;

    /* renamed from: b */
    public static final C7547b f27382b = new C7547b(null);

    /* renamed from: a */
    public static final C7545c0 f27381a = new C7546a();

    /* renamed from: i.c0$a */
    /* loaded from: classes2.dex */
    public static final class C7546a extends C7545c0 {
        C7546a() {
        }

        @Override // p462i.C7545c0
        /* renamed from: d */
        public C7545c0 mo25953d(long j) {
            return this;
        }

        @Override // p462i.C7545c0
        /* renamed from: f */
        public void mo25955f() {
        }

        @Override // p462i.C7545c0
        /* renamed from: g */
        public C7545c0 mo25956g(long j, TimeUnit timeUnit) {
            C7234l.m30617e(timeUnit, "unit");
            return this;
        }
    }

    /* renamed from: i.c0$b */
    /* loaded from: classes2.dex */
    public static final class C7547b {
        private C7547b() {
        }

        public /* synthetic */ C7547b(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: a */
    public C7545c0 mo25950a() {
        this.f27383c = false;
        return this;
    }

    /* renamed from: b */
    public C7545c0 mo25951b() {
        this.f27385e = 0L;
        return this;
    }

    /* renamed from: c */
    public long mo25952c() {
        if (this.f27383c) {
            return this.f27384d;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    /* renamed from: d */
    public C7545c0 mo25953d(long j) {
        this.f27383c = true;
        this.f27384d = j;
        return this;
    }

    /* renamed from: e */
    public boolean mo25954e() {
        return this.f27383c;
    }

    /* renamed from: f */
    public void mo25955f() {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f27383c && this.f27384d - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: g */
    public C7545c0 mo25956g(long j, TimeUnit timeUnit) {
        C7234l.m30617e(timeUnit, "unit");
        if (j >= 0) {
            this.f27385e = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j).toString());
    }

    /* renamed from: h */
    public long mo25957h() {
        return this.f27385e;
    }
}
