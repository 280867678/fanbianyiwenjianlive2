package com.amazonaws.http;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.IOUtils;
import com.amazonaws.util.XpathUtils;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

/* loaded from: classes2.dex */
public class DefaultErrorResponseHandler implements HttpResponseHandler<AmazonServiceException> {

    /* renamed from: a */
    private static final Log f6257a = LogFactory.m65837a(DefaultErrorResponseHandler.class);

    /* renamed from: b */
    private List<Unmarshaller<AmazonServiceException, Node>> f6258b;

    @Override // com.amazonaws.http.HttpResponseHandler
    /* renamed from: a */
    public boolean mo63266a() {
        return false;
    }

    public DefaultErrorResponseHandler(List<Unmarshaller<AmazonServiceException, Node>> list) {
        this.f6258b = list;
    }

    /* renamed from: a */
    public AmazonServiceException mo62299b(HttpResponse httpResponse) throws Exception {
        Object obj;
        try {
            try {
                Document a = XpathUtils.m61828a(IOUtils.toString(httpResponse.m65962b()));
                for (Unmarshaller<AmazonServiceException, Node> unmarshaller : this.f6258b) {
                    AmazonServiceException a2 = unmarshaller.mo62018a(a);
                    if (a2 != null) {
                        a2.setStatusCode(httpResponse.m65959e());
                        return a2;
                    }
                }
                throw new AmazonClientException("Unable to unmarshall error response from service");
            } catch (Exception e) {
                return m65984a(String.format("Unable to unmarshall error response (%s)", obj), httpResponse, e);
            }
        } catch (IOException e2) {
            if (f6257a.mo65855a()) {
                f6257a.mo65849b("Failed in reading the error response", e2);
            }
            return m65984a("Unable to unmarshall error response", httpResponse, e2);
        }
    }

    /* renamed from: a */
    private AmazonServiceException m65984a(String str, HttpResponse httpResponse, Exception exc) {
        AmazonServiceException amazonServiceException = new AmazonServiceException(str, exc);
        int e = httpResponse.m65959e();
        amazonServiceException.setErrorCode(e + ConstantUtils.PLACEHOLDER_STR_ONE + httpResponse.m65960d());
        amazonServiceException.setErrorType(AmazonServiceException.ErrorType.Unknown);
        amazonServiceException.setStatusCode(e);
        return amazonServiceException;
    }
}
