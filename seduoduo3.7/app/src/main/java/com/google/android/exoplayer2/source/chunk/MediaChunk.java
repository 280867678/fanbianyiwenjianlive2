package com.google.android.exoplayer2.source.chunk;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;

/* loaded from: classes.dex */
public abstract class MediaChunk extends Chunk {

    /* renamed from: j */
    public final long f16998j;

    public MediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, @Nullable Object obj, long j, long j2, long j3) {
        super(dataSource, dataSpec, 1, format, i, obj, j, j2);
        Assertions.m25717a(format);
        this.f16998j = j3;
    }

    /* renamed from: g */
    public long mo27864g() {
        long j = this.f16998j;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }

    /* renamed from: h */
    public abstract boolean mo27570h();
}
