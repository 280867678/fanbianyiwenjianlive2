package com.amazonaws.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.util.XpathUtils;
import org.w3c.dom.Node;

/* loaded from: classes2.dex */
public class StandardErrorUnmarshaller extends AbstractErrorUnmarshaller<Node> {
    public StandardErrorUnmarshaller() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public StandardErrorUnmarshaller(Class<? extends AmazonServiceException> cls) {
        super(cls);
    }

    /* renamed from: a */
    public AmazonServiceException mo62018a(Node node) throws Exception {
        String b = m62031b(node);
        String b2 = XpathUtils.m61822b("ErrorResponse/Error/Type", node);
        String b3 = XpathUtils.m61822b("ErrorResponse/RequestId", node);
        AmazonServiceException a = m62091a(XpathUtils.m61822b("ErrorResponse/Error/Message", node));
        a.setErrorCode(b);
        a.setRequestId(b3);
        if (b2 == null) {
            a.setErrorType(AmazonServiceException.ErrorType.Unknown);
        } else if ("Receiver".equalsIgnoreCase(b2)) {
            a.setErrorType(AmazonServiceException.ErrorType.Service);
        } else if ("Sender".equalsIgnoreCase(b2)) {
            a.setErrorType(AmazonServiceException.ErrorType.Client);
        }
        return a;
    }

    /* renamed from: b */
    public String m62031b(Node node) throws Exception {
        return XpathUtils.m61822b("ErrorResponse/Error/Code", node);
    }

    /* renamed from: b */
    public String m62032b(String str) {
        return "ErrorResponse/Error/" + str;
    }
}
