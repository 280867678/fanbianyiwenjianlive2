package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.services.securitytoken.model.DecodeAuthorizationMessageRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* loaded from: classes2.dex */
public class DecodeAuthorizationMessageRequestMarshaller implements Marshaller<Request<DecodeAuthorizationMessageRequest>, DecodeAuthorizationMessageRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<DecodeAuthorizationMessageRequest> mo62079a(DecodeAuthorizationMessageRequest decodeAuthorizationMessageRequest) {
        if (decodeAuthorizationMessageRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(decodeAuthorizationMessageRequest, "AWSSecurityTokenService");
            defaultRequest.mo66324b(JsonDocumentFields.f6148h, "DecodeAuthorizationMessage");
            defaultRequest.mo66324b("Version", "2011-06-15");
            if (decodeAuthorizationMessageRequest.getEncodedMessage() != null) {
                defaultRequest.mo66324b("EncodedMessage", StringUtils.m61900a(decodeAuthorizationMessageRequest.getEncodedMessage()));
            }
            return defaultRequest;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(DecodeAuthorizationMessageRequest)");
    }
}
