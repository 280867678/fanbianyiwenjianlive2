package d.l.c;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class p4 extends l4 {
    public p4() {
        a("PING", (String) null);
        a("0");
        a(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // d.l.c.l4
    /* renamed from: a */
    public ByteBuffer mo5820a(ByteBuffer byteBuffer) {
        return m5823a().length == 0 ? byteBuffer : super.mo5820a(byteBuffer);
    }

    @Override // d.l.c.l4
    public int c() {
        if (m5823a().length == 0) {
            return 0;
        }
        return super.c();
    }
}
