package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.securitytoken.model.InvalidIdentityTokenException;
import com.amazonaws.transform.StandardErrorUnmarshaller;
import org.w3c.dom.Node;

/* loaded from: classes2.dex */
public class InvalidIdentityTokenExceptionUnmarshaller extends StandardErrorUnmarshaller {
    public InvalidIdentityTokenExceptionUnmarshaller() {
        super(InvalidIdentityTokenException.class);
    }

    @Override // com.amazonaws.transform.StandardErrorUnmarshaller
    /* renamed from: a */
    public AmazonServiceException mo62018a(Node node) throws Exception {
        String b = m62031b(node);
        if (b == null || !b.equals("InvalidIdentityToken")) {
            return null;
        }
        return (InvalidIdentityTokenException) super.mo62018a(node);
    }
}
