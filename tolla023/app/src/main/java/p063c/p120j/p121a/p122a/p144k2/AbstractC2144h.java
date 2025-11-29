package p063c.p120j.p121a.p122a.p144k2;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.k2.h */
/* loaded from: classes.dex */
public abstract class AbstractC2144h implements AbstractC2138c {
    @Override // p063c.p120j.p121a.p122a.p144k2.AbstractC2138c
    /* renamed from: a */
    public final C2134a mo19633a(C2141e c2141e) {
        ByteBuffer byteBuffer = (ByteBuffer) C2469f.m18567e(c2141e.f7757c);
        C2469f.m18571a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (c2141e.m20851j()) {
            return null;
        }
        return mo19547b(c2141e, byteBuffer);
    }

    /* renamed from: b */
    protected abstract C2134a mo19547b(C2141e c2141e, ByteBuffer byteBuffer);
}
