package b.b.a.c.b;

import b.b.a.F;
import java.io.IOException;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public class g implements F.b<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f82a;

    public g(h hVar) {
        this.f82a = hVar;
    }

    public void a(byte[] bArr) {
        if (((short) this.f82a.e.l.getValue()) != i.a(bArr, 0, ByteOrder.LITTLE_ENDIAN)) {
            this.f82a.e.b(new IOException("CRC mismatch"));
            return;
        }
        this.f82a.e.l.reset();
        h hVar = this.f82a;
        i iVar = hVar.e;
        iVar.k = false;
        iVar.a(hVar.c);
    }
}
