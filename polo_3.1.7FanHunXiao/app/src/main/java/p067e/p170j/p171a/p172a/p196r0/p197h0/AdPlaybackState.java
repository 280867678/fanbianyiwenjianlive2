package p067e.p170j.p171a.p172a.p196r0.p197h0;

import android.net.Uri;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.h0.a */
/* loaded from: classes.dex */
public final class AdPlaybackState {

    /* renamed from: f */
    public static final AdPlaybackState f14961f = new AdPlaybackState(new long[0]);

    /* renamed from: a */
    public final int f14962a;

    /* renamed from: b */
    public final long[] f14963b;

    /* renamed from: c */
    public final C4499a[] f14964c;

    /* renamed from: d */
    public final long f14965d;

    /* renamed from: e */
    public final long f14966e;

    /* compiled from: AdPlaybackState.java */
    /* renamed from: e.j.a.a.r0.h0.a$a */
    /* loaded from: classes.dex */
    public static final class C4499a {

        /* renamed from: a */
        public final int f14967a;

        /* renamed from: b */
        public final Uri[] f14968b;

        /* renamed from: c */
        public final int[] f14969c;

        /* renamed from: d */
        public final long[] f14970d;

        public C4499a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        /* renamed from: a */
        public int m7573a() {
            return m7572a(-1);
        }

        /* renamed from: b */
        public boolean m7571b() {
            return this.f14967a == -1 || m7573a() < this.f14967a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C4499a.class != obj.getClass()) {
                return false;
            }
            C4499a aVar = (C4499a) obj;
            return this.f14967a == aVar.f14967a && Arrays.equals(this.f14968b, aVar.f14968b) && Arrays.equals(this.f14969c, aVar.f14969c) && Arrays.equals(this.f14970d, aVar.f14970d);
        }

        public int hashCode() {
            return (((((this.f14967a * 31) + Arrays.hashCode(this.f14968b)) * 31) + Arrays.hashCode(this.f14969c)) * 31) + Arrays.hashCode(this.f14970d);
        }

        public C4499a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            Assertions.m6343a(iArr.length == uriArr.length);
            this.f14967a = i;
            this.f14969c = iArr;
            this.f14968b = uriArr;
            this.f14970d = jArr;
        }

        /* renamed from: a */
        public int m7572a(int i) {
            int i2 = i + 1;
            while (true) {
                int[] iArr = this.f14969c;
                if (i2 >= iArr.length || iArr[i2] == 0 || iArr[i2] == 1) {
                    break;
                }
                i2++;
            }
            return i2;
        }
    }

    public AdPlaybackState(long... jArr) {
        int length = jArr.length;
        this.f14962a = length;
        this.f14963b = Arrays.copyOf(jArr, length);
        this.f14964c = new C4499a[length];
        for (int i = 0; i < length; i++) {
            this.f14964c[i] = new C4499a();
        }
        this.f14965d = 0L;
        this.f14966e = -9223372036854775807L;
    }

    /* renamed from: a */
    public int m7576a(long j) {
        int i = 0;
        while (true) {
            long[] jArr = this.f14963b;
            if (i >= jArr.length || jArr[i] == Long.MIN_VALUE || (j < jArr[i] && this.f14964c[i].m7571b())) {
                break;
            }
            i++;
        }
        if (i < this.f14963b.length) {
            return i;
        }
        return -1;
    }

    /* renamed from: b */
    public int m7574b(long j) {
        int length = this.f14963b.length - 1;
        while (length >= 0 && m7575a(j, length)) {
            length--;
        }
        if (length < 0 || !this.f14964c[length].m7571b()) {
            return -1;
        }
        return length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AdPlaybackState.class != obj.getClass()) {
            return false;
        }
        AdPlaybackState aVar = (AdPlaybackState) obj;
        return this.f14962a == aVar.f14962a && this.f14965d == aVar.f14965d && this.f14966e == aVar.f14966e && Arrays.equals(this.f14963b, aVar.f14963b) && Arrays.equals(this.f14964c, aVar.f14964c);
    }

    public int hashCode() {
        return (((((((this.f14962a * 31) + ((int) this.f14965d)) * 31) + ((int) this.f14966e)) * 31) + Arrays.hashCode(this.f14963b)) * 31) + Arrays.hashCode(this.f14964c);
    }

    /* renamed from: a */
    public final boolean m7575a(long j, int i) {
        long j2 = this.f14963b[i];
        if (j2 != Long.MIN_VALUE) {
            return j < j2;
        }
        long j3 = this.f14966e;
        return j3 == -9223372036854775807L || j < j3;
    }
}
