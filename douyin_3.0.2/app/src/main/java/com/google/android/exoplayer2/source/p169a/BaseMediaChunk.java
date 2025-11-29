package com.google.android.exoplayer2.source.p169a;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;

/* renamed from: com.google.android.exoplayer2.source.a.a */
/* loaded from: classes.dex */
public abstract class BaseMediaChunk extends MediaChunk {

    /* renamed from: a */
    public final long f15761a;

    /* renamed from: k */
    private BaseMediaChunkOutput f15762k;

    /* renamed from: l */
    private int[] f15763l;

    public BaseMediaChunk(DataSource hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, long j4) {
        super(hVar, dataSpec, format, i, obj, j, j2, j4);
        this.f15761a = j3;
    }

    /* renamed from: a */
    public void m22203a(BaseMediaChunkOutput bVar) {
        this.f15762k = bVar;
        this.f15763l = bVar.m22201a();
    }

    /* renamed from: a */
    public final int m22204a(int i) {
        return this.f15763l[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final BaseMediaChunkOutput m22202c() {
        return this.f15762k;
    }
}
