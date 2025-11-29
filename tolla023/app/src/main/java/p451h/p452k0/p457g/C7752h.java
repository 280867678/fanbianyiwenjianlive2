package p451h.p452k0.p457g;

import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7666f0;
import p451h.C7924y;
import p466i.AbstractC7954h;

/* renamed from: h.k0.g.h */
/* loaded from: classes2.dex */
public final class C7752h extends AbstractC7666f0 {

    /* renamed from: a */
    private final String f30558a;

    /* renamed from: b */
    private final long f30559b;

    /* renamed from: c */
    private final AbstractC7954h f30560c;

    public C7752h(String str, long j, AbstractC7954h abstractC7954h) {
        C7603l.m1980e(abstractC7954h, "source");
        this.f30558a = str;
        this.f30559b = j;
        this.f30560c = abstractC7954h;
    }

    @Override // p451h.AbstractC7666f0
    public long contentLength() {
        return this.f30559b;
    }

    @Override // p451h.AbstractC7666f0
    public C7924y contentType() {
        String str = this.f30558a;
        if (str != null) {
            return C7924y.f31064c.m750b(str);
        }
        return null;
    }

    @Override // p451h.AbstractC7666f0
    public AbstractC7954h source() {
        return this.f30560c;
    }
}
