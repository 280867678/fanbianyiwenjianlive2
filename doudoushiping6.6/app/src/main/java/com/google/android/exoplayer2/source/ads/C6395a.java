package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.support.annotation.AbstractC0236j;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.util.C6808a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.source.ads.a */
/* loaded from: classes4.dex */
public final class C6395a {

    /* renamed from: a */
    public static final int f20073a = 0;

    /* renamed from: b */
    public static final int f20074b = 1;

    /* renamed from: c */
    public static final int f20075c = 2;

    /* renamed from: d */
    public static final int f20076d = 3;

    /* renamed from: e */
    public static final int f20077e = 4;

    /* renamed from: f */
    public static final C6395a f20078f = new C6395a(new long[0]);

    /* renamed from: g */
    public final int f20079g;

    /* renamed from: h */
    public final long[] f20080h;

    /* renamed from: i */
    public final C6396a[] f20081i;

    /* renamed from: j */
    public final long f20082j;

    /* renamed from: k */
    public final long f20083k;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.source.ads.a$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC6397b {
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.a$a */
    /* loaded from: classes4.dex */
    public static final class C6396a {

        /* renamed from: a */
        public final int f20084a;

        /* renamed from: b */
        public final Uri[] f20085b;

        /* renamed from: c */
        public final int[] f20086c;

        /* renamed from: d */
        public final long[] f20087d;

        public C6396a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        private C6396a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            C6808a.m47824a(iArr.length == uriArr.length);
            this.f20084a = i;
            this.f20086c = iArr;
            this.f20085b = uriArr;
            this.f20087d = jArr;
        }

        /* renamed from: a */
        public int m49536a() {
            return m49535a(-1);
        }

        /* renamed from: a */
        public int m49535a(int i) {
            int i2 = i + 1;
            while (true) {
                int[] iArr = this.f20086c;
                if (i2 >= iArr.length || iArr[i2] == 0 || iArr[i2] == 1) {
                    break;
                }
                i2++;
            }
            return i2;
        }

        /* renamed from: b */
        public boolean m49529b() {
            return this.f20084a == -1 || m49536a() < this.f20084a;
        }

        @AbstractC0236j
        /* renamed from: b */
        public C6396a m49528b(int i) {
            C6808a.m47824a(this.f20084a == -1 && this.f20086c.length <= i);
            return new C6396a(i, m49532a(this.f20086c, i), (Uri[]) Arrays.copyOf(this.f20085b, i), m49530a(this.f20087d, i));
        }

        @AbstractC0236j
        /* renamed from: a */
        public C6396a m49533a(Uri uri, int i) {
            int i2 = this.f20084a;
            boolean z = false;
            C6808a.m47824a(i2 == -1 || i < i2);
            int[] a = m49532a(this.f20086c, i + 1);
            if (a[i] == 0) {
                z = true;
            }
            C6808a.m47824a(z);
            long[] jArr = this.f20087d;
            if (jArr.length != a.length) {
                jArr = m49530a(jArr, a.length);
            }
            Uri[] uriArr = (Uri[]) Arrays.copyOf(this.f20085b, a.length);
            uriArr[i] = uri;
            a[i] = 1;
            return new C6396a(this.f20084a, a, uriArr, jArr);
        }

        @AbstractC0236j
        /* renamed from: a */
        public C6396a m49534a(int i, int i2) {
            int i3 = this.f20084a;
            boolean z = false;
            C6808a.m47824a(i3 == -1 || i2 < i3);
            int[] a = m49532a(this.f20086c, i2 + 1);
            if (a[i2] == 0 || a[i2] == 1 || a[i2] == i) {
                z = true;
            }
            C6808a.m47824a(z);
            long[] jArr = this.f20087d;
            if (jArr.length != a.length) {
                jArr = m49530a(jArr, a.length);
            }
            Uri[] uriArr = this.f20085b;
            if (uriArr.length != a.length) {
                uriArr = (Uri[]) Arrays.copyOf(uriArr, a.length);
            }
            a[i2] = i;
            return new C6396a(this.f20084a, a, uriArr, jArr);
        }

        @AbstractC0236j
        /* renamed from: a */
        public C6396a m49531a(long[] jArr) {
            C6808a.m47824a(this.f20084a == -1 || jArr.length <= this.f20085b.length);
            int length = jArr.length;
            Uri[] uriArr = this.f20085b;
            if (length < uriArr.length) {
                jArr = m49530a(jArr, uriArr.length);
            }
            return new C6396a(this.f20084a, this.f20086c, this.f20085b, jArr);
        }

        @AbstractC0236j
        /* renamed from: c */
        public C6396a m49527c() {
            if (this.f20084a == -1) {
                return new C6396a(0, new int[0], new Uri[0], new long[0]);
            }
            int[] iArr = this.f20086c;
            int length = iArr.length;
            int[] copyOf = Arrays.copyOf(iArr, length);
            for (int i = 0; i < length; i++) {
                if (copyOf[i] == 1 || copyOf[i] == 0) {
                    copyOf[i] = 2;
                }
            }
            return new C6396a(length, copyOf, this.f20085b, this.f20087d);
        }

        @AbstractC0236j
        /* renamed from: a */
        private static int[] m49532a(int[] iArr, int i) {
            int length = iArr.length;
            int max = Math.max(i, length);
            int[] copyOf = Arrays.copyOf(iArr, max);
            Arrays.fill(copyOf, length, max, 0);
            return copyOf;
        }

        @AbstractC0236j
        /* renamed from: a */
        private static long[] m49530a(long[] jArr, int i) {
            int length = jArr.length;
            int max = Math.max(i, length);
            long[] copyOf = Arrays.copyOf(jArr, max);
            Arrays.fill(copyOf, length, max, (long) C6011c.f17743b);
            return copyOf;
        }
    }

    public C6395a(long... jArr) {
        int length = jArr.length;
        this.f20079g = length;
        this.f20080h = Arrays.copyOf(jArr, length);
        this.f20081i = new C6396a[length];
        for (int i = 0; i < length; i++) {
            this.f20081i[i] = new C6396a();
        }
        this.f20082j = 0L;
        this.f20083k = C6011c.f17743b;
    }

    private C6395a(long[] jArr, C6396a[] aVarArr, long j, long j2) {
        this.f20079g = aVarArr.length;
        this.f20080h = jArr;
        this.f20081i = aVarArr;
        this.f20082j = j;
        this.f20083k = j2;
    }

    /* renamed from: a */
    public int m49544a(long j) {
        int length = this.f20080h.length - 1;
        while (length >= 0) {
            long[] jArr = this.f20080h;
            if (jArr[length] != Long.MIN_VALUE && jArr[length] <= j) {
                break;
            }
            length--;
        }
        if (length < 0 || !this.f20081i[length].m49529b()) {
            return -1;
        }
        return length;
    }

    /* renamed from: b */
    public int m49541b(long j) {
        int i = 0;
        while (true) {
            long[] jArr = this.f20080h;
            if (i >= jArr.length || jArr[i] == Long.MIN_VALUE || (j < jArr[i] && this.f20081i[i].m49529b())) {
                break;
            }
            i++;
        }
        if (i < this.f20080h.length) {
            return i;
        }
        return -1;
    }

    @AbstractC0236j
    /* renamed from: a */
    public C6395a m49546a(int i, int i2) {
        C6808a.m47824a(i2 > 0);
        if (this.f20081i[i].f20084a == i2) {
            return this;
        }
        C6396a[] aVarArr = this.f20081i;
        C6396a[] aVarArr2 = (C6396a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = this.f20081i[i].m49528b(i2);
        return new C6395a(this.f20080h, aVarArr2, this.f20082j, this.f20083k);
    }

    @AbstractC0236j
    /* renamed from: a */
    public C6395a m49545a(int i, int i2, Uri uri) {
        C6396a[] aVarArr = this.f20081i;
        C6396a[] aVarArr2 = (C6396a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m49533a(uri, i2);
        return new C6395a(this.f20080h, aVarArr2, this.f20082j, this.f20083k);
    }

    @AbstractC0236j
    /* renamed from: b */
    public C6395a m49542b(int i, int i2) {
        C6396a[] aVarArr = this.f20081i;
        C6396a[] aVarArr2 = (C6396a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m49534a(3, i2);
        return new C6395a(this.f20080h, aVarArr2, this.f20082j, this.f20083k);
    }

    @AbstractC0236j
    /* renamed from: c */
    public C6395a m49540c(int i, int i2) {
        C6396a[] aVarArr = this.f20081i;
        C6396a[] aVarArr2 = (C6396a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m49534a(2, i2);
        return new C6395a(this.f20080h, aVarArr2, this.f20082j, this.f20083k);
    }

    @AbstractC0236j
    /* renamed from: d */
    public C6395a m49538d(int i, int i2) {
        C6396a[] aVarArr = this.f20081i;
        C6396a[] aVarArr2 = (C6396a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m49534a(4, i2);
        return new C6395a(this.f20080h, aVarArr2, this.f20082j, this.f20083k);
    }

    @AbstractC0236j
    /* renamed from: a */
    public C6395a m49547a(int i) {
        C6396a[] aVarArr = this.f20081i;
        C6396a[] aVarArr2 = (C6396a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m49527c();
        return new C6395a(this.f20080h, aVarArr2, this.f20082j, this.f20083k);
    }

    @AbstractC0236j
    /* renamed from: a */
    public C6395a m49543a(long[][] jArr) {
        C6396a[] aVarArr = this.f20081i;
        C6396a[] aVarArr2 = (C6396a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        for (int i = 0; i < this.f20079g; i++) {
            aVarArr2[i] = aVarArr2[i].m49531a(jArr[i]);
        }
        return new C6395a(this.f20080h, aVarArr2, this.f20082j, this.f20083k);
    }

    @AbstractC0236j
    /* renamed from: c */
    public C6395a m49539c(long j) {
        return this.f20082j == j ? this : new C6395a(this.f20080h, this.f20081i, j, this.f20083k);
    }

    @AbstractC0236j
    /* renamed from: d */
    public C6395a m49537d(long j) {
        return this.f20083k == j ? this : new C6395a(this.f20080h, this.f20081i, this.f20082j, j);
    }
}
