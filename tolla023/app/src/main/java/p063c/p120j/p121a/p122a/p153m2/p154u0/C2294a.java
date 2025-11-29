package p063c.p120j.p121a.p122a.p153m2.p154u0;

import android.net.Uri;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.m2.u0.a */
/* loaded from: classes.dex */
public final class C2294a {

    /* renamed from: a */
    public static final C2294a f9673a = new C2294a(null, new long[0], null, 0, -9223372036854775807L);

    /* renamed from: b */
    public final Object f9674b;

    /* renamed from: c */
    public final int f9675c;

    /* renamed from: d */
    public final long[] f9676d;

    /* renamed from: e */
    public final C2295a[] f9677e;

    /* renamed from: f */
    public final long f9678f;

    /* renamed from: g */
    public final long f9679g;

    /* renamed from: c.j.a.a.m2.u0.a$a */
    /* loaded from: classes.dex */
    public static final class C2295a {

        /* renamed from: a */
        public final int f9680a;

        /* renamed from: b */
        public final Uri[] f9681b;

        /* renamed from: c */
        public final int[] f9682c;

        /* renamed from: d */
        public final long[] f9683d;

        public C2295a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        private C2295a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            C2469f.m18571a(iArr.length == uriArr.length);
            this.f9680a = i;
            this.f9682c = iArr;
            this.f9681b = uriArr;
            this.f9683d = jArr;
        }

        /* renamed from: a */
        public int m19259a() {
            return m19258b(-1);
        }

        /* renamed from: b */
        public int m19258b(int i) {
            int i2 = i + 1;
            while (true) {
                int[] iArr = this.f9682c;
                if (i2 >= iArr.length || iArr[i2] == 0 || iArr[i2] == 1) {
                    break;
                }
                i2++;
            }
            return i2;
        }

        /* renamed from: c */
        public boolean m19257c() {
            return this.f9680a == -1 || m19259a() < this.f9680a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2295a.class != obj.getClass()) {
                return false;
            }
            C2295a c2295a = (C2295a) obj;
            return this.f9680a == c2295a.f9680a && Arrays.equals(this.f9681b, c2295a.f9681b) && Arrays.equals(this.f9682c, c2295a.f9682c) && Arrays.equals(this.f9683d, c2295a.f9683d);
        }

        public int hashCode() {
            return (((((this.f9680a * 31) + Arrays.hashCode(this.f9681b)) * 31) + Arrays.hashCode(this.f9682c)) * 31) + Arrays.hashCode(this.f9683d);
        }
    }

    private C2294a(Object obj, long[] jArr, C2295a[] c2295aArr, long j, long j2) {
        this.f9674b = obj;
        this.f9676d = jArr;
        this.f9678f = j;
        this.f9679g = j2;
        int length = jArr.length;
        this.f9675c = length;
        if (c2295aArr == null) {
            c2295aArr = new C2295a[length];
            for (int i = 0; i < this.f9675c; i++) {
                c2295aArr[i] = new C2295a();
            }
        }
        this.f9677e = c2295aArr;
    }

    /* renamed from: c */
    private boolean m19260c(long j, long j2, int i) {
        if (j == Long.MIN_VALUE) {
            return false;
        }
        long j3 = this.f9676d[i];
        return j3 == Long.MIN_VALUE ? j2 == -9223372036854775807L || j < j2 : j < j3;
    }

    /* renamed from: a */
    public int m19262a(long j, long j2) {
        if (j != Long.MIN_VALUE) {
            if (j2 != -9223372036854775807L && j >= j2) {
                return -1;
            }
            int i = 0;
            while (true) {
                long[] jArr = this.f9676d;
                if (i >= jArr.length || jArr[i] == Long.MIN_VALUE || (j < jArr[i] && this.f9677e[i].m19257c())) {
                    break;
                }
                i++;
            }
            if (i >= this.f9676d.length) {
                return -1;
            }
            return i;
        }
        return -1;
    }

    /* renamed from: b */
    public int m19261b(long j, long j2) {
        int length = this.f9676d.length - 1;
        while (length >= 0 && m19260c(j, j2, length)) {
            length--;
        }
        if (length < 0 || !this.f9677e[length].m19257c()) {
            return -1;
        }
        return length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2294a.class != obj.getClass()) {
            return false;
        }
        C2294a c2294a = (C2294a) obj;
        return C2500p0.m18408b(this.f9674b, c2294a.f9674b) && this.f9675c == c2294a.f9675c && this.f9678f == c2294a.f9678f && this.f9679g == c2294a.f9679g && Arrays.equals(this.f9676d, c2294a.f9676d) && Arrays.equals(this.f9677e, c2294a.f9677e);
    }

    public int hashCode() {
        int i = this.f9675c * 31;
        Object obj = this.f9674b;
        return ((((((((i + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f9678f)) * 31) + ((int) this.f9679g)) * 31) + Arrays.hashCode(this.f9676d)) * 31) + Arrays.hashCode(this.f9677e);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f9674b);
        sb.append(", adResumePositionUs=");
        sb.append(this.f9678f);
        sb.append(", adGroups=[");
        for (int i = 0; i < this.f9677e.length; i++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f9676d[i]);
            sb.append(", ads=[");
            for (int i2 = 0; i2 < this.f9677e[i].f9682c.length; i2++) {
                sb.append("ad(state=");
                int i3 = this.f9677e[i].f9682c[i2];
                sb.append(i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? '?' : '!' : 'P' : 'S' : 'R' : '_');
                sb.append(", durationUs=");
                sb.append(this.f9677e[i].f9683d[i2]);
                sb.append(')');
                if (i2 < this.f9677e[i].f9682c.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < this.f9677e.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
