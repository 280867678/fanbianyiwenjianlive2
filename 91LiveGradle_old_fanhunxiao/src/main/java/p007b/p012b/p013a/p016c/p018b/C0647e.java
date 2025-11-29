package p007b.p012b.p013a.p016c.p018b;

import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.nio.ByteOrder;
import p007b.p012b.p013a.C0592F;

/* renamed from: b.b.a.c.b.e */
class C0647e implements C0592F.AbstractC0594b<byte[]> {

    /* renamed from: a */
    public final /* synthetic */ C0650h f220a;

    public C0647e(C0650h hVar) {
        this.f220a = hVar;
    }

    /* renamed from: a */
    public void mo11245a(byte[] bArr) {
        C0650h hVar = this.f220a;
        if (hVar.f224b) {
            hVar.f227e.f229l.update(bArr, 0, 2);
        }
        this.f220a.f226d.mo11250a(C0651i.m193a(bArr, 0, ByteOrder.LITTLE_ENDIAN) & ISelectionInterface.HELD_NOTHING, new C0646d(this));
    }
}
