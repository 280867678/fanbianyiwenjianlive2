package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.securitytoken.model.IDPCommunicationErrorException;
import com.amazonaws.transform.StandardErrorUnmarshaller;
import org.w3c.dom.Node;

/* loaded from: classes2.dex */
public class IDPCommunicationErrorExceptionUnmarshaller extends StandardErrorUnmarshaller {
    public IDPCommunicationErrorExceptionUnmarshaller() {
        super(IDPCommunicationErrorException.class);
    }

    @Override // com.amazonaws.transform.StandardErrorUnmarshaller
    /* renamed from: a */
    public AmazonServiceException mo62018a(Node node) throws Exception {
        String b = m62031b(node);
        if (b == null || !b.equals("IDPCommunicationError")) {
            return null;
        }
        return (IDPCommunicationErrorException) super.mo62018a(node);
    }
}
