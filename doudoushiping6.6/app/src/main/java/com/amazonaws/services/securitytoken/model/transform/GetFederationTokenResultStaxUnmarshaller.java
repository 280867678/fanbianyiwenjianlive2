package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.GetFederationTokenResult;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class GetFederationTokenResultStaxUnmarshaller implements Unmarshaller<GetFederationTokenResult, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static GetFederationTokenResultStaxUnmarshaller f9054a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GetFederationTokenResult mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        GetFederationTokenResult getFederationTokenResult = new GetFederationTokenResult();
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
                } else if (staxUnmarshallerContext.m62028a("Credentials", i)) {
                    getFederationTokenResult.setCredentials(CredentialsStaxUnmarshaller.m62120a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("FederatedUser", i)) {
                    getFederationTokenResult.setFederatedUser(FederatedUserStaxUnmarshaller.m62113a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("PackedPolicySize", i)) {
                    getFederationTokenResult.setPackedPolicySize(SimpleTypeStaxUnmarshallers.IntegerStaxUnmarshaller.m62039a().mo62018a(staxUnmarshallerContext));
                }
            } else {
                break;
            }
        }
        return getFederationTokenResult;
    }

    /* renamed from: a */
    public static GetFederationTokenResultStaxUnmarshaller m62104a() {
        if (f9054a == null) {
            f9054a = new GetFederationTokenResultStaxUnmarshaller();
        }
        return f9054a;
    }
}
