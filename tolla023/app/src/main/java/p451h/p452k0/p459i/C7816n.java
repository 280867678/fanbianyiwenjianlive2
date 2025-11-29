package p451h.p452k0.p459i;

import java.io.IOException;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.k0.i.n */
/* loaded from: classes2.dex */
public final class C7816n extends IOException {

    /* renamed from: a */
    public final EnumC7769b f30809a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7816n(EnumC7769b enumC7769b) {
        super("stream was reset: " + enumC7769b);
        C7603l.m1980e(enumC7769b, "errorCode");
        this.f30809a = enumC7769b;
    }
}
