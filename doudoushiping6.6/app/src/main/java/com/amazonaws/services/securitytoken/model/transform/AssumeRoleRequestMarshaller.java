package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.services.securitytoken.model.AssumeRoleRequest;
import com.amazonaws.services.securitytoken.model.PolicyDescriptorType;
import com.amazonaws.services.securitytoken.model.Tag;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* loaded from: classes2.dex */
public class AssumeRoleRequestMarshaller implements Marshaller<Request<AssumeRoleRequest>, AssumeRoleRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<AssumeRoleRequest> mo62079a(AssumeRoleRequest assumeRoleRequest) {
        if (assumeRoleRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(assumeRoleRequest, "AWSSecurityTokenService");
            defaultRequest.mo66324b(JsonDocumentFields.f6148h, "AssumeRole");
            defaultRequest.mo66324b("Version", "2011-06-15");
            if (assumeRoleRequest.getRoleArn() != null) {
                defaultRequest.mo66324b("RoleArn", StringUtils.m61900a(assumeRoleRequest.getRoleArn()));
            }
            if (assumeRoleRequest.getRoleSessionName() != null) {
                defaultRequest.mo66324b("RoleSessionName", StringUtils.m61900a(assumeRoleRequest.getRoleSessionName()));
            }
            int i = 1;
            if (assumeRoleRequest.getPolicyArns() != null) {
                int i2 = 1;
                for (PolicyDescriptorType policyDescriptorType : assumeRoleRequest.getPolicyArns()) {
                    String str = "PolicyArns.member." + i2;
                    if (policyDescriptorType != null) {
                        PolicyDescriptorTypeStaxMarshaller.m62099a().m62098a(policyDescriptorType, defaultRequest, str + ".");
                    }
                    i2++;
                }
            }
            if (assumeRoleRequest.getPolicy() != null) {
                defaultRequest.mo66324b("Policy", StringUtils.m61900a(assumeRoleRequest.getPolicy()));
            }
            if (assumeRoleRequest.getDurationSeconds() != null) {
                defaultRequest.mo66324b("DurationSeconds", StringUtils.m61902a(assumeRoleRequest.getDurationSeconds()));
            }
            if (assumeRoleRequest.getTags() != null) {
                int i3 = 1;
                for (Tag tag : assumeRoleRequest.getTags()) {
                    String str2 = "Tags.member." + i3;
                    if (tag != null) {
                        TagStaxMarshaller.m62095a().m62094a(tag, defaultRequest, str2 + ".");
                    }
                    i3++;
                }
            }
            if (assumeRoleRequest.getTransitiveTagKeys() != null) {
                for (String str3 : assumeRoleRequest.getTransitiveTagKeys()) {
                    String str4 = "TransitiveTagKeys.member." + i;
                    if (str3 != null) {
                        defaultRequest.mo66324b(str4, StringUtils.m61900a(str3));
                    }
                    i++;
                }
            }
            if (assumeRoleRequest.getExternalId() != null) {
                defaultRequest.mo66324b("ExternalId", StringUtils.m61900a(assumeRoleRequest.getExternalId()));
            }
            if (assumeRoleRequest.getSerialNumber() != null) {
                defaultRequest.mo66324b("SerialNumber", StringUtils.m61900a(assumeRoleRequest.getSerialNumber()));
            }
            if (assumeRoleRequest.getTokenCode() != null) {
                defaultRequest.mo66324b("TokenCode", StringUtils.m61900a(assumeRoleRequest.getTokenCode()));
            }
            return defaultRequest;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(AssumeRoleRequest)");
    }
}
