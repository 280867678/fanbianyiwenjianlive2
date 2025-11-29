package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.logging.LogFactory;
import java.io.InputStream;
import p067e.p068a.AmazonWebServiceResponse;
import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p075o.Log;
import p067e.p068a.p096v.Unmarshaller;

/* renamed from: e.a.u.a.d.z */
/* loaded from: classes.dex */
public class S3XmlResponseHandler<T> extends AbstractS3ResponseHandler<T> {

    /* renamed from: d */
    public static final Log f12042d = LogFactory.m21443a("com.amazonaws.request");

    /* renamed from: c */
    public Unmarshaller<T, InputStream> f12043c;

    public S3XmlResponseHandler(Unmarshaller<T, InputStream> aVar) {
        this.f12043c = aVar;
    }

    @Override // p067e.p068a.p072m.HttpResponseHandler
    /* renamed from: a */
    public AmazonWebServiceResponse<T> mo10541a(HttpResponse fVar) throws Exception {
        AmazonWebServiceResponse<T> b = m10615b(fVar);
        fVar.m10836b();
        if (this.f12043c != null) {
            f12042d.mo10783e("Beginning to parse service response XML");
            T a = this.f12043c.mo10524a(fVar.m10837a());
            f12042d.mo10783e("Done parsing service response XML");
            b.m11004a((AmazonWebServiceResponse<T>) a);
        }
        return b;
    }
}
