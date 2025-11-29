package p063c.p120j.p121a.p122a.p131i2.p135h0;

import java.util.List;
import p063c.p120j.p121a.p122a.p144k2.p150n.C2191c;

/* renamed from: c.j.a.a.i2.h0.b */
/* loaded from: classes.dex */
final class C1921b {

    /* renamed from: a */
    public final long f8171a;

    /* renamed from: b */
    public final List<C1922a> f8172b;

    /* renamed from: c.j.a.a.i2.h0.b$a */
    /* loaded from: classes.dex */
    public static final class C1922a {

        /* renamed from: a */
        public final String f8173a;

        /* renamed from: b */
        public final String f8174b;

        /* renamed from: c */
        public final long f8175c;

        /* renamed from: d */
        public final long f8176d;

        public C1922a(String str, String str2, long j, long j2) {
            this.f8173a = str;
            this.f8174b = str2;
            this.f8175c = j;
            this.f8176d = j2;
        }
    }

    public C1921b(long j, List<C1922a> list) {
        this.f8171a = j;
        this.f8172b = list;
    }

    /* renamed from: a */
    public C2191c m20463a(long j) {
        long j2;
        if (this.f8172b.size() < 2) {
            return null;
        }
        long j3 = j;
        long j4 = -1;
        long j5 = -1;
        long j6 = -1;
        long j7 = -1;
        boolean z = false;
        for (int size = this.f8172b.size() - 1; size >= 0; size--) {
            C1922a c1922a = this.f8172b.get(size);
            boolean equals = "video/mp4".equals(c1922a.f8173a) | z;
            if (size == 0) {
                j2 = j3 - c1922a.f8176d;
                j3 = 0;
            } else {
                long j8 = j3;
                j3 -= c1922a.f8175c;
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
            return new C2191c(j4, j5, this.f8171a, j6, j7);
        }
        return null;
    }
}
