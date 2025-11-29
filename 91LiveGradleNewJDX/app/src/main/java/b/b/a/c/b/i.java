package b.b.a.c.b;

import b.b.a.F;
import b.b.a.n;
import b.b.a.p;
import java.nio.ByteOrder;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* loaded from: classes2.dex */
public class i extends j {
    public boolean k = true;
    public CRC32 l = new CRC32();

    public i() {
        super(new Inflater(true));
    }

    public static short a(byte[] bArr, int i, ByteOrder byteOrder) {
        int i2;
        byte b2;
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            i2 = bArr[i] << 8;
            b2 = bArr[i + 1];
        } else {
            i2 = bArr[i + 1] << 8;
            b2 = bArr[i];
        }
        return (short) ((b2 & 255) | i2);
    }

    @Override // b.b.a.c.b.j, b.b.a.u, b.b.a.a.c
    public void a(p pVar, n nVar) {
        if (this.k) {
            F f = new F(pVar);
            f.a(10, new h(this, pVar, f));
            return;
        }
        super.a(pVar, nVar);
    }
}
