package p063c.p118i.p119a.p120a.p142k2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.k2.h */
/* loaded from: classes.dex */
public abstract class AbstractC2120h implements AbstractC2114c {
    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2114c
    /* renamed from: a */
    public final C2110a mo18626a(C2117e c2117e) {
        ByteBuffer byteBuffer = (ByteBuffer) C2445f.m17560e(c2117e.f7729c);
        C2445f.m17564a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (c2117e.m19844j()) {
            return null;
        }
        return mo18540b(c2117e, byteBuffer);
    }

    /* renamed from: b */
    protected abstract C2110a mo18540b(C2117e c2117e, ByteBuffer byteBuffer);
}
