package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.services.securitytoken.model.GetSessionTokenRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* loaded from: classes2.dex */
public class GetSessionTokenRequestMarshaller implements Marshaller<Request<GetSessionTokenRequest>, GetSessionTokenRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<GetSessionTokenRequest> mo62079a(GetSessionTokenRequest getSessionTokenRequest) {
        if (getSessionTokenRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(getSessionTokenRequest, "AWSSecurityTokenService");
            defaultRequest.mo66324b(JsonDocumentFields.f6148h, "GetSessionToken");
            defaultRequest.mo66324b("Version", "2011-06-15");
            if (getSessionTokenRequest.getDurationSeconds() != null) {
                defaultRequest.mo66324b("DurationSeconds", StringUtils.m61902a(getSessionTokenRequest.getDurationSeconds()));
            }
            if (getSessionTokenRequest.getSerialNumber() != null) {
                defaultRequest.mo66324b("SerialNumber", StringUtils.m61900a(getSessionTokenRequest.getSerialNumber()));
            }
            if (getSessionTokenRequest.getTokenCode() != null) {
                defaultRequest.mo66324b("TokenCode", StringUtils.m61900a(getSessionTokenRequest.getTokenCode()));
            }
            return defaultRequest;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(GetSessionTokenRequest)");
    }
}
