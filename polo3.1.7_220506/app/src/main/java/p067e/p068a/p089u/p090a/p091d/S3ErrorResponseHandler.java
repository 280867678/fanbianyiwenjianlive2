package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p010s3.model.AmazonS3Exception;
import com.amazonaws.util.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.Document;
import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p072m.HttpResponseHandler;
import p067e.p068a.p075o.Log;
import p067e.p068a.p097w.XpathUtils;

/* renamed from: e.a.u.a.d.p */
/* loaded from: classes.dex */
public class S3ErrorResponseHandler implements HttpResponseHandler<AmazonServiceException> {

    /* renamed from: a */
    public static final Log f12035a = LogFactory.m21444a(S3ErrorResponseHandler.class);

    @Override // p067e.p068a.p072m.HttpResponseHandler
    /* renamed from: a */
    public boolean mo10582a() {
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p068a.p072m.HttpResponseHandler
    /* renamed from: a */
    public AmazonServiceException mo10541a(HttpResponse fVar) throws IOException {
        InputStream a = fVar.m10837a();
        if (a == null) {
            return m10586a(fVar.m10833e(), fVar);
        }
        try {
            String iOUtils = IOUtils.toString(a);
            try {
                Document a2 = XpathUtils.m10438a(iOUtils);
                String b = XpathUtils.m10435b("Error/Message", a2);
                String b2 = XpathUtils.m10435b("Error/Code", a2);
                String b3 = XpathUtils.m10435b("Error/RequestId", a2);
                String b4 = XpathUtils.m10435b("Error/HostId", a2);
                AmazonS3Exception amazonS3Exception = new AmazonS3Exception(b);
                int d = fVar.m10834d();
                amazonS3Exception.setStatusCode(d);
                amazonS3Exception.setErrorType(m10587a(d));
                amazonS3Exception.setErrorCode(b2);
                amazonS3Exception.setRequestId(b3);
                amazonS3Exception.setExtendedRequestId(b4);
                amazonS3Exception.setCloudFrontId(fVar.m10836b().get("X-Amz-Cf-Id"));
                return amazonS3Exception;
            } catch (Exception e) {
                if (f12035a.mo10793a()) {
                    Log cVar = f12035a;
                    cVar.mo10791a("Failed in parsing the response as XML: " + iOUtils, e);
                }
                return m10586a(iOUtils, fVar);
            }
        } catch (IOException e2) {
            if (f12035a.mo10793a()) {
                f12035a.mo10791a("Failed in reading the error response", e2);
            }
            return m10586a(fVar.m10833e(), fVar);
        }
    }

    /* renamed from: a */
    public final AmazonS3Exception m10586a(String str, HttpResponse fVar) {
        AmazonS3Exception amazonS3Exception = new AmazonS3Exception(str);
        int d = fVar.m10834d();
        amazonS3Exception.setErrorCode(d + ConstantUtils.PLACEHOLDER_STR_ONE + fVar.m10833e());
        amazonS3Exception.setStatusCode(d);
        amazonS3Exception.setErrorType(m10587a(d));
        Map<String, String> b = fVar.m10836b();
        amazonS3Exception.setRequestId(b.get("x-amz-request-id"));
        amazonS3Exception.setExtendedRequestId(b.get("x-amz-id-2"));
        amazonS3Exception.setCloudFrontId(b.get("X-Amz-Cf-Id"));
        HashMap hashMap = new HashMap();
        hashMap.put("x-amz-bucket-region", b.get("x-amz-bucket-region"));
        amazonS3Exception.setAdditionalDetails(hashMap);
        return amazonS3Exception;
    }

    /* renamed from: a */
    public final AmazonServiceException.ErrorType m10587a(int i) {
        return i >= 500 ? AmazonServiceException.ErrorType.Service : AmazonServiceException.ErrorType.Client;
    }
}
