package p007b.p012b.p013a.p016c.p018b;

import java.nio.ByteOrder;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import p007b.p012b.p013a.AbstractC0710p;
import p007b.p012b.p013a.C0592F;
import p007b.p012b.p013a.C0707n;

/* renamed from: b.b.a.c.b.i */
public class C0651i extends C0652j {

    /* renamed from: k */
    public boolean f228k = true;

    /* renamed from: l */
    public CRC32 f229l = new CRC32();

    public C0651i() {
        super(new Inflater(true));
    }

    /* renamed from: a */
    public static short m193a(byte[] bArr, int i, ByteOrder byteOrder) {
        int i2;
        byte b;
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            i2 = bArr[i] << 8;
            b = bArr[i + 1];
        } else {
            i2 = bArr[i + 1] << 8;
            b = bArr[i];
        }
        return (short) ((b & 255) | i2);
    }

    @Override // p007b.p012b.p013a.p016c.p018b.C0652j, p007b.p012b.p013a.p014a.AbstractC0606c, p007b.p012b.p013a.C0716u
    /* renamed from: a */
    public void mo11251a(AbstractC0710p pVar, C0707n nVar) {
        if (this.f228k) {
            C0592F f = new C0592F(pVar);
            f.mo11250a(10, new C0650h(this, pVar, f));
            return;
        }
        super.mo11251a(pVar, nVar);
    }
}
