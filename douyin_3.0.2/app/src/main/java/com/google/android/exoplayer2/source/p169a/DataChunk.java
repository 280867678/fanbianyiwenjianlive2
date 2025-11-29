package com.google.android.exoplayer2.source.p169a;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.source.a.j */
/* loaded from: classes.dex */
public abstract class DataChunk extends Chunk {

    /* renamed from: a */
    private static final int f15825a = 16384;

    /* renamed from: j */
    private byte[] f15826j;

    /* renamed from: k */
    private int f15827k;

    /* renamed from: l */
    private volatile boolean f15828l;

    /* renamed from: a */
    protected abstract void mo21782a(byte[] bArr, int i) throws IOException;

    public DataChunk(DataSource hVar, DataSpec dataSpec, int i, Format format, int i2, Object obj, byte[] bArr) {
        super(hVar, dataSpec, i, format, i2, obj, C2061C.f13111b, C2061C.f13111b);
        this.f15826j = bArr;
    }

    /* renamed from: c */
    public byte[] m22163c() {
        return this.f15826j;
    }

    @Override // com.google.android.exoplayer2.source.p169a.Chunk
    /* renamed from: e */
    public long mo21773e() {
        return this.f15827k;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: a */
    public final void mo20436a() {
        this.f15828l = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: b */
    public final void mo20434b() throws IOException, InterruptedException {
        try {
            this.f15774i.mo9037a(this.f15767b);
            int i = 0;
            this.f15827k = 0;
            while (i != -1 && !this.f15828l) {
                m22162f();
                i = this.f15774i.mo9034a(this.f15826j, this.f15827k, 16384);
                if (i != -1) {
                    this.f15827k += i;
                }
            }
            if (!this.f15828l) {
                mo21782a(this.f15826j, this.f15827k);
            }
        } finally {
            C2493ab.m20374a(this.f15774i);
        }
    }

    /* renamed from: f */
    private void m22162f() {
        byte[] bArr = this.f15826j;
        if (bArr == null) {
            this.f15826j = new byte[16384];
        } else if (bArr.length < this.f15827k + 16384) {
            this.f15826j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }
}
