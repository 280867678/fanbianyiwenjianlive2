package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.j */
/* loaded from: classes.dex */
public final class Id3Peeker {

    /* renamed from: a */
    private final ParsableByteArray f14085a = new ParsableByteArray(10);

    @Nullable
    /* renamed from: a */
    public Metadata m23100a(ExtractorInput fVar, @Nullable Id3Decoder.AbstractC2235a aVar) throws IOException, InterruptedException {
        Metadata metadata = null;
        int i = 0;
        while (true) {
            try {
                fVar.mo23126c(this.f14085a.f18482a, 0, 10);
                this.f14085a.m20190c(0);
                if (this.f14085a.m20177m() != Id3Decoder.f15460b) {
                    break;
                }
                this.f14085a.m20188d(3);
                int x = this.f14085a.m20166x();
                int i2 = x + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f14085a.f18482a, 0, bArr, 0, 10);
                    fVar.mo23126c(bArr, 10, x);
                    metadata = new Id3Decoder(aVar).m22495a(bArr, i2);
                } else {
                    fVar.mo23127c(x);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        fVar.mo23139a();
        fVar.mo23127c(i);
        return metadata;
    }
}
