package com.google.android.exoplayer2.extractor;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.C6287a;
import com.google.android.exoplayer2.util.C6836r;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.j */
/* loaded from: classes4.dex */
public final class C6196j {

    /* renamed from: a */
    private final C6836r f18948a = new C6836r(10);

    @AbstractC0209ag
    /* renamed from: a */
    public Metadata m50287a(AbstractC6140f fVar, @AbstractC0209ag C6287a.AbstractC6289a aVar) throws IOException, InterruptedException {
        Metadata metadata = null;
        int i = 0;
        while (true) {
            try {
                fVar.mo50434c(this.f18948a.f22633a, 0, 10);
                this.f18948a.m47596c(0);
                if (this.f18948a.m47583m() != C6287a.f19613b) {
                    break;
                }
                this.f18948a.m47594d(3);
                int x = this.f18948a.m47572x();
                int i2 = x + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f18948a.f22633a, 0, bArr, 0, 10);
                    fVar.mo50434c(bArr, 10, x);
                    metadata = new C6287a(aVar).m49896a(bArr, i2);
                } else {
                    fVar.mo50435c(x);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        fVar.mo50447a();
        fVar.mo50435c(i);
        return metadata;
    }
}
