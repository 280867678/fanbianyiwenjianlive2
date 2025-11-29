package p063c.p118i.p119a.p120a.p151m2.p152u0;

import android.net.Uri;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.m2.u0.a */
/* loaded from: classes.dex */
public final class C2252a {

    /* renamed from: a */
    public static final C2252a f9639a = new C2252a(null, new long[0], null, 0, -9223372036854775807L);

    /* renamed from: b */
    public final Object f9640b;

    /* renamed from: c */
    public final int f9641c;

    /* renamed from: d */
    public final long[] f9642d;

    /* renamed from: e */
    public final C2253a[] f9643e;

    /* renamed from: f */
    public final long f9644f;

    /* renamed from: g */
    public final long f9645g;

    /* renamed from: c.i.a.a.m2.u0.a$a */
    /* loaded from: classes.dex */
    public static final class C2253a {

        /* renamed from: a */
        public final int f9646a;

        /* renamed from: b */
        public final Uri[] f9647b;

        /* renamed from: c */
        public final int[] f9648c;

        /* renamed from: d */
        public final long[] f9649d;

        public C2253a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        private C2253a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            C2427f.m11762a(iArr.length == uriArr.length);
            this.f9646a = i;
            this.f9648c = iArr;
            this.f9647b = uriArr;
            this.f9649d = jArr;
        }

        /* renamed from: a */
        public int mo8479a() {
            return mo8480b(-1);
        }

        /* renamed from: b */
        public int mo8480b(int i) {
            int i2 = i + 1;
            while (true) {
                int[] iArr = this.f9648c;
                if (i2 >= iArr.length || iArr[i2] == 0 || iArr[i2] == 1) {
                    break;
                }
                i2++;
            }
            return i2;
        }

        /* renamed from: c */
        public boolean mo8481c() {
            return this.f9646a == -1 || mo8479a() < this.f9646a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2253a.class != obj.getClass()) {
                return false;
            }
            C2253a c2253a = (C2253a) obj;
            return this.f9646a == c2253a.f9646a && Arrays.equals(this.f9647b, c2253a.f9647b) && Arrays.equals(this.f9648c, c2253a.f9648c) && Arrays.equals(this.f9649d, c2253a.f9649d);
        }

        public int hashCode() {
            return (((((this.f9646a * 31) + Arrays.hashCode(this.f9647b)) * 31) + Arrays.hashCode(this.f9648c)) * 31) + Arrays.hashCode(this.f9649d);
        }
    }

    private C2252a(Object obj, long[] jArr, C2253a[] c2253aArr, long j, long j2) {
        this.f9640b = obj;
        this.f9642d = jArr;
        this.f9644f = j;
        this.f9645g = j2;
        int length = jArr.length;
        this.f9641c = length;
        if (c2253aArr == null) {
            c2253aArr = new C2253a[length];
            for (int i = 0; i < this.f9641c; i++) {
                c2253aArr[i] = new C2253a();
            }
        }
        this.f9643e = c2253aArr;
    }

    /* renamed from: c */
    private boolean m10843c(long j, long j2, int i) {
        if (j == Long.MIN_VALUE) {
            return false;
        }
        long j3 = this.f9642d[i];
        return j3 == Long.MIN_VALUE ? j2 == -9223372036854775807L || j < j2 : j < j3;
    }

    /* renamed from: a */
    public int mo8474a(long j, long j2) {
        if (j != Long.MIN_VALUE) {
            if (j2 != -9223372036854775807L && j >= j2) {
                return -1;
            }
            int i = 0;
            while (true) {
                long[] jArr = this.f9642d;
                if (i >= jArr.length || jArr[i] == Long.MIN_VALUE || (j < jArr[i] && this.f9643e[i].mo8481c())) {
                    break;
                }
                i++;
            }
            if (i >= this.f9642d.length) {
                return -1;
            }
            return i;
        }
        return -1;
    }

    /* renamed from: b */
    public int mo8475b(long j, long j2) {
        int length = this.f9642d.length - 1;
        while (length >= 0 && m10843c(j, j2, length)) {
            length--;
        }
        if (length < 0 || !this.f9643e[length].mo8481c()) {
            return -1;
        }
        return length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2252a.class != obj.getClass()) {
            return false;
        }
        C2252a c2252a = (C2252a) obj;
        return C2458p0.m11948b(this.f9640b, c2252a.f9640b) && this.f9641c == c2252a.f9641c && this.f9644f == c2252a.f9644f && this.f9645g == c2252a.f9645g && Arrays.equals(this.f9642d, c2252a.f9642d) && Arrays.equals(this.f9643e, c2252a.f9643e);
    }

    public int hashCode() {
        int i = this.f9641c * 31;
        Object obj = this.f9640b;
        return ((((((((i + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f9644f)) * 31) + ((int) this.f9645g)) * 31) + Arrays.hashCode(this.f9642d)) * 31) + Arrays.hashCode(this.f9643e);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f9640b);
        sb.append(", adResumePositionUs=");
        sb.append(this.f9644f);
        sb.append(", adGroups=[");
        for (int i = 0; i < this.f9643e.length; i++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f9642d[i]);
            sb.append(", ads=[");
            for (int i2 = 0; i2 < this.f9643e[i].f9648c.length; i2++) {
                sb.append("ad(state=");
                int i3 = this.f9643e[i].f9648c[i2];
                sb.append(i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? '?' : '!' : 'P' : 'S' : 'R' : '_');
                sb.append(", durationUs=");
                sb.append(this.f9643e[i].f9649d[i2]);
                sb.append(')');
                if (i2 < this.f9643e[i].f9648c.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < this.f9643e.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
