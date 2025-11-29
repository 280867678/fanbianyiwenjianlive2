package p423f.p433v.p434d;

import p423f.p433v.C7183a;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.v.d.a */
/* loaded from: classes2.dex */
public class C7187a extends C7183a {
    @Override // p423f.p433v.C7183a
    /* renamed from: a */
    public void mo25006a(Throwable th, Throwable th2) {
        C7234l.m30617e(th, "cause");
        C7234l.m30617e(th2, "exception");
        th.addSuppressed(th2);
    }
}
