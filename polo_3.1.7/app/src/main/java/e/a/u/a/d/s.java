package e.a.u.a.d;

import com.amazonaws.services.s3.model.ObjectMetadata;
import e.a.c;
import e.a.m.f;

/* compiled from: S3MetadataResponseHandler.java */
/* loaded from: classes.dex */
public class s extends b<ObjectMetadata> {
    @Override // e.a.m.g
    public c<ObjectMetadata> a(f fVar) throws Exception {
        ObjectMetadata objectMetadata = new ObjectMetadata();
        a(fVar, objectMetadata);
        c<ObjectMetadata> b2 = b(fVar);
        b2.a((c<ObjectMetadata>) objectMetadata);
        return b2;
    }
}
