package com.google.android.exoplayer2.source.p189a;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;

/* renamed from: com.google.android.exoplayer2.source.a.a */
/* loaded from: classes.dex */
public abstract class BaseMediaChunk extends MediaChunk {

    /* renamed from: a */
    public final long f17787a;

    /* renamed from: k */
    private BaseMediaChunkOutput f17788k;

    /* renamed from: l */
    private int[] f17789l;

    public BaseMediaChunk(DataSource hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, long j4) {
        super(hVar, dataSpec, format, i, obj, j, j2, j4);
        this.f17787a = j3;
    }

    /* renamed from: a */
    public void m24788a(BaseMediaChunkOutput bVar) {
        this.f17788k = bVar;
        this.f17789l = bVar.m24786a();
    }

    /* renamed from: a */
    public final int m24789a(int i) {
        return this.f17789l[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final BaseMediaChunkOutput m24787c() {
        return this.f17788k;
    }
}
