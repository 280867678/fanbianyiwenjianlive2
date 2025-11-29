package com.google.android.exoplayer2.extractor.mp3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class VbriSeeker implements Seeker {

    /* renamed from: a */
    public final long[] f15380a;

    /* renamed from: b */
    public final long[] f15381b;

    /* renamed from: c */
    public final long f15382c;

    /* renamed from: d */
    public final long f15383d;

    public VbriSeeker(long[] jArr, long[] jArr2, long j, long j2) {
        this.f15380a = jArr;
        this.f15381b = jArr2;
        this.f15382c = j;
        this.f15383d = j2;
    }

    @Nullable
    /* renamed from: a */
    public static VbriSeeker m29135a(long j, long j2, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int i;
        parsableByteArray.m25497g(10);
        int j3 = parsableByteArray.m25494j();
        if (j3 <= 0) {
            return null;
        }
        int i2 = header.f14755d;
        long c = Util.m25282c(j3, 1000000 * (i2 >= 32000 ? 1152 : 576), i2);
        int C = parsableByteArray.m25518C();
        int C2 = parsableByteArray.m25518C();
        int C3 = parsableByteArray.m25518C();
        parsableByteArray.m25497g(2);
        long j4 = j2 + header.f14754c;
        long[] jArr = new long[C];
        long[] jArr2 = new long[C];
        int i3 = 0;
        long j5 = j2;
        while (i3 < C) {
            int i4 = C2;
            long j6 = j4;
            jArr[i3] = (i3 * c) / C;
            jArr2[i3] = Math.max(j5, j6);
            if (C3 == 1) {
                i = parsableByteArray.m25481w();
            } else if (C3 == 2) {
                i = parsableByteArray.m25518C();
            } else if (C3 == 3) {
                i = parsableByteArray.m25478z();
            } else if (C3 != 4) {
                return null;
            } else {
                i = parsableByteArray.m25520A();
            }
            j5 += i * i4;
            i3++;
            j4 = j6;
            C2 = i4;
        }
        if (!(j == -1 || j == j5)) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("VBRI data size mismatch: ");
            sb.append(j);
            sb.append(", ");
            sb.append(j5);
            Log.m25592d("VbriSeeker", sb.toString());
        }
        return new VbriSeeker(jArr, jArr2, c, j5);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.SeekPoints mo27344b(long j) {
        int b = Util.m25288b(this.f15380a, j, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f15380a[b], this.f15381b[b]);
        if (seekPoint.f15094b < j) {
            long[] jArr = this.f15380a;
            if (b != jArr.length - 1) {
                int i = b + 1;
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(jArr[i], this.f15381b[i]));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public boolean mo27345b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: c */
    public long mo27343c() {
        return this.f15382c;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* renamed from: a */
    public long mo29132a(long j) {
        return this.f15380a[Util.m25288b(this.f15381b, j, true, true)];
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* renamed from: a */
    public long mo29134a() {
        return this.f15383d;
    }
}
