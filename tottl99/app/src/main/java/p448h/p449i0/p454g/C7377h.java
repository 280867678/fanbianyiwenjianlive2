package p448h.p449i0.p454g;

import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7296f0;
import p448h.C7533y;
import p462i.AbstractC7561h;

/* renamed from: h.i0.g.h */
/* loaded from: classes2.dex */
public final class C7377h extends AbstractC7296f0 {

    /* renamed from: a */
    private final String f26946a;

    /* renamed from: b */
    private final long f26947b;

    /* renamed from: c */
    private final AbstractC7561h f26948c;

    public C7377h(String str, long j, AbstractC7561h abstractC7561h) {
        C7234l.m30617e(abstractC7561h, "source");
        this.f26946a = str;
        this.f26947b = j;
        this.f26948c = abstractC7561h;
    }

    @Override // p448h.AbstractC7296f0
    public long contentLength() {
        return this.f26947b;
    }

    @Override // p448h.AbstractC7296f0
    public C7533y contentType() {
        String str = this.f26946a;
        if (str != null) {
            return C7533y.f27353c.mo25939b(str);
        }
        return null;
    }

    @Override // p448h.AbstractC7296f0
    public AbstractC7561h source() {
        return this.f26948c;
    }
}
