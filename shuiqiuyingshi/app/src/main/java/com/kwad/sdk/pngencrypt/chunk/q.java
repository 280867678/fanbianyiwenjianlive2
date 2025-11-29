package com.kwad.sdk.pngencrypt.chunk;

/* loaded from: classes6.dex */
public final class q extends t {
    public q(com.kwad.sdk.pngencrypt.k kVar) {
        super("tEXt", kVar);
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    public final void a(d dVar) {
        String str;
        int i = 0;
        while (i < dVar.d.length && dVar.d[i] != 0) {
            i++;
        }
        this.h = b.a(dVar.d, 0, i);
        int i2 = i + 1;
        if (i2 < dVar.d.length) {
            byte[] bArr = dVar.d;
            str = b.a(bArr, i2, bArr.length - i2);
        } else {
            str = "";
        }
        this.i = str;
    }
}
