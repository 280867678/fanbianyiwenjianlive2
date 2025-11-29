package p063c.p118i.p119a.p120a.p151m2.p152u0;

import android.net.Uri;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.m2.u0.a */
/* loaded from: classes.dex */
public final class C2270a {

    /* renamed from: a */
    public static final C2270a f9645a = new C2270a(null, new long[0], null, 0, -9223372036854775807L);

    /* renamed from: b */
    public final Object f9646b;

    /* renamed from: c */
    public final int f9647c;

    /* renamed from: d */
    public final long[] f9648d;

    /* renamed from: e */
    public final C2271a[] f9649e;

    /* renamed from: f */
    public final long f9650f;

    /* renamed from: g */
    public final long f9651g;

    /* renamed from: c.i.a.a.m2.u0.a$a */
    /* loaded from: classes.dex */
    public static final class C2271a {

        /* renamed from: a */
        public final int f9652a;

        /* renamed from: b */
        public final Uri[] f9653b;

        /* renamed from: c */
        public final int[] f9654c;

        /* renamed from: d */
        public final long[] f9655d;

        public C2271a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        private C2271a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            C2445f.m17564a(iArr.length == uriArr.length);
            this.f9652a = i;
            this.f9654c = iArr;
            this.f9653b = uriArr;
            this.f9655d = jArr;
        }

        /* renamed from: a */
        public int m18252a() {
            return m18251b(-1);
        }

        /* renamed from: b */
        public int m18251b(int i) {
            int i2 = i + 1;
            while (true) {
                int[] iArr = this.f9654c;
                if (i2 >= iArr.length || iArr[i2] == 0 || iArr[i2] == 1) {
                    break;
                }
                i2++;
            }
            return i2;
        }

        /* renamed from: c */
        public boolean m18250c() {
            return this.f9652a == -1 || m18252a() < this.f9652a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2271a.class != obj.getClass()) {
                return false;
            }
            C2271a c2271a = (C2271a) obj;
            return this.f9652a == c2271a.f9652a && Arrays.equals(this.f9653b, c2271a.f9653b) && Arrays.equals(this.f9654c, c2271a.f9654c) && Arrays.equals(this.f9655d, c2271a.f9655d);
        }

        public int hashCode() {
            return (((((this.f9652a * 31) + Arrays.hashCode(this.f9653b)) * 31) + Arrays.hashCode(this.f9654c)) * 31) + Arrays.hashCode(this.f9655d);
        }
    }

    private C2270a(Object obj, long[] jArr, C2271a[] c2271aArr, long j, long j2) {
        this.f9646b = obj;
        this.f9648d = jArr;
        this.f9650f = j;
        this.f9651g = j2;
        int length = jArr.length;
        this.f9647c = length;
        if (c2271aArr == null) {
            c2271aArr = new C2271a[length];
            for (int i = 0; i < this.f9647c; i++) {
                c2271aArr[i] = new C2271a();
            }
        }
        this.f9649e = c2271aArr;
    }

    /* renamed from: c */
    private boolean m18253c(long j, long j2, int i) {
        if (j == Long.MIN_VALUE) {
            return false;
        }
        long j3 = this.f9648d[i];
        return j3 == Long.MIN_VALUE ? j2 == -9223372036854775807L || j < j2 : j < j3;
    }

    /* renamed from: a */
    public int m18255a(long j, long j2) {
        if (j != Long.MIN_VALUE) {
            if (j2 != -9223372036854775807L && j >= j2) {
                return -1;
            }
            int i = 0;
            while (true) {
                long[] jArr = this.f9648d;
                if (i >= jArr.length || jArr[i] == Long.MIN_VALUE || (j < jArr[i] && this.f9649e[i].m18250c())) {
                    break;
                }
                i++;
            }
            if (i >= this.f9648d.length) {
                return -1;
            }
            return i;
        }
        return -1;
    }

    /* renamed from: b */
    public int m18254b(long j, long j2) {
        int length = this.f9648d.length - 1;
        while (length >= 0 && m18253c(j, j2, length)) {
            length--;
        }
        if (length < 0 || !this.f9649e[length].m18250c()) {
            return -1;
        }
        return length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2270a.class != obj.getClass()) {
            return false;
        }
        C2270a c2270a = (C2270a) obj;
        return C2476p0.m17401b(this.f9646b, c2270a.f9646b) && this.f9647c == c2270a.f9647c && this.f9650f == c2270a.f9650f && this.f9651g == c2270a.f9651g && Arrays.equals(this.f9648d, c2270a.f9648d) && Arrays.equals(this.f9649e, c2270a.f9649e);
    }

    public int hashCode() {
        int i = this.f9647c * 31;
        Object obj = this.f9646b;
        return ((((((((i + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f9650f)) * 31) + ((int) this.f9651g)) * 31) + Arrays.hashCode(this.f9648d)) * 31) + Arrays.hashCode(this.f9649e);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f9646b);
        sb.append(", adResumePositionUs=");
        sb.append(this.f9650f);
        sb.append(", adGroups=[");
        for (int i = 0; i < this.f9649e.length; i++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f9648d[i]);
            sb.append(", ads=[");
            for (int i2 = 0; i2 < this.f9649e[i].f9654c.length; i2++) {
                sb.append("ad(state=");
                int i3 = this.f9649e[i].f9654c[i2];
                sb.append(i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? '?' : '!' : 'P' : 'S' : 'R' : '_');
                sb.append(", durationUs=");
                sb.append(this.f9649e[i].f9655d[i2]);
                sb.append(')');
                if (i2 < this.f9649e[i].f9654c.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < this.f9649e.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
