package com.google.android.exoplayer2.source.chunk;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Util;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class DataChunk extends Chunk {

    /* renamed from: j */
    public byte[] f16992j;

    /* renamed from: k */
    public volatile boolean f16993k;

    public DataChunk(DataSource dataSource, DataSpec dataSpec, int i, Format format, int i2, @Nullable Object obj, @Nullable byte[] bArr) {
        super(dataSource, dataSpec, i, format, i2, obj, -9223372036854775807L, -9223372036854775807L);
        byte[] bArr2;
        DataChunk dataChunk;
        if (bArr == null) {
            bArr2 = Util.f19582f;
            dataChunk = this;
        } else {
            dataChunk = this;
            bArr2 = bArr;
        }
        dataChunk.f16992j = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: a */
    public final void mo25426a() throws IOException {
        try {
            this.f16956i.mo12514a(this.f16949b);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.f16993k) {
                m27867a(i2);
                i = this.f16956i.read(this.f16992j, i2, SKWinNTUtils.MEM_DECOMMIT);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.f16993k) {
                mo27585a(this.f16992j, i2);
            }
        } finally {
            Util.m25341a((DataSource) this.f16956i);
        }
    }

    /* renamed from: a */
    public abstract void mo27585a(byte[] bArr, int i) throws IOException;

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: b */
    public final void mo25425b() {
        this.f16993k = true;
    }

    /* renamed from: g */
    public byte[] m27866g() {
        return this.f16992j;
    }

    /* renamed from: a */
    public final void m27867a(int i) {
        byte[] bArr = this.f16992j;
        if (bArr.length < i + SKWinNTUtils.MEM_DECOMMIT) {
            this.f16992j = Arrays.copyOf(bArr, bArr.length + SKWinNTUtils.MEM_DECOMMIT);
        }
    }
}
