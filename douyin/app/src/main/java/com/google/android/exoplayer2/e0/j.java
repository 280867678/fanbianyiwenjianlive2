package com.google.android.exoplayer2.e0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.a;
import com.google.android.exoplayer2.util.q;
import java.io.EOFException;
import java.io.IOException;

/* compiled from: Id3Peeker.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private final q f4635a = new q(10);

    @Nullable
    public Metadata a(f fVar, @Nullable a.b bVar) throws IOException, InterruptedException {
        Metadata metadata = null;
        int i = 0;
        while (true) {
            try {
                fVar.a(this.f4635a.f5683a, 0, 10);
                this.f4635a.e(0);
                if (this.f4635a.A() != a.f4966d) {
                    break;
                }
                this.f4635a.f(3);
                int w = this.f4635a.w();
                int i2 = w + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f4635a.f5683a, 0, bArr, 0, 10);
                    fVar.a(bArr, 10, w);
                    metadata = new a(bVar).a(bArr, i2);
                } else {
                    fVar.a(w);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        fVar.c();
        fVar.a(i);
        return metadata;
    }
}
