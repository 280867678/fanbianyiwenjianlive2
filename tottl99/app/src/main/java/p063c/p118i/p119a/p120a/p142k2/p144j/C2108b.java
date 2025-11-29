package p063c.p118i.p119a.p120a.p142k2.p144j;

import java.nio.ByteBuffer;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2102h;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2099e;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.k2.j.b */
/* loaded from: classes.dex */
public final class C2108b extends AbstractC2102h {
    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2102h
    /* renamed from: b */
    protected C2092a mo7988b(C2099e c2099e, ByteBuffer byteBuffer) {
        return new C2092a(mo8005c(new C2419b0(byteBuffer.array(), byteBuffer.limit())));
    }

    /* renamed from: c */
    public C2106a mo8005c(C2419b0 c2419b0) {
        return new C2106a((String) C2427f.m11766e(c2419b0.mo8890x()), (String) C2427f.m11766e(c2419b0.mo8890x()), c2419b0.mo8855F(), c2419b0.mo8855F(), Arrays.copyOfRange(c2419b0.mo8870d(), c2419b0.mo8871e(), c2419b0.mo8872f()));
    }
}
