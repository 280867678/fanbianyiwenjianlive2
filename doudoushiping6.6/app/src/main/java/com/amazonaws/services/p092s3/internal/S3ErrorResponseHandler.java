package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.http.HttpResponseHandler;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.model.AmazonS3Exception;
import com.amazonaws.util.IOUtils;
import com.amazonaws.util.XpathUtils;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.Document;

/* renamed from: com.amazonaws.services.s3.internal.S3ErrorResponseHandler */
/* loaded from: classes2.dex */
public class S3ErrorResponseHandler implements HttpResponseHandler<AmazonServiceException> {

    /* renamed from: a */
    private static final Log f8421a = LogFactory.m65837a(S3ErrorResponseHandler.class);

    /* renamed from: b */
    private static final int f8422b = 500;

    @Override // com.amazonaws.http.HttpResponseHandler
    /* renamed from: a */
    public boolean mo63266a() {
        return false;
    }

    /* renamed from: a */
    public AmazonServiceException mo62299b(HttpResponse httpResponse) throws IOException {
        InputStream b = httpResponse.m65962b();
        if (b == null) {
            return m63272a(httpResponse.m65960d(), httpResponse);
        }
        try {
            String iOUtils = IOUtils.toString(b);
            try {
                Document a = XpathUtils.m61828a(iOUtils);
                String b2 = XpathUtils.m61822b("Error/Message", a);
                String b3 = XpathUtils.m61822b("Error/Code", a);
                String b4 = XpathUtils.m61822b("Error/RequestId", a);
                String b5 = XpathUtils.m61822b("Error/HostId", a);
                AmazonS3Exception amazonS3Exception = new AmazonS3Exception(b2);
                int e = httpResponse.m65959e();
                amazonS3Exception.setStatusCode(e);
                amazonS3Exception.setErrorType(m63274a(e));
                amazonS3Exception.setErrorCode(b3);
                amazonS3Exception.setRequestId(b4);
                amazonS3Exception.setExtendedRequestId(b5);
                amazonS3Exception.setCloudFrontId(httpResponse.m65963a().get(Headers.f8298v));
                return amazonS3Exception;
            } catch (Exception e2) {
                if (f8421a.mo65855a()) {
                    Log log = f8421a;
                    log.mo65849b("Failed in parsing the response as XML: " + iOUtils, e2);
                }
                return m63272a(iOUtils, httpResponse);
            }
        } catch (IOException e3) {
            if (f8421a.mo65855a()) {
                f8421a.mo65849b("Failed in reading the error response", e3);
            }
            return m63272a(httpResponse.m65960d(), httpResponse);
        }
    }

    /* renamed from: a */
    private AmazonS3Exception m63272a(String str, HttpResponse httpResponse) {
        AmazonS3Exception amazonS3Exception = new AmazonS3Exception(str);
        int e = httpResponse.m65959e();
        amazonS3Exception.setErrorCode(e + ConstantUtils.PLACEHOLDER_STR_ONE + httpResponse.m65960d());
        amazonS3Exception.setStatusCode(e);
        amazonS3Exception.setErrorType(m63274a(e));
        Map<String, String> a = httpResponse.m65963a();
        amazonS3Exception.setRequestId(a.get(Headers.f8296t));
        amazonS3Exception.setExtendedRequestId(a.get(Headers.f8297u));
        amazonS3Exception.setCloudFrontId(a.get(Headers.f8298v));
        HashMap hashMap = new HashMap();
        hashMap.put(Headers.f8271aj, a.get(Headers.f8271aj));
        amazonS3Exception.setAdditionalDetails(hashMap);
        return amazonS3Exception;
    }

    /* renamed from: a */
    private AmazonServiceException.ErrorType m63274a(int i) {
        return i >= 500 ? AmazonServiceException.ErrorType.Service : AmazonServiceException.ErrorType.Client;
    }
}
