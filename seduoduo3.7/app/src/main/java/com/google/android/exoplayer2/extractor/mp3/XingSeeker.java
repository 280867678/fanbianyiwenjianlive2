package com.google.android.exoplayer2.extractor.mp3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class XingSeeker implements Seeker {

    /* renamed from: a */
    public final long f15384a;

    /* renamed from: b */
    public final int f15385b;

    /* renamed from: c */
    public final long f15386c;

    /* renamed from: d */
    public final long f15387d;

    /* renamed from: e */
    public final long f15388e;
    @Nullable

    /* renamed from: f */
    public final long[] f15389f;

    public XingSeeker(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    @Nullable
    /* renamed from: a */
    public static XingSeeker m29131a(long j, long j2, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int A;
        int i = header.f14758g;
        int i2 = header.f14755d;
        int j3 = parsableByteArray.m25494j();
        if ((j3 & 1) != 1 || (A = parsableByteArray.m25520A()) == 0) {
            return null;
        }
        long c = Util.m25282c(A, i * 1000000, i2);
        if ((j3 & 6) != 6) {
            return new XingSeeker(j2, header.f14754c, c);
        }
        long y = parsableByteArray.m25479y();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = parsableByteArray.m25481w();
        }
        if (j != -1) {
            long j4 = j2 + y;
            if (j != j4) {
                StringBuilder sb = new StringBuilder(67);
                sb.append("XING data size mismatch: ");
                sb.append(j);
                sb.append(", ");
                sb.append(j4);
                Log.m25592d("XingSeeker", sb.toString());
            }
        }
        return new XingSeeker(j2, header.f14754c, c, y, jArr);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public boolean mo27345b() {
        return this.f15389f != null;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: c */
    public long mo27343c() {
        return this.f15386c;
    }

    public XingSeeker(long j, int i, long j2, long j3, @Nullable long[] jArr) {
        this.f15384a = j;
        this.f15385b = i;
        this.f15386c = j2;
        this.f15389f = jArr;
        this.f15387d = j3;
        this.f15388e = j3 != -1 ? j + j3 : -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.SeekPoints mo27344b(long j) {
        long[] jArr;
        if (!mo27345b()) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.f15384a + this.f15385b));
        }
        long b = Util.m25302b(j, 0L, this.f15386c);
        double d = (b * 100.0d) / this.f15386c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr2 = this.f15389f;
                Assertions.m25712b(jArr2);
                double d3 = jArr2[i];
                d2 = d3 + ((d - i) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new SeekMap.SeekPoints(new SeekPoint(b, this.f15384a + Util.m25302b(Math.round((d2 / 256.0d) * this.f15387d), this.f15385b, this.f15387d - 1)));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* renamed from: a */
    public long mo29132a(long j) {
        long j2 = j - this.f15384a;
        if (!mo27345b() || j2 <= this.f15385b) {
            return 0L;
        }
        long[] jArr = this.f15389f;
        Assertions.m25712b(jArr);
        long[] jArr2 = jArr;
        double d = (j2 * 256.0d) / this.f15387d;
        int b = Util.m25288b(jArr2, (long) d, true, true);
        long a = m29133a(b);
        long j3 = jArr2[b];
        int i = b + 1;
        long a2 = m29133a(i);
        long j4 = b == 99 ? 256L : jArr2[i];
        return a + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (a2 - a));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* renamed from: a */
    public long mo29134a() {
        return this.f15388e;
    }

    /* renamed from: a */
    public final long m29133a(int i) {
        return (this.f15386c * i) / 100;
    }
}
