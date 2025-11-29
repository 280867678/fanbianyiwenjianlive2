package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class IndexSeekMap implements SeekMap {

    /* renamed from: a */
    public final long[] f15084a;

    /* renamed from: b */
    public final long[] f15085b;

    /* renamed from: c */
    public final long f15086c;

    /* renamed from: d */
    public final boolean f15087d;

    public IndexSeekMap(long[] jArr, long[] jArr2, long j) {
        Assertions.m25714a(jArr.length == jArr2.length);
        int length = jArr2.length;
        this.f15087d = length > 0;
        if (!this.f15087d || jArr2[0] <= 0) {
            this.f15084a = jArr;
            this.f15085b = jArr2;
        } else {
            int i = length + 1;
            this.f15084a = new long[i];
            this.f15085b = new long[i];
            System.arraycopy(jArr, 0, this.f15084a, 1, length);
            System.arraycopy(jArr2, 0, this.f15085b, 1, length);
        }
        this.f15086c = j;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public boolean mo27345b() {
        return this.f15087d;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: c */
    public long mo27343c() {
        return this.f15086c;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.SeekPoints mo27344b(long j) {
        if (!this.f15087d) {
            return new SeekMap.SeekPoints(SeekPoint.f15093a);
        }
        int b = Util.m25288b(this.f15085b, j, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f15085b[b], this.f15084a[b]);
        if (seekPoint.f15094b != j) {
            long[] jArr = this.f15085b;
            if (b != jArr.length - 1) {
                int i = b + 1;
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(jArr[i], this.f15084a[i]));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }
}
