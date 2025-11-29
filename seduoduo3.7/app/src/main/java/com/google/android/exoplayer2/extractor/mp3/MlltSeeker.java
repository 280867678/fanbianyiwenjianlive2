package com.google.android.exoplayer2.extractor.mp3;

import android.util.Pair;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class MlltSeeker implements Seeker {

    /* renamed from: a */
    public final long[] f15355a;

    /* renamed from: b */
    public final long[] f15356b;

    /* renamed from: c */
    public final long f15357c;

    public MlltSeeker(long[] jArr, long[] jArr2, long j) {
        this.f15355a = jArr;
        this.f15356b = jArr2;
        this.f15357c = j == -9223372036854775807L ? C2980C.m30775a(jArr2[jArr2.length - 1]) : j;
    }

    /* renamed from: a */
    public static MlltSeeker m29153a(long j, MlltFrame mlltFrame, long j2) {
        int length = mlltFrame.f16279e.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += mlltFrame.f16277c + mlltFrame.f16279e[i3];
            j3 += mlltFrame.f16278d + mlltFrame.f16280f[i3];
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new MlltSeeker(jArr, jArr2, j2);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* renamed from: a */
    public long mo29134a() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.SeekPoints mo27344b(long j) {
        Pair<Long, Long> a = m29152a(C2980C.m30773b(Util.m25302b(j, 0L, this.f15357c)), this.f15356b, this.f15355a);
        return new SeekMap.SeekPoints(new SeekPoint(C2980C.m30775a(((Long) a.first).longValue()), ((Long) a.second).longValue()));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public boolean mo27345b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: c */
    public long mo27343c() {
        return this.f15357c;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* renamed from: a */
    public long mo29132a(long j) {
        return C2980C.m30775a(((Long) m29152a(j, this.f15355a, this.f15356b).second).longValue());
    }

    /* renamed from: a */
    public static Pair<Long, Long> m29152a(long j, long[] jArr, long[] jArr2) {
        int b = Util.m25288b(jArr, j, true, true);
        long j2 = jArr[b];
        long j3 = jArr2[b];
        int i = b + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }
}
