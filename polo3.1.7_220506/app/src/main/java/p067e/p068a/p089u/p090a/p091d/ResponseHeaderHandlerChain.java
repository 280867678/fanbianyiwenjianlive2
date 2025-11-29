package p067e.p068a.p089u.p090a.p091d;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import p067e.p068a.AmazonWebServiceResponse;
import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p096v.Unmarshaller;

/* renamed from: e.a.u.a.d.m */
/* loaded from: classes.dex */
public class ResponseHeaderHandlerChain<T> extends S3XmlResponseHandler<T> {

    /* renamed from: e */
    public final List<HeaderHandler<T>> f12033e;

    public ResponseHeaderHandlerChain(Unmarshaller<T, InputStream> aVar, HeaderHandler<T>... eVarArr) {
        super(aVar);
        this.f12033e = Arrays.asList(eVarArr);
    }

    @Override // p067e.p068a.p089u.p090a.p091d.S3XmlResponseHandler, p067e.p068a.p072m.HttpResponseHandler
    /* renamed from: a */
    public AmazonWebServiceResponse<T> mo10541a(HttpResponse fVar) throws Exception {
        AmazonWebServiceResponse<T> a = super.mo10541a(fVar);
        T b = a.m11003b();
        if (b != null) {
            for (HeaderHandler<T> eVar : this.f12033e) {
                eVar.mo10576a(b, fVar);
            }
        }
        return a;
    }
}
