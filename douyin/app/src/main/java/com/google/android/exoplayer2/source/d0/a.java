package com.google.android.exoplayer2.source.d0;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;

/* compiled from: BaseMediaChunk.java */
/* loaded from: classes.dex */
public abstract class a extends l {
    public final long j;
    private b k;
    private int[] l;

    public a(h hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, long j4) {
        super(hVar, dataSpec, format, i, obj, j, j2, j4);
        this.j = j3;
    }

    public void a(b bVar) {
        this.k = bVar;
        this.l = bVar.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final b g() {
        return this.k;
    }

    public final int a(int i) {
        return this.l[i];
    }
}
