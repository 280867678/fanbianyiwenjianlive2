package e.a.u.a.d;

import e.a.m.f;
import e.a.u.a.d.c0;

/* compiled from: ServerSideEncryptionHeaderHandler.java */
/* loaded from: classes.dex */
public class b0<T extends c0> implements e<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // e.a.u.a.d.e
    public /* bridge */ /* synthetic */ void a(Object obj, f fVar) {
        a((b0<T>) ((c0) obj), fVar);
    }

    public void a(T t, f fVar) {
        t.setSSEAlgorithm(fVar.b().get("x-amz-server-side-encryption"));
        t.setSSECustomerAlgorithm(fVar.b().get("x-amz-server-side-encryption-customer-algorithm"));
        t.setSSECustomerKeyMd5(fVar.b().get("x-amz-server-side-encryption-customer-key-MD5"));
    }
}
