package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.PngjException;

/* loaded from: classes6.dex */
public final class m extends p {
    private int h = 0;
    private int[] i;

    public m(com.kwad.sdk.pngencrypt.k kVar) {
        super("PLTE", kVar);
    }

    private void a(int i, int i2, int i3, int i4) {
        this.i[i] = (i2 << 16) | (i3 << 8) | i4;
    }

    private void b(int i) {
        this.h = i;
        if (i <= 0 || i > 256) {
            throw new PngjException("invalid pallette - nentries=" + this.h);
        }
        int[] iArr = this.i;
        if (iArr != null && iArr.length == i) {
            return;
        }
        this.i = new int[i];
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    public final void a(d dVar) {
        b(dVar.f3671a / 3);
        int i = 0;
        int i2 = 0;
        while (i < this.h) {
            int i3 = i2 + 1;
            int i4 = i3 + 1;
            a(i, dVar.d[i2] & 255, dVar.d[i3] & 255, dVar.d[i4] & 255);
            i++;
            i2 = i4 + 1;
        }
    }
}
