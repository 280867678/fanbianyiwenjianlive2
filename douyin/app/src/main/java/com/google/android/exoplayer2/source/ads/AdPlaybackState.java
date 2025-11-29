package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import androidx.annotation.CheckResult;
import com.google.android.exoplayer2.C;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AdPlaybackState {
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 4;
    public static final AdPlaybackState k = new AdPlaybackState(new long[0]);

    /* renamed from: a  reason: collision with root package name */
    public final int f5067a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f5068b;

    /* renamed from: c  reason: collision with root package name */
    public final a[] f5069c;

    /* renamed from: d  reason: collision with root package name */
    public final long f5070d;
    public final long e;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AdState {
    }

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f5071a;

        /* renamed from: b  reason: collision with root package name */
        public final Uri[] f5072b;

        /* renamed from: c  reason: collision with root package name */
        public final int[] f5073c;

        /* renamed from: d  reason: collision with root package name */
        public final long[] f5074d;

        public a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        public int a() {
            return a(-1);
        }

        public boolean b() {
            return this.f5071a == -1 || a() < this.f5071a;
        }

        @CheckResult
        public a c() {
            if (this.f5071a == -1) {
                return new a(0, new int[0], new Uri[0], new long[0]);
            }
            int[] iArr = this.f5073c;
            int length = iArr.length;
            int[] copyOf = Arrays.copyOf(iArr, length);
            for (int i = 0; i < length; i++) {
                if (copyOf[i] == 1 || copyOf[i] == 0) {
                    copyOf[i] = 2;
                }
            }
            return new a(length, copyOf, this.f5072b, this.f5074d);
        }

        private a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            com.google.android.exoplayer2.util.a.a(iArr.length == uriArr.length);
            this.f5071a = i;
            this.f5073c = iArr;
            this.f5072b = uriArr;
            this.f5074d = jArr;
        }

        public int a(int i) {
            int i2 = i + 1;
            while (true) {
                int[] iArr = this.f5073c;
                if (i2 >= iArr.length || iArr[i2] == 0 || iArr[i2] == 1) {
                    break;
                }
                i2++;
            }
            return i2;
        }

        @CheckResult
        public a b(int i) {
            com.google.android.exoplayer2.util.a.a(this.f5071a == -1 && this.f5073c.length <= i);
            return new a(i, a(this.f5073c, i), (Uri[]) Arrays.copyOf(this.f5072b, i), a(this.f5074d, i));
        }

        @CheckResult
        public a a(Uri uri, int i) {
            int i2 = this.f5071a;
            boolean z = false;
            com.google.android.exoplayer2.util.a.a(i2 == -1 || i < i2);
            int[] a2 = a(this.f5073c, i + 1);
            if (a2[i] == 0) {
                z = true;
            }
            com.google.android.exoplayer2.util.a.a(z);
            long[] jArr = this.f5074d;
            if (jArr.length != a2.length) {
                jArr = a(jArr, a2.length);
            }
            Uri[] uriArr = (Uri[]) Arrays.copyOf(this.f5072b, a2.length);
            uriArr[i] = uri;
            a2[i] = 1;
            return new a(this.f5071a, a2, uriArr, jArr);
        }

        @CheckResult
        public a a(int i, int i2) {
            int i3 = this.f5071a;
            boolean z = false;
            com.google.android.exoplayer2.util.a.a(i3 == -1 || i2 < i3);
            int[] a2 = a(this.f5073c, i2 + 1);
            if (a2[i2] == 0 || a2[i2] == 1 || a2[i2] == i) {
                z = true;
            }
            com.google.android.exoplayer2.util.a.a(z);
            long[] jArr = this.f5074d;
            if (jArr.length != a2.length) {
                jArr = a(jArr, a2.length);
            }
            Uri[] uriArr = this.f5072b;
            if (uriArr.length != a2.length) {
                uriArr = (Uri[]) Arrays.copyOf(uriArr, a2.length);
            }
            a2[i2] = i;
            return new a(this.f5071a, a2, uriArr, jArr);
        }

        @CheckResult
        public a a(long[] jArr) {
            com.google.android.exoplayer2.util.a.a(this.f5071a == -1 || jArr.length <= this.f5072b.length);
            int length = jArr.length;
            Uri[] uriArr = this.f5072b;
            if (length < uriArr.length) {
                jArr = a(jArr, uriArr.length);
            }
            return new a(this.f5071a, this.f5073c, this.f5072b, jArr);
        }

        @CheckResult
        private static int[] a(int[] iArr, int i) {
            int length = iArr.length;
            int max = Math.max(i, length);
            int[] copyOf = Arrays.copyOf(iArr, max);
            Arrays.fill(copyOf, length, max, 0);
            return copyOf;
        }

        @CheckResult
        private static long[] a(long[] jArr, int i) {
            int length = jArr.length;
            int max = Math.max(i, length);
            long[] copyOf = Arrays.copyOf(jArr, max);
            Arrays.fill(copyOf, length, max, (long) C.f4435b);
            return copyOf;
        }
    }

    public AdPlaybackState(long... jArr) {
        int length = jArr.length;
        this.f5067a = length;
        this.f5068b = Arrays.copyOf(jArr, length);
        this.f5069c = new a[length];
        for (int i2 = 0; i2 < length; i2++) {
            this.f5069c[i2] = new a();
        }
        this.f5070d = 0L;
        this.e = C.f4435b;
    }

    public int a(long j2) {
        int i2 = 0;
        while (true) {
            long[] jArr = this.f5068b;
            if (i2 >= jArr.length || jArr[i2] == Long.MIN_VALUE || (j2 < jArr[i2] && this.f5069c[i2].b())) {
                break;
            }
            i2++;
        }
        if (i2 < this.f5068b.length) {
            return i2;
        }
        return -1;
    }

    public int b(long j2) {
        int length = this.f5068b.length - 1;
        while (length >= 0) {
            long[] jArr = this.f5068b;
            if (jArr[length] != Long.MIN_VALUE && jArr[length] <= j2) {
                break;
            }
            length--;
        }
        if (length < 0 || !this.f5069c[length].b()) {
            return -1;
        }
        return length;
    }

    @CheckResult
    public AdPlaybackState c(int i2, int i3) {
        a[] aVarArr = this.f5069c;
        a[] aVarArr2 = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i2] = aVarArr2[i2].a(3, i3);
        return new AdPlaybackState(this.f5068b, aVarArr2, this.f5070d, this.e);
    }

    @CheckResult
    public AdPlaybackState d(int i2, int i3) {
        a[] aVarArr = this.f5069c;
        a[] aVarArr2 = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i2] = aVarArr2[i2].a(2, i3);
        return new AdPlaybackState(this.f5068b, aVarArr2, this.f5070d, this.e);
    }

    @CheckResult
    public AdPlaybackState a(int i2, int i3) {
        com.google.android.exoplayer2.util.a.a(i3 > 0);
        a[] aVarArr = this.f5069c;
        if (aVarArr[i2].f5071a == i3) {
            return this;
        }
        a[] aVarArr2 = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i2] = this.f5069c[i2].b(i3);
        return new AdPlaybackState(this.f5068b, aVarArr2, this.f5070d, this.e);
    }

    @CheckResult
    public AdPlaybackState b(int i2, int i3) {
        a[] aVarArr = this.f5069c;
        a[] aVarArr2 = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i2] = aVarArr2[i2].a(4, i3);
        return new AdPlaybackState(this.f5068b, aVarArr2, this.f5070d, this.e);
    }

    @CheckResult
    public AdPlaybackState c(long j2) {
        return this.f5070d == j2 ? this : new AdPlaybackState(this.f5068b, this.f5069c, j2, this.e);
    }

    @CheckResult
    public AdPlaybackState d(long j2) {
        return this.e == j2 ? this : new AdPlaybackState(this.f5068b, this.f5069c, this.f5070d, j2);
    }

    private AdPlaybackState(long[] jArr, a[] aVarArr, long j2, long j3) {
        this.f5067a = aVarArr.length;
        this.f5068b = jArr;
        this.f5069c = aVarArr;
        this.f5070d = j2;
        this.e = j3;
    }

    @CheckResult
    public AdPlaybackState a(int i2, int i3, Uri uri) {
        a[] aVarArr = this.f5069c;
        a[] aVarArr2 = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i2] = aVarArr2[i2].a(uri, i3);
        return new AdPlaybackState(this.f5068b, aVarArr2, this.f5070d, this.e);
    }

    @CheckResult
    public AdPlaybackState a(int i2) {
        a[] aVarArr = this.f5069c;
        a[] aVarArr2 = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        aVarArr2[i2] = aVarArr2[i2].c();
        return new AdPlaybackState(this.f5068b, aVarArr2, this.f5070d, this.e);
    }

    @CheckResult
    public AdPlaybackState a(long[][] jArr) {
        a[] aVarArr = this.f5069c;
        a[] aVarArr2 = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        for (int i2 = 0; i2 < this.f5067a; i2++) {
            aVarArr2[i2] = aVarArr2[i2].a(jArr[i2]);
        }
        return new AdPlaybackState(this.f5068b, aVarArr2, this.f5070d, this.e);
    }
}
