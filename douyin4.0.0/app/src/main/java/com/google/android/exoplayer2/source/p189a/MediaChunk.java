package com.google.android.exoplayer2.source.p189a;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.source.a.l */
/* loaded from: classes.dex */
public abstract class MediaChunk extends Chunk {

    /* renamed from: j */
    public final long f17858j;

    /* renamed from: g */
    public abstract boolean mo24357g();

    public MediaChunk(DataSource hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3) {
        super(hVar, dataSpec, 1, format, i, obj, j, j2);
        Assertions.m22991a(format);
        this.f17858j = j3;
    }

    /* renamed from: f */
    public long mo24746f() {
        long j = this.f17858j;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }
}
