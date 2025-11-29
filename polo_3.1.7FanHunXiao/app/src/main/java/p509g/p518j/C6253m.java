package p509g.p518j;

import p509g.p514i.p516b.DefaultConstructorMarker;

/* compiled from: Ranges.kt */
/* renamed from: g.j.m */
/* loaded from: classes2.dex */
public final class C6253m extends C6250k implements Range<Long> {

    /* compiled from: Ranges.kt */
    /* renamed from: g.j.m$a */
    /* loaded from: classes2.dex */
    public static final class C6254a {
        public C6254a() {
        }

        public /* synthetic */ C6254a(DefaultConstructorMarker bVar) {
            this();
        }
    }

    static {
        new C6254a(null);
        new C6253m(1L, 0L);
    }

    public C6253m(long j, long j2) {
        super(j, j2, 1L);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6253m) {
            if (!isEmpty() || !((C6253m) obj).isEmpty()) {
                C6253m mVar = (C6253m) obj;
                if (!(m355a() == mVar.m355a() && m354b() == mVar.m354b())) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((31 * (m355a() ^ (m355a() >>> 32))) + (m354b() ^ (m354b() >>> 32)));
    }

    public boolean isEmpty() {
        return m355a() > m354b();
    }

    public String toString() {
        return m355a() + ".." + m354b();
    }
}
