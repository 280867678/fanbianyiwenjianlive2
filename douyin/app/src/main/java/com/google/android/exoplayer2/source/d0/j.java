package com.google.android.exoplayer2.source.d0;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.b0;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: DataChunk.java */
/* loaded from: classes.dex */
public abstract class j extends c {
    private static final int l = 16384;
    private byte[] i;
    private int j;
    private volatile boolean k;

    public j(h hVar, DataSpec dataSpec, int i, Format format, int i2, Object obj, byte[] bArr) {
        super(hVar, dataSpec, i, format, i2, obj, C.f4435b, C.f4435b);
        this.i = bArr;
    }

    private void f() {
        byte[] bArr = this.i;
        if (bArr == null) {
            this.i = new byte[16384];
        } else if (bArr.length < this.j + 16384) {
            this.i = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public final void a() throws IOException, InterruptedException {
        try {
            this.h.a(this.f5094a);
            int i = 0;
            this.j = 0;
            while (i != -1 && !this.k) {
                f();
                i = this.h.read(this.i, this.j, 16384);
                if (i != -1) {
                    this.j += i;
                }
            }
            if (!this.k) {
                a(this.i, this.j);
            }
        } finally {
            b0.a(this.h);
        }
    }

    protected abstract void a(byte[] bArr, int i) throws IOException;

    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public final void b() {
        this.k = true;
    }

    @Override // com.google.android.exoplayer2.source.d0.c
    public long c() {
        return this.j;
    }

    public byte[] e() {
        return this.i;
    }
}
