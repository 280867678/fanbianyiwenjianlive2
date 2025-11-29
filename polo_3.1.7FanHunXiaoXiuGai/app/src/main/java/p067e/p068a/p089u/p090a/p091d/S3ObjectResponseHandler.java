package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.services.p010s3.model.S3Object;
import p067e.p068a.AmazonWebServiceResponse;
import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p089u.p090a.p093f.S3ObjectInputStream;

/* renamed from: e.a.u.a.d.t */
/* loaded from: classes.dex */
public class S3ObjectResponseHandler extends AbstractS3ResponseHandler<S3Object> {
    @Override // p067e.p068a.p089u.p090a.p091d.AbstractS3ResponseHandler, p067e.p068a.p072m.HttpResponseHandler
    /* renamed from: a */
    public boolean mo10582a() {
        return true;
    }

    @Override // p067e.p068a.p072m.HttpResponseHandler
    /* renamed from: a */
    public AmazonWebServiceResponse<S3Object> mo10541a(HttpResponse fVar) throws Exception {
        S3Object s3Object = new S3Object();
        AmazonWebServiceResponse<S3Object> b = m10615b(fVar);
        if (fVar.m10836b().get("x-amz-website-redirect-location") != null) {
            s3Object.setRedirectLocation(fVar.m10836b().get("x-amz-website-redirect-location"));
        }
        if (fVar.m10836b().get("x-amz-request-charged") != null) {
            s3Object.setRequesterCharged(true);
        }
        if (fVar.m10836b().get("x-amz-tagging-count") != null) {
            s3Object.setTaggingCount(Integer.valueOf(Integer.parseInt(fVar.m10836b().get("x-amz-tagging-count"))));
        }
        m10616a(fVar, s3Object.getObjectMetadata());
        s3Object.setObjectContent(new S3ObjectInputStream(fVar.m10837a()));
        b.m11004a((AmazonWebServiceResponse<S3Object>) s3Object);
        return b;
    }
}
