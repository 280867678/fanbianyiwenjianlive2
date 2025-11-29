package p007b.p012b.p013a.p016c.p018b;

import java.io.IOException;
import java.nio.ByteOrder;
import p007b.p012b.p013a.C0592F;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.c.b.g */
public class C0649g implements C0592F.AbstractC0594b<byte[]> {

    /* renamed from: a */
    public final /* synthetic */ C0650h f222a;

    public C0649g(C0650h hVar) {
        this.f222a = hVar;
    }

    /* renamed from: a */
    public void mo11245a(byte[] bArr) {
        if (((short) ((int) this.f222a.f227e.f229l.getValue())) != C0651i.m193a(bArr, 0, ByteOrder.LITTLE_ENDIAN)) {
            this.f222a.f227e.mo11341b(new IOException("CRC mismatch"));
            return;
        }
        this.f222a.f227e.f229l.reset();
        C0650h hVar = this.f222a;
        C0651i iVar = hVar.f227e;
        iVar.f228k = false;
        iVar.mo11474a(hVar.f225c);
    }
}
