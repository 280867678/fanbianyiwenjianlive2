package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import p013c.p017b.p018a.p019a.p040j.p041a.C0920e;
import p013c.p017b.p018a.p019a.p040j.p041a.C0921f;

/* loaded from: classes.dex */
public final class AdPlaybackState implements Bundleable {

    /* renamed from: a */
    public static final AdPlaybackState f16885a = new AdPlaybackState(null, new long[0], null, 0, -9223372036854775807L);

    /* renamed from: b */
    public static final Bundleable.Creator<AdPlaybackState> f16886b = C0921f.f6817a;
    @Nullable

    /* renamed from: c */
    public final Object f16887c;

    /* renamed from: d */
    public final int f16888d;

    /* renamed from: e */
    public final long[] f16889e;

    /* renamed from: f */
    public final AdGroup[] f16890f;

    /* renamed from: g */
    public final long f16891g;

    /* renamed from: h */
    public final long f16892h;

    /* loaded from: classes.dex */
    public static final class AdGroup implements Bundleable {

        /* renamed from: a */
        public static final Bundleable.Creator<AdGroup> f16893a = C0920e.f6816a;

        /* renamed from: b */
        public final int f16894b;

        /* renamed from: c */
        public final Uri[] f16895c;

        /* renamed from: d */
        public final int[] f16896d;

        /* renamed from: e */
        public final long[] f16897e;

        public AdGroup() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        /* renamed from: a */
        public int m27954a() {
            return m27953a(-1);
        }

        /* renamed from: b */
        public boolean m27950b() {
            return this.f16894b == -1 || m27954a() < this.f16894b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || AdGroup.class != obj.getClass()) {
                return false;
            }
            AdGroup adGroup = (AdGroup) obj;
            return this.f16894b == adGroup.f16894b && Arrays.equals(this.f16895c, adGroup.f16895c) && Arrays.equals(this.f16896d, adGroup.f16896d) && Arrays.equals(this.f16897e, adGroup.f16897e);
        }

        public int hashCode() {
            return (((((this.f16894b * 31) + Arrays.hashCode(this.f16895c)) * 31) + Arrays.hashCode(this.f16896d)) * 31) + Arrays.hashCode(this.f16897e);
        }

        public AdGroup(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            Assertions.m25714a(iArr.length == uriArr.length);
            this.f16894b = i;
            this.f16896d = iArr;
            this.f16895c = uriArr;
            this.f16897e = jArr;
        }

        /* renamed from: a */
        public int m27953a(int i) {
            int i2 = i + 1;
            while (true) {
                int[] iArr = this.f16896d;
                if (i2 >= iArr.length || iArr[i2] == 0 || iArr[i2] == 1) {
                    break;
                }
                i2++;
            }
            return i2;
        }

        @CheckResult
        /* renamed from: a */
        public AdGroup m27952a(long[] jArr) {
            int length = jArr.length;
            Uri[] uriArr = this.f16895c;
            if (length < uriArr.length) {
                jArr = m27951a(jArr, uriArr.length);
            } else if (this.f16894b != -1 && jArr.length > uriArr.length) {
                jArr = Arrays.copyOf(jArr, uriArr.length);
            }
            return new AdGroup(this.f16894b, this.f16896d, this.f16895c, jArr);
        }

        @CheckResult
        /* renamed from: a */
        public static long[] m27951a(long[] jArr, int i) {
            int length = jArr.length;
            int max = Math.max(i, length);
            long[] copyOf = Arrays.copyOf(jArr, max);
            Arrays.fill(copyOf, length, max, -9223372036854775807L);
            return copyOf;
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AdState {
    }

    public AdPlaybackState(@Nullable Object obj, long[] jArr, @Nullable AdGroup[] adGroupArr, long j, long j2) {
        Assertions.m25714a(adGroupArr == null || adGroupArr.length == jArr.length);
        this.f16887c = obj;
        this.f16889e = jArr;
        this.f16891g = j;
        this.f16892h = j2;
        this.f16888d = jArr.length;
        if (adGroupArr == null) {
            adGroupArr = new AdGroup[this.f16888d];
            for (int i = 0; i < this.f16888d; i++) {
                adGroupArr[i] = new AdGroup();
            }
        }
        this.f16890f = adGroupArr;
    }

    /* renamed from: a */
    public int m27958a(long j, long j2) {
        if (j == Long.MIN_VALUE || (j2 != -9223372036854775807L && j >= j2)) {
            return -1;
        }
        int i = 0;
        while (true) {
            long[] jArr = this.f16889e;
            if (i >= jArr.length || ((jArr[i] == Long.MIN_VALUE || jArr[i] > j) && this.f16890f[i].m27950b())) {
                break;
            }
            i++;
        }
        if (i < this.f16889e.length) {
            return i;
        }
        return -1;
    }

    /* renamed from: b */
    public int m27955b(long j, long j2) {
        int length = this.f16889e.length - 1;
        while (length >= 0 && m27957a(j, j2, length)) {
            length--;
        }
        if (length < 0 || !this.f16890f[length].m27950b()) {
            return -1;
        }
        return length;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AdPlaybackState.class != obj.getClass()) {
            return false;
        }
        AdPlaybackState adPlaybackState = (AdPlaybackState) obj;
        return Util.m25334a(this.f16887c, adPlaybackState.f16887c) && this.f16888d == adPlaybackState.f16888d && this.f16891g == adPlaybackState.f16891g && this.f16892h == adPlaybackState.f16892h && Arrays.equals(this.f16889e, adPlaybackState.f16889e) && Arrays.equals(this.f16890f, adPlaybackState.f16890f);
    }

    public int hashCode() {
        int i = this.f16888d * 31;
        Object obj = this.f16887c;
        return ((((((((i + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f16891g)) * 31) + ((int) this.f16892h)) * 31) + Arrays.hashCode(this.f16889e)) * 31) + Arrays.hashCode(this.f16890f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f16887c);
        sb.append(", adResumePositionUs=");
        sb.append(this.f16891g);
        sb.append(", adGroups=[");
        for (int i = 0; i < this.f16890f.length; i++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f16889e[i]);
            sb.append(", ads=[");
            for (int i2 = 0; i2 < this.f16890f[i].f16896d.length; i2++) {
                sb.append("ad(state=");
                int i3 = this.f16890f[i].f16896d[i2];
                if (i3 == 0) {
                    sb.append('_');
                } else if (i3 == 1) {
                    sb.append('R');
                } else if (i3 == 2) {
                    sb.append('S');
                } else if (i3 == 3) {
                    sb.append('P');
                } else if (i3 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.f16890f[i].f16897e[i2]);
                sb.append(')');
                if (i2 < this.f16890f[i].f16896d.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < this.f16890f.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }

    @CheckResult
    /* renamed from: a */
    public AdPlaybackState m27956a(long[][] jArr) {
        AdGroup[] adGroupArr = this.f16890f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m25312a(adGroupArr, adGroupArr.length);
        for (int i = 0; i < this.f16888d; i++) {
            adGroupArr2[i] = adGroupArr2[i].m27952a(jArr[i]);
        }
        return new AdPlaybackState(this.f16887c, this.f16889e, adGroupArr2, this.f16891g, this.f16892h);
    }

    /* renamed from: a */
    public final boolean m27957a(long j, long j2, int i) {
        if (j == Long.MIN_VALUE) {
            return false;
        }
        long j3 = this.f16889e[i];
        return j3 == Long.MIN_VALUE ? j2 == -9223372036854775807L || j < j2 : j < j3;
    }
}
