package p063c.p120j.p121a.p122a.p131i2;

import com.google.android.exoplayer2.upstream.AbstractC4609k;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.i2.b0 */
/* loaded from: classes.dex */
public interface AbstractC1891b0 {

    /* renamed from: c.j.a.a.i2.b0$a */
    /* loaded from: classes.dex */
    public static final class C1892a {

        /* renamed from: a */
        public final int f8025a;

        /* renamed from: b */
        public final byte[] f8026b;

        /* renamed from: c */
        public final int f8027c;

        /* renamed from: d */
        public final int f8028d;

        public C1892a(int i, byte[] bArr, int i2, int i3) {
            this.f8025a = i;
            this.f8026b = bArr;
            this.f8027c = i2;
            this.f8028d = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1892a.class != obj.getClass()) {
                return false;
            }
            C1892a c1892a = (C1892a) obj;
            return this.f8025a == c1892a.f8025a && this.f8027c == c1892a.f8027c && this.f8028d == c1892a.f8028d && Arrays.equals(this.f8026b, c1892a.f8026b);
        }

        public int hashCode() {
            return (((((this.f8025a * 31) + Arrays.hashCode(this.f8026b)) * 31) + this.f8027c) * 31) + this.f8028d;
        }
    }

    /* renamed from: a */
    int mo12793a(AbstractC4609k abstractC4609k, int i, boolean z, int i2);

    /* renamed from: b */
    int mo12792b(AbstractC4609k abstractC4609k, int i, boolean z);

    /* renamed from: c */
    void mo12791c(C2461b0 c2461b0, int i);

    /* renamed from: d */
    void mo12785d(long j, int i, int i2, int i3, C1892a c1892a);

    /* renamed from: e */
    void mo12790e(C2545v0 c2545v0);

    /* renamed from: f */
    void mo12789f(C2461b0 c2461b0, int i, int i2);
}
