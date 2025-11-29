package p063c.p118i.p119a.p120a.p129i2.p133h0;

import java.util.List;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2149c;

/* renamed from: c.i.a.a.i2.h0.b */
/* loaded from: classes.dex */
final class C1879b {

    /* renamed from: a */
    public final long f8137a;

    /* renamed from: b */
    public final List<C1880a> f8138b;

    /* renamed from: c.i.a.a.i2.h0.b$a */
    /* loaded from: classes.dex */
    public static final class C1880a {

        /* renamed from: a */
        public final String f8139a;

        /* renamed from: b */
        public final String f8140b;

        /* renamed from: c */
        public final long f8141c;

        /* renamed from: d */
        public final long f8142d;

        public C1880a(String str, String str2, long j, long j2) {
            this.f8139a = str;
            this.f8140b = str2;
            this.f8141c = j;
            this.f8142d = j2;
        }
    }

    public C1879b(long j, List<C1880a> list) {
        this.f8137a = j;
        this.f8138b = list;
    }

    /* renamed from: a */
    public C2149c mo7662a(long j) {
        long j2;
        if (this.f8138b.size() < 2) {
            return null;
        }
        long j3 = j;
        long j4 = -1;
        long j5 = -1;
        long j6 = -1;
        long j7 = -1;
        boolean z = false;
        for (int size = this.f8138b.size() - 1; size >= 0; size--) {
            C1880a c1880a = this.f8138b.get(size);
            boolean equals = "video/mp4".equals(c1880a.f8139a) | z;
            if (size == 0) {
                j2 = j3 - c1880a.f8142d;
                j3 = 0;
            } else {
                long j8 = j3;
                j3 -= c1880a.f8141c;
                j2 = j8;
            }
            if (!equals || j3 == j2) {
                z = equals;
            } else {
                j7 = j2 - j3;
                j6 = j3;
                z = false;
            }
            if (size == 0) {
                j4 = j3;
                j5 = j2;
            }
        }
        if (j6 != -1 && j7 != -1 && j4 != -1 && j5 != -1) {
            return new C2149c(j4, j5, this.f8137a, j6, j7);
        }
        return null;
    }
}
