package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.FederatedUser;
import com.amazonaws.util.StringUtils;

/* loaded from: classes2.dex */
class FederatedUserStaxMarshaller {

    /* renamed from: a */
    private static FederatedUserStaxMarshaller f9050a;

    FederatedUserStaxMarshaller() {
    }

    /* renamed from: a */
    public void m62114a(FederatedUser federatedUser, Request<?> request, String str) {
        if (federatedUser.getFederatedUserId() != null) {
            request.mo66324b(str + "FederatedUserId", StringUtils.m61900a(federatedUser.getFederatedUserId()));
        }
        if (federatedUser.getArn() != null) {
            request.mo66324b(str + "Arn", StringUtils.m61900a(federatedUser.getArn()));
        }
    }

    /* renamed from: a */
    public static FederatedUserStaxMarshaller m62115a() {
        if (f9050a == null) {
            f9050a = new FederatedUserStaxMarshaller();
        }
        return f9050a;
    }
}
