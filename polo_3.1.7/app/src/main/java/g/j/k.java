package g.j;

import g.g.c;
import g.i.b.b;
import java.util.Iterator;

/* compiled from: Progressions.kt */
/* loaded from: classes2.dex */
public class k implements Iterable<Long>, g.i.b.h.a {

    /* renamed from: b  reason: collision with root package name */
    public final long f14619b;

    /* renamed from: c  reason: collision with root package name */
    public final long f14620c;

    /* renamed from: d  reason: collision with root package name */
    public final long f14621d;

    /* compiled from: Progressions.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(b bVar) {
            this();
        }
    }

    static {
        new a(null);
    }

    public k(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (j3 != Long.MIN_VALUE) {
            this.f14619b = j;
            this.f14620c = c.b(j, j2, j3);
            this.f14621d = j3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public final long a() {
        return this.f14619b;
    }

    public final long b() {
        return this.f14620c;
    }

    @Override // java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Long> iterator2() {
        return new l(this.f14619b, this.f14620c, this.f14621d);
    }
}
