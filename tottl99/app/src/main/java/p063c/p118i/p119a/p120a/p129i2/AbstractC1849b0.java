package p063c.p118i.p119a.p120a.p129i2;

import com.google.android.exoplayer2.upstream.AbstractC4514k;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.i2.b0 */
/* loaded from: classes.dex */
public interface AbstractC1849b0 {

    /* renamed from: c.i.a.a.i2.b0$a */
    /* loaded from: classes.dex */
    public static final class C1850a {

        /* renamed from: a */
        public final int f7991a;

        /* renamed from: b */
        public final byte[] f7992b;

        /* renamed from: c */
        public final int f7993c;

        /* renamed from: d */
        public final int f7994d;

        public C1850a(int i, byte[] bArr, int i2, int i3) {
            this.f7991a = i;
            this.f7992b = bArr;
            this.f7993c = i2;
            this.f7994d = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1850a.class != obj.getClass()) {
                return false;
            }
            C1850a c1850a = (C1850a) obj;
            return this.f7991a == c1850a.f7991a && this.f7993c == c1850a.f7993c && this.f7994d == c1850a.f7994d && Arrays.equals(this.f7992b, c1850a.f7992b);
        }

        public int hashCode() {
            return (((((this.f7991a * 31) + Arrays.hashCode(this.f7992b)) * 31) + this.f7993c) * 31) + this.f7994d;
        }
    }

    /* renamed from: a */
    int mo7622a(AbstractC4514k abstractC4514k, int i, boolean z, int i2);

    /* renamed from: b */
    int mo7623b(AbstractC4514k abstractC4514k, int i, boolean z);

    /* renamed from: c */
    void mo7624c(C2419b0 c2419b0, int i);

    /* renamed from: d */
    void mo7625d(long j, int i, int i2, int i3, C1850a c1850a);

    /* renamed from: e */
    void mo7626e(C2503v0 c2503v0);

    /* renamed from: f */
    void mo7627f(C2419b0 c2419b0, int i, int i2);
}
