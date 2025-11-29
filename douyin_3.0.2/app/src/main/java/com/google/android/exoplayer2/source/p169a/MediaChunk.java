package com.google.android.exoplayer2.source.p169a;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.source.a.l */
/* loaded from: classes.dex */
public abstract class MediaChunk extends Chunk {

    /* renamed from: j */
    public final long f15832j;

    /* renamed from: g */
    public abstract boolean mo21772g();

    public MediaChunk(DataSource hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3) {
        super(hVar, dataSpec, 1, format, i, obj, j, j2);
        Assertions.m20406a(format);
        this.f15832j = j3;
    }

    /* renamed from: f */
    public long mo22161f() {
        long j = this.f15832j;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }
}
