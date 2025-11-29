package com.google.android.exoplayer2.source.d0;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.a;

/* compiled from: MediaChunk.java */
/* loaded from: classes.dex */
public abstract class l extends c {
    public final long i;

    public l(h hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3) {
        super(hVar, dataSpec, 1, format, i, obj, j, j2);
        a.a(format);
        this.i = j3;
    }

    public long e() {
        long j = this.i;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }

    public abstract boolean f();
}
