package p067e.p068a.p089u.p090a.p091d;

import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p089u.p090a.p091d.S3VersionResult;

/* renamed from: e.a.u.a.d.x */
/* loaded from: classes.dex */
public class S3VersionHeaderHandler<T extends S3VersionResult> implements HeaderHandler<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p067e.p068a.p089u.p090a.p091d.HeaderHandler
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo10576a(Object obj, HttpResponse fVar) {
        m10577a((S3VersionHeaderHandler<T>) ((S3VersionResult) obj), fVar);
    }

    /* renamed from: a */
    public void m10577a(T t, HttpResponse fVar) {
        t.setVersionId(fVar.m10836b().get("x-amz-version-id"));
    }
}
