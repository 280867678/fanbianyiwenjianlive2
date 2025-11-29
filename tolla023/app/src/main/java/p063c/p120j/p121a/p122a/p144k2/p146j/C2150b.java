package p063c.p120j.p121a.p122a.p144k2.p146j;

import java.nio.ByteBuffer;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p144k2.AbstractC2144h;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2141e;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.k2.j.b */
/* loaded from: classes.dex */
public final class C2150b extends AbstractC2144h {
    @Override // p063c.p120j.p121a.p122a.p144k2.AbstractC2144h
    /* renamed from: b */
    protected C2134a mo19547b(C2141e c2141e, ByteBuffer byteBuffer) {
        return new C2134a(m19627c(new C2461b0(byteBuffer.array(), byteBuffer.limit())));
    }

    /* renamed from: c */
    public C2148a m19627c(C2461b0 c2461b0) {
        return new C2148a((String) C2469f.m18567e(c2461b0.m18591x()), (String) C2469f.m18567e(c2461b0.m18591x()), c2461b0.m18626F(), c2461b0.m18626F(), Arrays.copyOfRange(c2461b0.m18611d(), c2461b0.m18610e(), c2461b0.m18609f()));
    }
}
