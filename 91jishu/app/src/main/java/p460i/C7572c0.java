package p460i;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: i.c0 */
/* loaded from: classes2.dex */
public class C7572c0 {

    /* renamed from: c */
    private boolean f30232c;

    /* renamed from: d */
    private long f30233d;

    /* renamed from: e */
    private long f30234e;

    /* renamed from: b */
    public static final C7574b f30231b = new C7574b(null);

    /* renamed from: a */
    public static final C7572c0 f30230a = new C7573a();

    /* renamed from: i.c0$a */
    /* loaded from: classes2.dex */
    public static final class C7573a extends C7572c0 {
        C7573a() {
        }

        @Override // p460i.C7572c0
        /* renamed from: d */
        public C7572c0 mo584d(long j) {
            return this;
        }

        @Override // p460i.C7572c0
        /* renamed from: f */
        public void mo582f() {
        }

        @Override // p460i.C7572c0
        /* renamed from: g */
        public C7572c0 mo581g(long j, TimeUnit timeUnit) {
            C7261l.m1863e(timeUnit, "unit");
            return this;
        }
    }

    /* renamed from: i.c0$b */
    /* loaded from: classes2.dex */
    public static final class C7574b {
        private C7574b() {
        }

        public /* synthetic */ C7574b(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: a */
    public C7572c0 mo587a() {
        this.f30232c = false;
        return this;
    }

    /* renamed from: b */
    public C7572c0 mo586b() {
        this.f30234e = 0L;
        return this;
    }

    /* renamed from: c */
    public long mo585c() {
        if (this.f30232c) {
            return this.f30233d;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    /* renamed from: d */
    public C7572c0 mo584d(long j) {
        this.f30232c = true;
        this.f30233d = j;
        return this;
    }

    /* renamed from: e */
    public boolean mo583e() {
        return this.f30232c;
    }

    /* renamed from: f */
    public void mo582f() {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f30232c && this.f30233d - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: g */
    public C7572c0 mo581g(long j, TimeUnit timeUnit) {
        C7261l.m1863e(timeUnit, "unit");
        if (j >= 0) {
            this.f30234e = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j).toString());
    }

    /* renamed from: h */
    public long m679h() {
        return this.f30234e;
    }
}
