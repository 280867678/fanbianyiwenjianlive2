package p448h.p449i0.p456i;

import java.io.IOException;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.i0.i.n */
/* loaded from: classes2.dex */
public final class C7441n extends IOException {

    /* renamed from: a */
    public final EnumC7394b f27197a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7441n(EnumC7394b enumC7394b) {
        super("stream was reset: " + enumC7394b);
        C7234l.m30617e(enumC7394b, "errorCode");
        this.f27197a = enumC7394b;
    }
}
