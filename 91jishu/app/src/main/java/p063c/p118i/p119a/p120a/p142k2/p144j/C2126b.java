package p063c.p118i.p119a.p120a.p142k2.p144j;

import java.nio.ByteBuffer;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2120h;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2117e;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.k2.j.b */
/* loaded from: classes.dex */
public final class C2126b extends AbstractC2120h {
    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2120h
    /* renamed from: b */
    protected C2110a mo18540b(C2117e c2117e, ByteBuffer byteBuffer) {
        return new C2110a(m18620c(new C2437b0(byteBuffer.array(), byteBuffer.limit())));
    }

    /* renamed from: c */
    public C2124a m18620c(C2437b0 c2437b0) {
        return new C2124a((String) C2445f.m17560e(c2437b0.m17584x()), (String) C2445f.m17560e(c2437b0.m17584x()), c2437b0.m17619F(), c2437b0.m17619F(), Arrays.copyOfRange(c2437b0.m17604d(), c2437b0.m17603e(), c2437b0.m17602f()));
    }
}
