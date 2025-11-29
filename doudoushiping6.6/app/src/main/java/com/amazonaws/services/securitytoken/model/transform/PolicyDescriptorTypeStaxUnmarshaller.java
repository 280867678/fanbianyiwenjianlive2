package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.PolicyDescriptorType;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
class PolicyDescriptorTypeStaxUnmarshaller implements Unmarshaller<PolicyDescriptorType, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static PolicyDescriptorTypeStaxUnmarshaller f9057a;

    PolicyDescriptorTypeStaxUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public PolicyDescriptorType mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        PolicyDescriptorType policyDescriptorType = new PolicyDescriptorType();
        int b = staxUnmarshallerContext.m62026b();
        int i = b + 1;
        if (staxUnmarshallerContext.m62024c()) {
            i += 2;
        }
        while (true) {
            int d = staxUnmarshallerContext.m62023d();
            if (d != 1) {
                if (d != 2) {
                    if (d == 3 && staxUnmarshallerContext.m62026b() < b) {
                        break;
                    }
                } else if (staxUnmarshallerContext.m62028a("arn", i)) {
                    policyDescriptorType.setArn(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                }
            } else {
                break;
            }
        }
        return policyDescriptorType;
    }

    /* renamed from: a */
    public static PolicyDescriptorTypeStaxUnmarshaller m62097a() {
        if (f9057a == null) {
            f9057a = new PolicyDescriptorTypeStaxUnmarshaller();
        }
        return f9057a;
    }
}
