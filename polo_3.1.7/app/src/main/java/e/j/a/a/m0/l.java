package e.j.a.a.m0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import e.j.a.a.o0.g.b;
import e.j.a.a.w0.v;
import java.io.EOFException;
import java.io.IOException;

/* compiled from: Id3Peeker.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final v f9229a = new v(10);

    @Nullable
    public Metadata a(h hVar, @Nullable b.a aVar) throws IOException, InterruptedException {
        Metadata metadata = null;
        int i2 = 0;
        while (true) {
            try {
                hVar.a(this.f9229a.f10906a, 0, 10);
                this.f9229a.e(0);
                if (this.f9229a.x() != b.f9803b) {
                    break;
                }
                this.f9229a.f(3);
                int t = this.f9229a.t();
                int i3 = t + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i3];
                    System.arraycopy(this.f9229a.f10906a, 0, bArr, 0, 10);
                    hVar.a(bArr, 10, t);
                    metadata = new b(aVar).a(bArr, i3);
                } else {
                    hVar.a(t);
                }
                i2 += i3;
            } catch (EOFException unused) {
            }
        }
        hVar.c();
        hVar.a(i2);
        return metadata;
    }
}
