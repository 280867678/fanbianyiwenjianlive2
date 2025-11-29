package tencent.p743x6;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.TreeSet;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.x6.k */
/* loaded from: classes.dex */
public final class CachedContent {

    /* renamed from: a */
    public final int f25272a;

    /* renamed from: b */
    public final String f25273b;

    /* renamed from: c */
    public final TreeSet<SimpleCacheSpan> f25274c = new TreeSet<>();

    /* renamed from: d */
    public final ArrayList<C6741a> f25275d = new ArrayList<>();

    /* renamed from: e */
    public DefaultContentMetadata f25276e;

    /* compiled from: CachedContent.java */
    /* renamed from: tencent.x6.k$a */
    /* loaded from: classes.dex */
    public static final class C6741a {

        /* renamed from: a */
        public final long f25277a;

        /* renamed from: b */
        public final long f25278b;

        public C6741a(long j, long j2) {
            this.f25277a = j;
            this.f25278b = j2;
        }
    }

    public CachedContent(int i, String str, DefaultContentMetadata oVar) {
        this.f25272a = i;
        this.f25273b = str;
        this.f25276e = oVar;
    }

    /* renamed from: a */
    public long m1332a(long j, long j2) {
        boolean z = true;
        C5817h0.m2460f(j >= 0);
        C5817h0.m2460f(j2 >= 0);
        SimpleCacheSpan b = m1331b(j, j2);
        boolean z2 = !b.f25269d;
        long j3 = RecyclerView.FOREVER_NS;
        if (z2) {
            long j4 = b.f25268c;
            if (j4 != -1) {
                z = false;
            }
            if (!z) {
                j3 = j4;
            }
            return -Math.min(j3, j2);
        }
        long j5 = j + j2;
        if (j5 >= 0) {
            j3 = j5;
        }
        long j6 = b.f25267b + b.f25268c;
        if (j6 < j3) {
            for (SimpleCacheSpan sVar : this.f25274c.tailSet(b, false)) {
                long j7 = sVar.f25267b;
                if (j7 > j6) {
                    break;
                }
                j6 = Math.max(j6, j7 + sVar.f25268c);
                if (j6 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j6 - j, j2);
    }

    /* renamed from: b */
    public SimpleCacheSpan m1331b(long j, long j2) {
        long j3;
        SimpleCacheSpan sVar = new SimpleCacheSpan(this.f25273b, j, -1L, -9223372036854775807L, null);
        SimpleCacheSpan floor = this.f25274c.floor(sVar);
        if (floor != null && floor.f25267b + floor.f25268c > j) {
            return floor;
        }
        SimpleCacheSpan ceiling = this.f25274c.ceiling(sVar);
        if (ceiling != null) {
            long j4 = ceiling.f25267b - j;
            if (j2 == -1) {
                j3 = j4;
                return new SimpleCacheSpan(this.f25273b, j, j3, -9223372036854775807L, null);
            }
            j2 = Math.min(j4, j2);
        }
        j3 = j2;
        return new SimpleCacheSpan(this.f25273b, j, j3, -9223372036854775807L, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
        if ((r12 + r14) <= (r5 + r3)) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
        if (r12 >= r2.f25277a) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        r2 = true;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m1330c(long r12, long r14) {
        /*
            r11 = this;
            r0 = 0
            r1 = r0
        L2:
            java.util.ArrayList<tencent.x6.k$a> r2 = r11.f25275d
            int r2 = r2.size()
            if (r1 >= r2) goto L3e
            java.util.ArrayList<tencent.x6.k$a> r2 = r11.f25275d
            java.lang.Object r2 = r2.get(r1)
            tencent.x6.k$a r2 = (tencent.p743x6.CachedContent.C6741a) r2
            long r3 = r2.f25278b
            r5 = -1
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r8 = 1
            if (r7 != 0) goto L25
            long r2 = r2.f25277a
            int r2 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r2 < 0) goto L23
        L21:
            r2 = r8
            goto L38
        L23:
            r2 = r0
            goto L38
        L25:
            int r5 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r5 != 0) goto L2a
            goto L23
        L2a:
            long r5 = r2.f25277a
            int r2 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r2 > 0) goto L23
            long r9 = r12 + r14
            long r5 = r5 + r3
            int r2 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r2 > 0) goto L23
            goto L21
        L38:
            if (r2 == 0) goto L3b
            return r8
        L3b:
            int r1 = r1 + 1
            goto L2
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p743x6.CachedContent.m1330c(long, long):boolean");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CachedContent.class != obj.getClass()) {
            return false;
        }
        CachedContent kVar = (CachedContent) obj;
        return this.f25272a == kVar.f25272a && this.f25273b.equals(kVar.f25273b) && this.f25274c.equals(kVar.f25274c) && this.f25276e.equals(kVar.f25276e);
    }

    public int hashCode() {
        return this.f25276e.hashCode() + outline.m3647S(this.f25273b, this.f25272a * 31, 31);
    }
}
