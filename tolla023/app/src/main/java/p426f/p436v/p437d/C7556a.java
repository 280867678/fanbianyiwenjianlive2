package p426f.p436v.p437d;

import p426f.p436v.C7552a;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.v.d.a */
/* loaded from: classes2.dex */
public class C7556a extends C7552a {
    @Override // p426f.p436v.C7552a
    /* renamed from: a */
    public void mo2008a(Throwable th, Throwable th2) {
        C7603l.m1980e(th, "cause");
        C7603l.m1980e(th2, "exception");
        th.addSuppressed(th2);
    }
}
