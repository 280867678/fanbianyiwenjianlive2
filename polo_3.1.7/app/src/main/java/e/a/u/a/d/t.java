package e.a.u.a.d;

import com.amazonaws.services.s3.model.S3Object;
import e.a.c;
import e.a.m.f;
import e.a.u.a.f.m;

/* compiled from: S3ObjectResponseHandler.java */
/* loaded from: classes.dex */
public class t extends b<S3Object> {
    @Override // e.a.u.a.d.b, e.a.m.g
    public boolean a() {
        return true;
    }

    @Override // e.a.m.g
    public c<S3Object> a(f fVar) throws Exception {
        S3Object s3Object = new S3Object();
        c<S3Object> b2 = b(fVar);
        if (fVar.b().get("x-amz-website-redirect-location") != null) {
            s3Object.setRedirectLocation(fVar.b().get("x-amz-website-redirect-location"));
        }
        if (fVar.b().get("x-amz-request-charged") != null) {
            s3Object.setRequesterCharged(true);
        }
        if (fVar.b().get("x-amz-tagging-count") != null) {
            s3Object.setTaggingCount(Integer.valueOf(Integer.parseInt(fVar.b().get("x-amz-tagging-count"))));
        }
        a(fVar, s3Object.getObjectMetadata());
        s3Object.setObjectContent(new m(fVar.a()));
        b2.a((c<S3Object>) s3Object);
        return b2;
    }
}
