package com.google.android.exoplayer2.source.p189a;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.source.a.j */
/* loaded from: classes.dex */
public abstract class DataChunk extends Chunk {

    /* renamed from: a */
    private static final int f17851a = 16384;

    /* renamed from: j */
    private byte[] f17852j;

    /* renamed from: k */
    private int f17853k;

    /* renamed from: l */
    private volatile boolean f17854l;

    /* renamed from: a */
    protected abstract void mo24367a(byte[] bArr, int i) throws IOException;

    public DataChunk(DataSource hVar, DataSpec dataSpec, int i, Format format, int i2, Object obj, byte[] bArr) {
        super(hVar, dataSpec, i, format, i2, obj, C2423C.f15137b, C2423C.f15137b);
        this.f17852j = bArr;
    }

    /* renamed from: c */
    public byte[] m24748c() {
        return this.f17852j;
    }

    @Override // com.google.android.exoplayer2.source.p189a.Chunk
    /* renamed from: e */
    public long mo24358e() {
        return this.f17853k;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: a */
    public final void mo23021a() {
        this.f17854l = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: b */
    public final void mo23019b() throws IOException, InterruptedException {
        try {
            this.f17800i.mo11334a(this.f17793b);
            int i = 0;
            this.f17853k = 0;
            while (i != -1 && !this.f17854l) {
                m24747f();
                i = this.f17800i.mo11331a(this.f17852j, this.f17853k, 16384);
                if (i != -1) {
                    this.f17853k += i;
                }
            }
            if (!this.f17854l) {
                mo24367a(this.f17852j, this.f17853k);
            }
        } finally {
            C2855ab.m22959a(this.f17800i);
        }
    }

    /* renamed from: f */
    private void m24747f() {
        byte[] bArr = this.f17852j;
        if (bArr == null) {
            this.f17852j = new byte[16384];
        } else if (bArr.length < this.f17853k + 16384) {
            this.f17852j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }
}
