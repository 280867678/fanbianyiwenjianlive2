package p067e.p068a.p089u.p090a.p091d;

import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p089u.p090a.p091d.ServerSideEncryptionResult;

/* renamed from: e.a.u.a.d.b0 */
/* loaded from: classes.dex */
public class ServerSideEncryptionHeaderHandler<T extends ServerSideEncryptionResult> implements HeaderHandler<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p067e.p068a.p089u.p090a.p091d.HeaderHandler
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo10576a(Object obj, HttpResponse fVar) {
        m10614a((ServerSideEncryptionHeaderHandler<T>) ((ServerSideEncryptionResult) obj), fVar);
    }

    /* renamed from: a */
    public void m10614a(T t, HttpResponse fVar) {
        t.setSSEAlgorithm(fVar.m10836b().get("x-amz-server-side-encryption"));
        t.setSSECustomerAlgorithm(fVar.m10836b().get("x-amz-server-side-encryption-customer-algorithm"));
        t.setSSECustomerKeyMd5(fVar.m10836b().get("x-amz-server-side-encryption-customer-key-MD5"));
    }
}
