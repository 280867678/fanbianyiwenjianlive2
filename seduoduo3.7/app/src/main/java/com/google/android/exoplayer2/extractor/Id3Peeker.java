package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes.dex */
public final class Id3Peeker {

    /* renamed from: a */
    public final ParsableByteArray f15083a = new ParsableByteArray(10);

    @Nullable
    /* renamed from: a */
    public Metadata m29314a(ExtractorInput extractorInput, @Nullable Id3Decoder.FramePredicate framePredicate) throws IOException {
        Metadata metadata = null;
        int i = 0;
        while (true) {
            try {
                extractorInput.mo29322b(this.f15083a.m25506c(), 0, 10);
                this.f15083a.m25499f(0);
                if (this.f15083a.m25478z() != 4801587) {
                    break;
                }
                this.f15083a.m25497g(3);
                int v = this.f15083a.m25482v();
                int i2 = v + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f15083a.m25506c(), 0, bArr, 0, 10);
                    extractorInput.mo29322b(bArr, 10, v);
                    metadata = new Id3Decoder(framePredicate).m28477a(bArr, i2);
                } else {
                    extractorInput.mo29327a(v);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        extractorInput.mo29319e();
        extractorInput.mo29327a(i);
        return metadata;
    }
}
