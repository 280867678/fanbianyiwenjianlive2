package p063c.p118i.p119a.p120a.p129i2.p133h0;

import java.util.List;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2167c;

/* renamed from: c.i.a.a.i2.h0.b */
/* loaded from: classes.dex */
final class C1897b {

    /* renamed from: a */
    public final long f8143a;

    /* renamed from: b */
    public final List<C1898a> f8144b;

    /* renamed from: c.i.a.a.i2.h0.b$a */
    /* loaded from: classes.dex */
    public static final class C1898a {

        /* renamed from: a */
        public final String f8145a;

        /* renamed from: b */
        public final String f8146b;

        /* renamed from: c */
        public final long f8147c;

        /* renamed from: d */
        public final long f8148d;

        public C1898a(String str, String str2, long j, long j2) {
            this.f8145a = str;
            this.f8146b = str2;
            this.f8147c = j;
            this.f8148d = j2;
        }
    }

    public C1897b(long j, List<C1898a> list) {
        this.f8143a = j;
        this.f8144b = list;
    }

    /* renamed from: a */
    public C2167c m19456a(long j) {
        long j2;
        if (this.f8144b.size() < 2) {
            return null;
        }
        long j3 = j;
        long j4 = -1;
        long j5 = -1;
        long j6 = -1;
        long j7 = -1;
        boolean z = false;
        for (int size = this.f8144b.size() - 1; size >= 0; size--) {
            C1898a c1898a = this.f8144b.get(size);
            boolean equals = "video/mp4".equals(c1898a.f8145a) | z;
            if (size == 0) {
                j2 = j3 - c1898a.f8148d;
                j3 = 0;
            } else {
                long j8 = j3;
                j3 -= c1898a.f8147c;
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
            return new C2167c(j4, j5, this.f8143a, j6, j7);
        }
        return null;
    }
}
