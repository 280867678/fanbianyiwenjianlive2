package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ChunkIndex implements SeekMap {

    /* renamed from: a */
    public final int f15026a;

    /* renamed from: b */
    public final int[] f15027b;

    /* renamed from: c */
    public final long[] f15028c;

    /* renamed from: d */
    public final long[] f15029d;

    /* renamed from: e */
    public final long[] f15030e;

    /* renamed from: f */
    public final long f15031f;

    public ChunkIndex(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f15027b = iArr;
        this.f15028c = jArr;
        this.f15029d = jArr2;
        this.f15030e = jArr3;
        this.f15026a = iArr.length;
        int i = this.f15026a;
        if (i > 0) {
            this.f15031f = jArr2[i - 1] + jArr3[i - 1];
        } else {
            this.f15031f = 0L;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.SeekPoints mo27344b(long j) {
        int c = m29378c(j);
        SeekPoint seekPoint = new SeekPoint(this.f15030e[c], this.f15028c[c]);
        if (seekPoint.f15094b >= j || c == this.f15026a - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = c + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f15030e[i], this.f15028c[i]));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public boolean mo27345b() {
        return true;
    }

    /* renamed from: c */
    public int m29378c(long j) {
        return Util.m25288b(this.f15030e, j, true, true);
    }

    public String toString() {
        int i = this.f15026a;
        String arrays = Arrays.toString(this.f15027b);
        String arrays2 = Arrays.toString(this.f15028c);
        String arrays3 = Arrays.toString(this.f15030e);
        String arrays4 = Arrays.toString(this.f15029d);
        StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + 71 + String.valueOf(arrays2).length() + String.valueOf(arrays3).length() + String.valueOf(arrays4).length());
        sb.append("ChunkIndex(length=");
        sb.append(i);
        sb.append(", sizes=");
        sb.append(arrays);
        sb.append(", offsets=");
        sb.append(arrays2);
        sb.append(", timeUs=");
        sb.append(arrays3);
        sb.append(", durationsUs=");
        sb.append(arrays4);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: c */
    public long mo27343c() {
        return this.f15031f;
    }
}
