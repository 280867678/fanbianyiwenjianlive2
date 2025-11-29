package p509g.p511g.p512d;

import p509g.p511g.PlatformImplementations;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: g.g.d.a */
/* loaded from: classes2.dex */
public class JDK7PlatformImplementations extends PlatformImplementations {
    @Override // p509g.p511g.PlatformImplementations
    /* renamed from: a */
    public void mo386a(Throwable th, Throwable th2) {
        Intrinsics.m373b(th, "cause");
        Intrinsics.m373b(th2, "exception");
        th.addSuppressed(th2);
    }
}
