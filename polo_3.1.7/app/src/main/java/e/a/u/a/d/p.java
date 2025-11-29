package e.a.u.a.d;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import com.amazonaws.util.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import e.a.m.f;
import e.a.m.g;
import e.a.o.c;
import e.a.w.s;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.Document;

/* compiled from: S3ErrorResponseHandler.java */
/* loaded from: classes.dex */
public class p implements g<AmazonServiceException> {

    /* renamed from: a  reason: collision with root package name */
    public static final c f7793a = LogFactory.a(p.class);

    @Override // e.a.m.g
    public boolean a() {
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.a.m.g
    public AmazonServiceException a(f fVar) throws IOException {
        InputStream a2 = fVar.a();
        if (a2 == null) {
            return a(fVar.e(), fVar);
        }
        try {
            String iOUtils = IOUtils.toString(a2);
            try {
                Document a3 = s.a(iOUtils);
                String b2 = s.b("Error/Message", a3);
                String b3 = s.b("Error/Code", a3);
                String b4 = s.b("Error/RequestId", a3);
                String b5 = s.b("Error/HostId", a3);
                AmazonS3Exception amazonS3Exception = new AmazonS3Exception(b2);
                int d2 = fVar.d();
                amazonS3Exception.setStatusCode(d2);
                amazonS3Exception.setErrorType(a(d2));
                amazonS3Exception.setErrorCode(b3);
                amazonS3Exception.setRequestId(b4);
                amazonS3Exception.setExtendedRequestId(b5);
                amazonS3Exception.setCloudFrontId(fVar.b().get("X-Amz-Cf-Id"));
                return amazonS3Exception;
            } catch (Exception e2) {
                if (f7793a.a()) {
                    c cVar = f7793a;
                    cVar.a("Failed in parsing the response as XML: " + iOUtils, e2);
                }
                return a(iOUtils, fVar);
            }
        } catch (IOException e3) {
            if (f7793a.a()) {
                f7793a.a("Failed in reading the error response", e3);
            }
            return a(fVar.e(), fVar);
        }
    }

    public final AmazonS3Exception a(String str, f fVar) {
        AmazonS3Exception amazonS3Exception = new AmazonS3Exception(str);
        int d2 = fVar.d();
        amazonS3Exception.setErrorCode(d2 + ConstantUtils.PLACEHOLDER_STR_ONE + fVar.e());
        amazonS3Exception.setStatusCode(d2);
        amazonS3Exception.setErrorType(a(d2));
        Map<String, String> b2 = fVar.b();
        amazonS3Exception.setRequestId(b2.get("x-amz-request-id"));
        amazonS3Exception.setExtendedRequestId(b2.get("x-amz-id-2"));
        amazonS3Exception.setCloudFrontId(b2.get("X-Amz-Cf-Id"));
        HashMap hashMap = new HashMap();
        hashMap.put("x-amz-bucket-region", b2.get("x-amz-bucket-region"));
        amazonS3Exception.setAdditionalDetails(hashMap);
        return amazonS3Exception;
    }

    public final AmazonServiceException.ErrorType a(int i2) {
        return i2 >= 500 ? AmazonServiceException.ErrorType.Service : AmazonServiceException.ErrorType.Client;
    }
}
