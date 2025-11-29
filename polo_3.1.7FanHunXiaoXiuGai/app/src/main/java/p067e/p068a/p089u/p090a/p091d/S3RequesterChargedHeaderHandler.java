package p067e.p068a.p089u.p090a.p091d;

import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p089u.p090a.p091d.S3RequesterChargedResult;

/* renamed from: e.a.u.a.d.u */
/* loaded from: classes.dex */
public class S3RequesterChargedHeaderHandler<T extends S3RequesterChargedResult> implements HeaderHandler<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p067e.p068a.p089u.p090a.p091d.HeaderHandler
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo10576a(Object obj, HttpResponse fVar) {
        m10581a((S3RequesterChargedHeaderHandler<T>) ((S3RequesterChargedResult) obj), fVar);
    }

    /* renamed from: a */
    public void m10581a(T t, HttpResponse fVar) {
        t.setRequesterCharged(fVar.m10836b().get("x-amz-request-charged") != null);
    }
}
