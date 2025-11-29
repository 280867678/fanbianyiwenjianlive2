package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.PolicyDescriptorType;
import com.amazonaws.util.StringUtils;

/* loaded from: classes2.dex */
class PolicyDescriptorTypeStaxMarshaller {

    /* renamed from: a */
    private static PolicyDescriptorTypeStaxMarshaller f9056a;

    PolicyDescriptorTypeStaxMarshaller() {
    }

    /* renamed from: a */
    public void m62098a(PolicyDescriptorType policyDescriptorType, Request<?> request, String str) {
        if (policyDescriptorType.getArn() != null) {
            request.mo66324b(str + "arn", StringUtils.m61900a(policyDescriptorType.getArn()));
        }
    }

    /* renamed from: a */
    public static PolicyDescriptorTypeStaxMarshaller m62099a() {
        if (f9056a == null) {
            f9056a = new PolicyDescriptorTypeStaxMarshaller();
        }
        return f9056a;
    }
}
