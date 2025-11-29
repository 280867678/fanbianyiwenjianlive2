package com.google.android.exoplayer2.source.chunk;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;

/* loaded from: classes.dex */
public abstract class BaseMediaChunk extends MediaChunk {

    /* renamed from: k */
    public final long f16921k;

    /* renamed from: l */
    public final long f16922l;

    /* renamed from: m */
    public BaseMediaChunkOutput f16923m;

    /* renamed from: n */
    public int[] f16924n;

    public BaseMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
        super(dataSource, dataSpec, format, i, obj, j, j2, j5);
        this.f16921k = j3;
        this.f16922l = j4;
    }

    /* renamed from: a */
    public void m27914a(BaseMediaChunkOutput baseMediaChunkOutput) {
        this.f16923m = baseMediaChunkOutput;
        this.f16924n = baseMediaChunkOutput.m27908a();
    }

    /* renamed from: i */
    public final BaseMediaChunkOutput m27913i() {
        BaseMediaChunkOutput baseMediaChunkOutput = this.f16923m;
        Assertions.m25712b(baseMediaChunkOutput);
        return baseMediaChunkOutput;
    }

    /* renamed from: a */
    public final int m27915a(int i) {
        int[] iArr = this.f16924n;
        Assertions.m25712b(iArr);
        return iArr[i];
    }
}
