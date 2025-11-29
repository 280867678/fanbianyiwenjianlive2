package p466i;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.d0 */
/* loaded from: classes2.dex */
public class C7942d0 {

    /* renamed from: c */
    private boolean f31105c;

    /* renamed from: d */
    private long f31106d;

    /* renamed from: e */
    private long f31107e;

    /* renamed from: b */
    public static final C7944b f31104b = new C7944b(null);

    /* renamed from: a */
    public static final C7942d0 f31103a = new C7943a();

    /* renamed from: i.d0$a */
    /* loaded from: classes2.dex */
    public static final class C7943a extends C7942d0 {
        C7943a() {
        }

        @Override // p466i.C7942d0
        /* renamed from: d */
        public C7942d0 mo620d(long j) {
            return this;
        }

        @Override // p466i.C7942d0
        /* renamed from: f */
        public void mo618f() {
        }

        @Override // p466i.C7942d0
        /* renamed from: g */
        public C7942d0 mo617g(long j, TimeUnit timeUnit) {
            C7603l.m1980e(timeUnit, "unit");
            return this;
        }
    }

    /* renamed from: i.d0$b */
    /* loaded from: classes2.dex */
    public static final class C7944b {
        private C7944b() {
        }

        public /* synthetic */ C7944b(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: a */
    public C7942d0 mo623a() {
        this.f31105c = false;
        return this;
    }

    /* renamed from: b */
    public C7942d0 mo622b() {
        this.f31107e = 0L;
        return this;
    }

    /* renamed from: c */
    public long mo621c() {
        if (this.f31105c) {
            return this.f31106d;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    /* renamed from: d */
    public C7942d0 mo620d(long j) {
        this.f31105c = true;
        this.f31106d = j;
        return this;
    }

    /* renamed from: e */
    public boolean mo619e() {
        return this.f31105c;
    }

    /* renamed from: f */
    public void mo618f() {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f31105c && this.f31106d - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: g */
    public C7942d0 mo617g(long j, TimeUnit timeUnit) {
        C7603l.m1980e(timeUnit, "unit");
        if (j >= 0) {
            this.f31107e = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j).toString());
    }

    /* renamed from: h */
    public long mo616h() {
        return this.f31107e;
    }
}
