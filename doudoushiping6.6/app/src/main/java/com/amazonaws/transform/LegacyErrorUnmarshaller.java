package com.amazonaws.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.util.XpathUtils;
import org.w3c.dom.Node;

/* loaded from: classes2.dex */
public class LegacyErrorUnmarshaller implements Unmarshaller<AmazonServiceException, Node> {

    /* renamed from: a */
    private final Class<? extends AmazonServiceException> f9063a;

    public LegacyErrorUnmarshaller() {
        this(AmazonServiceException.class);
    }

    protected LegacyErrorUnmarshaller(Class<? extends AmazonServiceException> cls) {
        this.f9063a = cls;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AmazonServiceException mo62018a(Node node) throws Exception {
        String b = m62083b(node);
        String b2 = XpathUtils.m61822b("Response/Errors/Error/Message", node);
        String b3 = XpathUtils.m61822b("Response/RequestID", node);
        String b4 = XpathUtils.m61822b("Response/Errors/Error/Type", node);
        AmazonServiceException newInstance = this.f9063a.getConstructor(String.class).newInstance(b2);
        newInstance.setErrorCode(b);
        newInstance.setRequestId(b3);
        if (b4 == null) {
            newInstance.setErrorType(AmazonServiceException.ErrorType.Unknown);
        } else if ("server".equalsIgnoreCase(b4)) {
            newInstance.setErrorType(AmazonServiceException.ErrorType.Service);
        } else if ("client".equalsIgnoreCase(b4)) {
            newInstance.setErrorType(AmazonServiceException.ErrorType.Client);
        }
        return newInstance;
    }

    /* renamed from: b */
    public String m62083b(Node node) throws Exception {
        return XpathUtils.m61822b("Response/Errors/Error/Code", node);
    }

    /* renamed from: a */
    public String m62085a(String str) {
        return "Response/Errors/Error/" + str;
    }
}
