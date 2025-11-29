package e.a.u.a.d;

import e.a.m.f;
import e.a.u.a.d.v;

/* compiled from: S3RequesterChargedHeaderHandler.java */
/* loaded from: classes.dex */
public class u<T extends v> implements e<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // e.a.u.a.d.e
    public /* bridge */ /* synthetic */ void a(Object obj, f fVar) {
        a((u<T>) ((v) obj), fVar);
    }

    public void a(T t, f fVar) {
        t.setRequesterCharged(fVar.b().get("x-amz-request-charged") != null);
    }
}
