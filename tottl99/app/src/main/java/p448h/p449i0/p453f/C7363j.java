package p448h.p449i0.p453f;

import java.io.IOException;
import p423f.C7061b;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.i0.f.j */
/* loaded from: classes2.dex */
public final class C7363j extends RuntimeException {

    /* renamed from: a */
    private IOException f26911a;

    /* renamed from: b */
    private final IOException f26912b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7363j(IOException iOException) {
        super(iOException);
        C7234l.m30617e(iOException, "firstConnectException");
        this.f26912b = iOException;
        this.f26911a = iOException;
    }

    /* renamed from: a */
    public final void mo25504a(IOException iOException) {
        C7234l.m30617e(iOException, "e");
        C7061b.m30233a(this.f26912b, iOException);
        this.f26911a = iOException;
    }

    /* renamed from: b */
    public final IOException mo25505b() {
        return this.f26912b;
    }

    /* renamed from: c */
    public final IOException mo25506c() {
        return this.f26911a;
    }
}
