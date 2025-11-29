package tencent.p120d5;

import java.util.Arrays;
import tencent.p120d5.SeekMap;
import tencent.p583s1.outline;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.d5.b */
/* loaded from: classes.dex */
public final class ChunkIndex implements SeekMap {

    /* renamed from: a */
    public final int f7241a;

    /* renamed from: b */
    public final int[] f7242b;

    /* renamed from: c */
    public final long[] f7243c;

    /* renamed from: d */
    public final long[] f7244d;

    /* renamed from: e */
    public final long[] f7245e;

    /* renamed from: f */
    public final long f7246f;

    public ChunkIndex(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f7242b = iArr;
        this.f7243c = jArr;
        this.f7244d = jArr2;
        this.f7245e = jArr3;
        int length = iArr.length;
        this.f7241a = length;
        if (length > 0) {
            this.f7246f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f7246f = 0L;
        }
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: f */
    public boolean mo6414f() {
        return true;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: g */
    public SeekMap.C1490a mo6413g(long j) {
        int f = C6958m0.m623f(this.f7245e, j, true, true);
        long[] jArr = this.f7245e;
        long j2 = jArr[f];
        long[] jArr2 = this.f7243c;
        SeekPoint sVar = new SeekPoint(j2, jArr2[f]);
        if (j2 >= j || f == this.f7241a - 1) {
            return new SeekMap.C1490a(sVar);
        }
        int i = f + 1;
        return new SeekMap.C1490a(sVar, new SeekPoint(jArr[i], jArr2[i]));
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: i */
    public long mo6412i() {
        return this.f7246f;
    }

    public String toString() {
        int i = this.f7241a;
        String arrays = Arrays.toString(this.f7242b);
        String arrays2 = Arrays.toString(this.f7243c);
        String arrays3 = Arrays.toString(this.f7245e);
        String arrays4 = Arrays.toString(this.f7244d);
        StringBuilder sb = new StringBuilder(outline.m3657I(arrays4, outline.m3657I(arrays3, outline.m3657I(arrays2, outline.m3657I(arrays, 71)))));
        sb.append("ChunkIndex(length=");
        sb.append(i);
        sb.append(", sizes=");
        sb.append(arrays);
        outline.m3602s0(sb, ", offsets=", arrays2, ", timeUs=", arrays3);
        return outline.m3652N(sb, ", durationsUs=", arrays4, ")");
    }
}
