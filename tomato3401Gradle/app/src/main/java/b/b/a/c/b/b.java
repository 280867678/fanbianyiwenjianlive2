package b.b.a.c.b;

import b.b.a.n;
import b.b.a.r;
import b.b.a.v;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class b extends v {
    public b(r rVar) {
        super(rVar);
    }

    @Override // b.b.a.v
    public n c(n nVar) {
        nVar.b(ByteBuffer.wrap((Integer.toString(nVar.m(), 16) + "\r\n").getBytes()));
        nVar.a(ByteBuffer.wrap("\r\n".getBytes()));
        return nVar;
    }

    @Override // b.b.a.m, b.b.a.r
    public void end() {
        b(Integer.MAX_VALUE);
        a(new n());
        b(0);
    }
}
