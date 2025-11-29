package p509g.p518j;

import java.util.Iterator;
import p509g.p511g.progressionUtil;
import p509g.p514i.p516b.DefaultConstructorMarker;
import p509g.p514i.p516b.p517h.KMarkers;

/* compiled from: Progressions.kt */
/* renamed from: g.j.k */
/* loaded from: classes2.dex */
public class C6250k implements Iterable<Long>, KMarkers {

    /* renamed from: b */
    public final long f20899b;

    /* renamed from: c */
    public final long f20900c;

    /* renamed from: d */
    public final long f20901d;

    /* compiled from: Progressions.kt */
    /* renamed from: g.j.k$a */
    /* loaded from: classes2.dex */
    public static final class C6251a {
        public C6251a() {
        }

        public /* synthetic */ C6251a(DefaultConstructorMarker bVar) {
            this();
        }
    }

    static {
        new C6251a(null);
    }

    public C6250k(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (j3 != Long.MIN_VALUE) {
            this.f20899b = j;
            this.f20900c = progressionUtil.m387b(j, j2, j3);
            this.f20901d = j3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
    }

    /* renamed from: a */
    public final long m355a() {
        return this.f20899b;
    }

    /* renamed from: b */
    public final long m354b() {
        return this.f20900c;
    }

    @Override // java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Long> iterator2() {
        return new C6252l(this.f20899b, this.f20900c, this.f20901d);
    }
}
