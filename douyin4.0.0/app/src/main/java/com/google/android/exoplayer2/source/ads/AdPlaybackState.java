package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import androidx.annotation.CheckResult;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AdPlaybackState {

    /* renamed from: a */
    public static final int f17915a = 0;

    /* renamed from: b */
    public static final int f17916b = 1;

    /* renamed from: c */
    public static final int f17917c = 2;

    /* renamed from: d */
    public static final int f17918d = 3;

    /* renamed from: e */
    public static final int f17919e = 4;

    /* renamed from: f */
    public static final AdPlaybackState f17920f = new AdPlaybackState(new long[0]);

    /* renamed from: g */
    public final int f17921g;

    /* renamed from: h */
    public final long[] f17922h;

    /* renamed from: i */
    public final C2645a[] f17923i;

    /* renamed from: j */
    public final long f17924j;

    /* renamed from: k */
    public final long f17925k;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AdState {
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.AdPlaybackState$a */
    /* loaded from: classes.dex */
    public static final class C2645a {

        /* renamed from: a */
        public final int f17926a;

        /* renamed from: b */
        public final Uri[] f17927b;

        /* renamed from: c */
        public final int[] f17928c;

        /* renamed from: d */
        public final long[] f17929d;

        public C2645a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        private C2645a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            Assertions.m22987a(iArr.length == uriArr.length);
            this.f17926a = i;
            this.f17928c = iArr;
            this.f17927b = uriArr;
            this.f17929d = jArr;
        }

        /* renamed from: a */
        public int m24719a() {
            return m24718a(-1);
        }

        /* renamed from: a */
        public int m24718a(int i) {
            int i2 = i + 1;
            while (true) {
                int[] iArr = this.f17928c;
                if (i2 >= iArr.length || iArr[i2] == 0 || iArr[i2] == 1) {
                    break;
                }
                i2++;
            }
            return i2;
        }

        /* renamed from: b */
        public boolean m24712b() {
            return this.f17926a == -1 || m24719a() < this.f17926a;
        }

        @CheckResult
        /* renamed from: b */
        public C2645a m24711b(int i) {
            Assertions.m22987a(this.f17926a == -1 && this.f17928c.length <= i);
            return new C2645a(i, m24715a(this.f17928c, i), (Uri[]) Arrays.copyOf(this.f17927b, i), m24713a(this.f17929d, i));
        }

        @CheckResult
        /* renamed from: a */
        public C2645a m24716a(Uri uri, int i) {
            int i2 = this.f17926a;
            boolean z = false;
            Assertions.m22987a(i2 == -1 || i < i2);
            int[] a = m24715a(this.f17928c, i + 1);
            if (a[i] == 0) {
                z = true;
            }
            Assertions.m22987a(z);
            long[] jArr = this.f17929d;
            if (jArr.length != a.length) {
                jArr = m24713a(jArr, a.length);
            }
            Uri[] uriArr = (Uri[]) Arrays.copyOf(this.f17927b, a.length);
            uriArr[i] = uri;
            a[i] = 1;
            return new C2645a(this.f17926a, a, uriArr, jArr);
        }

        @CheckResult
        /* renamed from: a */
        public C2645a m24717a(int i, int i2) {
            int i3 = this.f17926a;
            boolean z = false;
            Assertions.m22987a(i3 == -1 || i2 < i3);
            int[] a = m24715a(this.f17928c, i2 + 1);
            if (a[i2] == 0 || a[i2] == 1 || a[i2] == i) {
                z = true;
            }
            Assertions.m22987a(z);
            long[] jArr = this.f17929d;
            if (jArr.length != a.length) {
                jArr = m24713a(jArr, a.length);
            }
            Uri[] uriArr = this.f17927b;
            if (uriArr.length != a.length) {
                uriArr = (Uri[]) Arrays.copyOf(uriArr, a.length);
            }
            a[i2] = i;
            return new C2645a(this.f17926a, a, uriArr, jArr);
        }

        @CheckResult
        /* renamed from: a */
        public C2645a m24714a(long[] jArr) {
            Assertions.m22987a(this.f17926a == -1 || jArr.length <= this.f17927b.length);
            int length = jArr.length;
            Uri[] uriArr = this.f17927b;
            if (length < uriArr.length) {
                jArr = m24713a(jArr, uriArr.length);
            }
            return new C2645a(this.f17926a, this.f17928c, this.f17927b, jArr);
        }

        @CheckResult
        /* renamed from: c */
        public C2645a m24710c() {
            if (this.f17926a == -1) {
                return new C2645a(0, new int[0], new Uri[0], new long[0]);
            }
            int[] iArr = this.f17928c;
            int length = iArr.length;
            int[] copyOf = Arrays.copyOf(iArr, length);
            for (int i = 0; i < length; i++) {
                if (copyOf[i] == 1 || copyOf[i] == 0) {
                    copyOf[i] = 2;
                }
            }
            return new C2645a(length, copyOf, this.f17927b, this.f17929d);
        }

        @CheckResult
        /* renamed from: a */
        private static int[] m24715a(int[] iArr, int i) {
            int length = iArr.length;
            int max = Math.max(i, length);
            int[] copyOf = Arrays.copyOf(iArr, max);
            Arrays.fill(copyOf, length, max, 0);
            return copyOf;
        }

        @CheckResult
        /* renamed from: a */
        private static long[] m24713a(long[] jArr, int i) {
            int length = jArr.length;
            int max = Math.max(i, length);
            long[] copyOf = Arrays.copyOf(jArr, max);
            Arrays.fill(copyOf, length, max, (long) C2423C.f15137b);
            return copyOf;
        }
    }

    public AdPlaybackState(long... jArr) {
        int length = jArr.length;
        this.f17921g = length;
        this.f17922h = Arrays.copyOf(jArr, length);
        this.f17923i = new C2645a[length];
        for (int i = 0; i < length; i++) {
            this.f17923i[i] = new C2645a();
        }
        this.f17924j = 0L;
        this.f17925k = C2423C.f15137b;
    }

    private AdPlaybackState(long[] jArr, C2645a[] aVarArr, long j, long j2) {
        this.f17921g = aVarArr.length;
        this.f17922h = jArr;
        this.f17923i = aVarArr;
        this.f17924j = j;
        this.f17925k = j2;
    }

    /* renamed from: a */
    public int m24727a(long j) {
        int length = this.f17922h.length - 1;
        while (length >= 0) {
            long[] jArr = this.f17922h;
            if (jArr[length] != Long.MIN_VALUE && jArr[length] <= j) {
                break;
            }
            length--;
        }
        if (length < 0 || !this.f17923i[length].m24712b()) {
            return -1;
        }
        return length;
    }

    /* renamed from: b */
    public int m24724b(long j) {
        int i = 0;
        while (true) {
            long[] jArr = this.f17922h;
            if (i >= jArr.length || jArr[i] == Long.MIN_VALUE || (j < jArr[i] && this.f17923i[i].m24712b())) {
                break;
            }
            i++;
        }
        if (i < this.f17922h.length) {
            return i;
        }
        return -1;
    }

    @CheckResult
    /* renamed from: a */
    public AdPlaybackState m24729a(int i, int i2) {
        Assertions.m22987a(i2 > 0);
        if (this.f17923i[i].f17926a == i2) {
            return this;
        }
        C2645a[] aVarArr = this.f17923i;
        C2645a[] aVarArr2 = (C2645a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = this.f17923i[i].m24711b(i2);
        return new AdPlaybackState(this.f17922h, aVarArr2, this.f17924j, this.f17925k);
    }

    @CheckResult
    /* renamed from: a */
    public AdPlaybackState m24728a(int i, int i2, Uri uri) {
        C2645a[] aVarArr = this.f17923i;
        C2645a[] aVarArr2 = (C2645a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m24716a(uri, i2);
        return new AdPlaybackState(this.f17922h, aVarArr2, this.f17924j, this.f17925k);
    }

    @CheckResult
    /* renamed from: b */
    public AdPlaybackState m24725b(int i, int i2) {
        C2645a[] aVarArr = this.f17923i;
        C2645a[] aVarArr2 = (C2645a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m24717a(3, i2);
        return new AdPlaybackState(this.f17922h, aVarArr2, this.f17924j, this.f17925k);
    }

    @CheckResult
    /* renamed from: c */
    public AdPlaybackState m24723c(int i, int i2) {
        C2645a[] aVarArr = this.f17923i;
        C2645a[] aVarArr2 = (C2645a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m24717a(2, i2);
        return new AdPlaybackState(this.f17922h, aVarArr2, this.f17924j, this.f17925k);
    }

    @CheckResult
    /* renamed from: d */
    public AdPlaybackState m24721d(int i, int i2) {
        C2645a[] aVarArr = this.f17923i;
        C2645a[] aVarArr2 = (C2645a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m24717a(4, i2);
        return new AdPlaybackState(this.f17922h, aVarArr2, this.f17924j, this.f17925k);
    }

    @CheckResult
    /* renamed from: a */
    public AdPlaybackState m24730a(int i) {
        C2645a[] aVarArr = this.f17923i;
        C2645a[] aVarArr2 = (C2645a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m24710c();
        return new AdPlaybackState(this.f17922h, aVarArr2, this.f17924j, this.f17925k);
    }

    @CheckResult
    /* renamed from: a */
    public AdPlaybackState m24726a(long[][] jArr) {
        C2645a[] aVarArr = this.f17923i;
        C2645a[] aVarArr2 = (C2645a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        for (int i = 0; i < this.f17921g; i++) {
            aVarArr2[i] = aVarArr2[i].m24714a(jArr[i]);
        }
        return new AdPlaybackState(this.f17922h, aVarArr2, this.f17924j, this.f17925k);
    }

    @CheckResult
    /* renamed from: c */
    public AdPlaybackState m24722c(long j) {
        return this.f17924j == j ? this : new AdPlaybackState(this.f17922h, this.f17923i, j, this.f17925k);
    }

    @CheckResult
    /* renamed from: d */
    public AdPlaybackState m24720d(long j) {
        return this.f17925k == j ? this : new AdPlaybackState(this.f17922h, this.f17923i, this.f17924j, j);
    }
}
