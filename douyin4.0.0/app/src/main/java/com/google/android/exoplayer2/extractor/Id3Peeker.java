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
    private final ParsableByteArray f16111a = new ParsableByteArray(10);

    @Nullable
    /* renamed from: a */
    public Metadata m25685a(ExtractorInput fVar, @Nullable Id3Decoder.AbstractC2597a aVar) throws IOException, InterruptedException {
        Metadata metadata = null;
        int i = 0;
        while (true) {
            try {
                fVar.mo25711c(this.f16111a.f20508a, 0, 10);
                this.f16111a.m22775c(0);
                if (this.f16111a.m22762m() != Id3Decoder.f17486b) {
                    break;
                }
                this.f16111a.m22773d(3);
                int x = this.f16111a.m22751x();
                int i2 = x + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f16111a.f20508a, 0, bArr, 0, 10);
                    fVar.mo25711c(bArr, 10, x);
                    metadata = new Id3Decoder(aVar).m25080a(bArr, i2);
                } else {
                    fVar.mo25712c(x);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        fVar.mo25724a();
        fVar.mo25712c(i);
        return metadata;
    }
}
