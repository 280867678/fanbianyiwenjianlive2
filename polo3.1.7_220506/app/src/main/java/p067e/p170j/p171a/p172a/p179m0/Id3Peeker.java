package p067e.p170j.p171a.p172a.p179m0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.io.EOFException;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p190o0.p192g.Id3Decoder;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.l */
/* loaded from: classes.dex */
public final class Id3Peeker {

    /* renamed from: a */
    public final ParsableByteArray f13858a = new ParsableByteArray(10);

    @Nullable
    /* renamed from: a */
    public Metadata m8284a(ExtractorInput hVar, @Nullable Id3Decoder.AbstractC4478a aVar) throws IOException, InterruptedException {
        Metadata metadata = null;
        int i = 0;
        while (true) {
            try {
                hVar.mo8295a(this.f13858a.f16474a, 0, 10);
                this.f13858a.m6115e(0);
                if (this.f13858a.m6095x() != Id3Decoder.f14834b) {
                    break;
                }
                this.f13858a.m6113f(3);
                int t = this.f13858a.m6099t();
                int i2 = t + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f13858a.f16474a, 0, bArr, 0, 10);
                    hVar.mo8295a(bArr, 10, t);
                    metadata = new Id3Decoder(aVar).m7742a(bArr, i2);
                } else {
                    hVar.mo8297a(t);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        hVar.mo8290c();
        hVar.mo8297a(i);
        return metadata;
    }
}
