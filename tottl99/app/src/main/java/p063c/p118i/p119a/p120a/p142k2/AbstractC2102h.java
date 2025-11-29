package p063c.p118i.p119a.p120a.p142k2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.k2.h */
/* loaded from: classes.dex */
public abstract class AbstractC2102h implements AbstractC2096c {
    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2096c
    /* renamed from: a */
    public final C2092a mo7983a(C2099e c2099e) {
        ByteBuffer byteBuffer = (ByteBuffer) C2427f.m11766e(c2099e.f7723c);
        C2427f.m11762a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (c2099e.mo7381j()) {
            return null;
        }
        return mo7988b(c2099e, byteBuffer);
    }

    /* renamed from: b */
    protected abstract C2092a mo7988b(C2099e c2099e, ByteBuffer byteBuffer);
}
