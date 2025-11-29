package b.b.a.c.b;

import b.b.a.F;
import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public class e implements F.b<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f80a;

    public e(h hVar) {
        this.f80a = hVar;
    }

    public void a(byte[] bArr) {
        h hVar = this.f80a;
        if (hVar.f84b) {
            hVar.e.l.update(bArr, 0, 2);
        }
        this.f80a.d.a(i.a(bArr, 0, ByteOrder.LITTLE_ENDIAN) & ISelectionInterface.HELD_NOTHING, new d(this));
    }
}
