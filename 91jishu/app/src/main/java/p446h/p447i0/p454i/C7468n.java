package p446h.p447i0.p454i;

import java.io.IOException;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.i0.i.n */
/* loaded from: classes2.dex */
public final class C7468n extends IOException {

    /* renamed from: a */
    public final EnumC7421b f30046a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7468n(EnumC7421b enumC7421b) {
        super("stream was reset: " + enumC7421b);
        C7261l.m1863e(enumC7421b, "errorCode");
        this.f30046a = enumC7421b;
    }
}
