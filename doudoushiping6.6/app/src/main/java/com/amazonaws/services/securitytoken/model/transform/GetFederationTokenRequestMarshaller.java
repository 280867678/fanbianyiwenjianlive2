package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.services.securitytoken.model.GetFederationTokenRequest;
import com.amazonaws.services.securitytoken.model.PolicyDescriptorType;
import com.amazonaws.services.securitytoken.model.Tag;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* loaded from: classes2.dex */
public class GetFederationTokenRequestMarshaller implements Marshaller<Request<GetFederationTokenRequest>, GetFederationTokenRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<GetFederationTokenRequest> mo62079a(GetFederationTokenRequest getFederationTokenRequest) {
        if (getFederationTokenRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(getFederationTokenRequest, "AWSSecurityTokenService");
            defaultRequest.mo66324b(JsonDocumentFields.f6148h, "GetFederationToken");
            defaultRequest.mo66324b("Version", "2011-06-15");
            if (getFederationTokenRequest.getName() != null) {
                defaultRequest.mo66324b("Name", StringUtils.m61900a(getFederationTokenRequest.getName()));
            }
            if (getFederationTokenRequest.getPolicy() != null) {
                defaultRequest.mo66324b("Policy", StringUtils.m61900a(getFederationTokenRequest.getPolicy()));
            }
            int i = 1;
            if (getFederationTokenRequest.getPolicyArns() != null) {
                int i2 = 1;
                for (PolicyDescriptorType policyDescriptorType : getFederationTokenRequest.getPolicyArns()) {
                    String str = "PolicyArns.member." + i2;
                    if (policyDescriptorType != null) {
                        PolicyDescriptorTypeStaxMarshaller.m62099a().m62098a(policyDescriptorType, defaultRequest, str + ".");
                    }
                    i2++;
                }
            }
            if (getFederationTokenRequest.getDurationSeconds() != null) {
                defaultRequest.mo66324b("DurationSeconds", StringUtils.m61902a(getFederationTokenRequest.getDurationSeconds()));
            }
            if (getFederationTokenRequest.getTags() != null) {
                for (Tag tag : getFederationTokenRequest.getTags()) {
                    String str2 = "Tags.member." + i;
                    if (tag != null) {
                        TagStaxMarshaller.m62095a().m62094a(tag, defaultRequest, str2 + ".");
                    }
                    i++;
                }
            }
            return defaultRequest;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(GetFederationTokenRequest)");
    }
}
