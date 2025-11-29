package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import androidx.annotation.CheckResult;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AdPlaybackState {

    /* renamed from: a */
    public static final int f15889a = 0;

    /* renamed from: b */
    public static final int f15890b = 1;

    /* renamed from: c */
    public static final int f15891c = 2;

    /* renamed from: d */
    public static final int f15892d = 3;

    /* renamed from: e */
    public static final int f15893e = 4;

    /* renamed from: f */
    public static final AdPlaybackState f15894f = new AdPlaybackState(new long[0]);

    /* renamed from: g */
    public final int f15895g;

    /* renamed from: h */
    public final long[] f15896h;

    /* renamed from: i */
    public final C2283a[] f15897i;

    /* renamed from: j */
    public final long f15898j;

    /* renamed from: k */
    public final long f15899k;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AdState {
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.AdPlaybackState$a */
    /* loaded from: classes.dex */
    public static final class C2283a {

        /* renamed from: a */
        public final int f15900a;

        /* renamed from: b */
        public final Uri[] f15901b;

        /* renamed from: c */
        public final int[] f15902c;

        /* renamed from: d */
        public final long[] f15903d;

        public C2283a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        private C2283a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            Assertions.m20402a(iArr.length == uriArr.length);
            this.f15900a = i;
            this.f15902c = iArr;
            this.f15901b = uriArr;
            this.f15903d = jArr;
        }

        /* renamed from: a */
        public int m22134a() {
            return m22133a(-1);
        }

        /* renamed from: a */
        public int m22133a(int i) {
            int i2 = i + 1;
            while (true) {
                int[] iArr = this.f15902c;
                if (i2 >= iArr.length || iArr[i2] == 0 || iArr[i2] == 1) {
                    break;
                }
                i2++;
            }
            return i2;
        }

        /* renamed from: b */
        public boolean m22127b() {
            return this.f15900a == -1 || m22134a() < this.f15900a;
        }

        @CheckResult
        /* renamed from: b */
        public C2283a m22126b(int i) {
            Assertions.m20402a(this.f15900a == -1 && this.f15902c.length <= i);
            return new C2283a(i, m22130a(this.f15902c, i), (Uri[]) Arrays.copyOf(this.f15901b, i), m22128a(this.f15903d, i));
        }

        @CheckResult
        /* renamed from: a */
        public C2283a m22131a(Uri uri, int i) {
            int i2 = this.f15900a;
            boolean z = false;
            Assertions.m20402a(i2 == -1 || i < i2);
            int[] a = m22130a(this.f15902c, i + 1);
            if (a[i] == 0) {
                z = true;
            }
            Assertions.m20402a(z);
            long[] jArr = this.f15903d;
            if (jArr.length != a.length) {
                jArr = m22128a(jArr, a.length);
            }
            Uri[] uriArr = (Uri[]) Arrays.copyOf(this.f15901b, a.length);
            uriArr[i] = uri;
            a[i] = 1;
            return new C2283a(this.f15900a, a, uriArr, jArr);
        }

        @CheckResult
        /* renamed from: a */
        public C2283a m22132a(int i, int i2) {
            int i3 = this.f15900a;
            boolean z = false;
            Assertions.m20402a(i3 == -1 || i2 < i3);
            int[] a = m22130a(this.f15902c, i2 + 1);
            if (a[i2] == 0 || a[i2] == 1 || a[i2] == i) {
                z = true;
            }
            Assertions.m20402a(z);
            long[] jArr = this.f15903d;
            if (jArr.length != a.length) {
                jArr = m22128a(jArr, a.length);
            }
            Uri[] uriArr = this.f15901b;
            if (uriArr.length != a.length) {
                uriArr = (Uri[]) Arrays.copyOf(uriArr, a.length);
            }
            a[i2] = i;
            return new C2283a(this.f15900a, a, uriArr, jArr);
        }

        @CheckResult
        /* renamed from: a */
        public C2283a m22129a(long[] jArr) {
            Assertions.m20402a(this.f15900a == -1 || jArr.length <= this.f15901b.length);
            int length = jArr.length;
            Uri[] uriArr = this.f15901b;
            if (length < uriArr.length) {
                jArr = m22128a(jArr, uriArr.length);
            }
            return new C2283a(this.f15900a, this.f15902c, this.f15901b, jArr);
        }

        @CheckResult
        /* renamed from: c */
        public C2283a m22125c() {
            if (this.f15900a == -1) {
                return new C2283a(0, new int[0], new Uri[0], new long[0]);
            }
            int[] iArr = this.f15902c;
            int length = iArr.length;
            int[] copyOf = Arrays.copyOf(iArr, length);
            for (int i = 0; i < length; i++) {
                if (copyOf[i] == 1 || copyOf[i] == 0) {
                    copyOf[i] = 2;
                }
            }
            return new C2283a(length, copyOf, this.f15901b, this.f15903d);
        }

        @CheckResult
        /* renamed from: a */
        private static int[] m22130a(int[] iArr, int i) {
            int length = iArr.length;
            int max = Math.max(i, length);
            int[] copyOf = Arrays.copyOf(iArr, max);
            Arrays.fill(copyOf, length, max, 0);
            return copyOf;
        }

        @CheckResult
        /* renamed from: a */
        private static long[] m22128a(long[] jArr, int i) {
            int length = jArr.length;
            int max = Math.max(i, length);
            long[] copyOf = Arrays.copyOf(jArr, max);
            Arrays.fill(copyOf, length, max, (long) C2061C.f13111b);
            return copyOf;
        }
    }

    public AdPlaybackState(long... jArr) {
        int length = jArr.length;
        this.f15895g = length;
        this.f15896h = Arrays.copyOf(jArr, length);
        this.f15897i = new C2283a[length];
        for (int i = 0; i < length; i++) {
            this.f15897i[i] = new C2283a();
        }
        this.f15898j = 0L;
        this.f15899k = C2061C.f13111b;
    }

    private AdPlaybackState(long[] jArr, C2283a[] aVarArr, long j, long j2) {
        this.f15895g = aVarArr.length;
        this.f15896h = jArr;
        this.f15897i = aVarArr;
        this.f15898j = j;
        this.f15899k = j2;
    }

    /* renamed from: a */
    public int m22142a(long j) {
        int length = this.f15896h.length - 1;
        while (length >= 0) {
            long[] jArr = this.f15896h;
            if (jArr[length] != Long.MIN_VALUE && jArr[length] <= j) {
                break;
            }
            length--;
        }
        if (length < 0 || !this.f15897i[length].m22127b()) {
            return -1;
        }
        return length;
    }

    /* renamed from: b */
    public int m22139b(long j) {
        int i = 0;
        while (true) {
            long[] jArr = this.f15896h;
            if (i >= jArr.length || jArr[i] == Long.MIN_VALUE || (j < jArr[i] && this.f15897i[i].m22127b())) {
                break;
            }
            i++;
        }
        if (i < this.f15896h.length) {
            return i;
        }
        return -1;
    }

    @CheckResult
    /* renamed from: a */
    public AdPlaybackState m22144a(int i, int i2) {
        Assertions.m20402a(i2 > 0);
        if (this.f15897i[i].f15900a == i2) {
            return this;
        }
        C2283a[] aVarArr = this.f15897i;
        C2283a[] aVarArr2 = (C2283a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = this.f15897i[i].m22126b(i2);
        return new AdPlaybackState(this.f15896h, aVarArr2, this.f15898j, this.f15899k);
    }

    @CheckResult
    /* renamed from: a */
    public AdPlaybackState m22143a(int i, int i2, Uri uri) {
        C2283a[] aVarArr = this.f15897i;
        C2283a[] aVarArr2 = (C2283a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m22131a(uri, i2);
        return new AdPlaybackState(this.f15896h, aVarArr2, this.f15898j, this.f15899k);
    }

    @CheckResult
    /* renamed from: b */
    public AdPlaybackState m22140b(int i, int i2) {
        C2283a[] aVarArr = this.f15897i;
        C2283a[] aVarArr2 = (C2283a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m22132a(3, i2);
        return new AdPlaybackState(this.f15896h, aVarArr2, this.f15898j, this.f15899k);
    }

    @CheckResult
    /* renamed from: c */
    public AdPlaybackState m22138c(int i, int i2) {
        C2283a[] aVarArr = this.f15897i;
        C2283a[] aVarArr2 = (C2283a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m22132a(2, i2);
        return new AdPlaybackState(this.f15896h, aVarArr2, this.f15898j, this.f15899k);
    }

    @CheckResult
    /* renamed from: d */
    public AdPlaybackState m22136d(int i, int i2) {
        C2283a[] aVarArr = this.f15897i;
        C2283a[] aVarArr2 = (C2283a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m22132a(4, i2);
        return new AdPlaybackState(this.f15896h, aVarArr2, this.f15898j, this.f15899k);
    }

    @CheckResult
    /* renamed from: a */
    public AdPlaybackState m22145a(int i) {
        C2283a[] aVarArr = this.f15897i;
        C2283a[] aVarArr2 = (C2283a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].m22125c();
        return new AdPlaybackState(this.f15896h, aVarArr2, this.f15898j, this.f15899k);
    }

    @CheckResult
    /* renamed from: a */
    public AdPlaybackState m22141a(long[][] jArr) {
        C2283a[] aVarArr = this.f15897i;
        C2283a[] aVarArr2 = (C2283a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        for (int i = 0; i < this.f15895g; i++) {
            aVarArr2[i] = aVarArr2[i].m22129a(jArr[i]);
        }
        return new AdPlaybackState(this.f15896h, aVarArr2, this.f15898j, this.f15899k);
    }

    @CheckResult
    /* renamed from: c */
    public AdPlaybackState m22137c(long j) {
        return this.f15898j == j ? this : new AdPlaybackState(this.f15896h, this.f15897i, j, this.f15899k);
    }

    @CheckResult
    /* renamed from: d */
    public AdPlaybackState m22135d(long j) {
        return this.f15899k == j ? this : new AdPlaybackState(this.f15896h, this.f15897i, this.f15898j, j);
    }
}
