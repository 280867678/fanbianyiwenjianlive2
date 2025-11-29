package p063c.p118i.p119a.p120a.p129i2;

import com.google.android.exoplayer2.upstream.AbstractC4536k;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.i2.b0 */
/* loaded from: classes.dex */
public interface AbstractC1867b0 {

    /* renamed from: c.i.a.a.i2.b0$a */
    /* loaded from: classes.dex */
    public static final class C1868a {

        /* renamed from: a */
        public final int f7997a;

        /* renamed from: b */
        public final byte[] f7998b;

        /* renamed from: c */
        public final int f7999c;

        /* renamed from: d */
        public final int f8000d;

        public C1868a(int i, byte[] bArr, int i2, int i3) {
            this.f7997a = i;
            this.f7998b = bArr;
            this.f7999c = i2;
            this.f8000d = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1868a.class != obj.getClass()) {
                return false;
            }
            C1868a c1868a = (C1868a) obj;
            return this.f7997a == c1868a.f7997a && this.f7999c == c1868a.f7999c && this.f8000d == c1868a.f8000d && Arrays.equals(this.f7998b, c1868a.f7998b);
        }

        public int hashCode() {
            return (((((this.f7997a * 31) + Arrays.hashCode(this.f7998b)) * 31) + this.f7999c) * 31) + this.f8000d;
        }
    }

    /* renamed from: a */
    int mo11883a(AbstractC4536k abstractC4536k, int i, boolean z, int i2);

    /* renamed from: b */
    int mo11882b(AbstractC4536k abstractC4536k, int i, boolean z);

    /* renamed from: c */
    void mo11881c(C2437b0 c2437b0, int i);

    /* renamed from: d */
    void mo11875d(long j, int i, int i2, int i3, C1868a c1868a);

    /* renamed from: e */
    void mo11880e(C2521v0 c2521v0);

    /* renamed from: f */
    void mo11879f(C2437b0 c2437b0, int i, int i2);
}
