package p067e.p068a.p089u.p090a.p093f.p094r;

import p067e.p068a.AmazonWebServiceResponse;
import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p089u.p090a.p091d.AbstractS3ResponseHandler;
import p067e.p068a.p089u.p090a.p093f.HeadBucketResult;

/* renamed from: e.a.u.a.f.r.d */
/* loaded from: classes.dex */
public class HeadBucketResultHandler extends AbstractS3ResponseHandler<HeadBucketResult> {
    @Override // p067e.p068a.p072m.HttpResponseHandler
    /* renamed from: a */
    public AmazonWebServiceResponse<HeadBucketResult> mo10541a(HttpResponse fVar) throws Exception {
        AmazonWebServiceResponse<HeadBucketResult> cVar = new AmazonWebServiceResponse<>();
        HeadBucketResult dVar = new HeadBucketResult();
        dVar.m10568a(fVar.m10836b().get("x-amz-bucket-region"));
        cVar.m11004a((AmazonWebServiceResponse<HeadBucketResult>) dVar);
        return cVar;
    }
}
