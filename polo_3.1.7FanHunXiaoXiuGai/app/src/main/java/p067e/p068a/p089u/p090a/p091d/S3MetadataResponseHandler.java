package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.services.p010s3.model.ObjectMetadata;
import p067e.p068a.AmazonWebServiceResponse;
import p067e.p068a.p072m.HttpResponse;

/* renamed from: e.a.u.a.d.s */
/* loaded from: classes.dex */
public class S3MetadataResponseHandler extends AbstractS3ResponseHandler<ObjectMetadata> {
    @Override // p067e.p068a.p072m.HttpResponseHandler
    /* renamed from: a */
    public AmazonWebServiceResponse<ObjectMetadata> mo10541a(HttpResponse fVar) throws Exception {
        ObjectMetadata objectMetadata = new ObjectMetadata();
        m10616a(fVar, objectMetadata);
        AmazonWebServiceResponse<ObjectMetadata> b = m10615b(fVar);
        b.m11004a((AmazonWebServiceResponse<ObjectMetadata>) objectMetadata);
        return b;
    }
}
