package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DescribeIdentityProviderResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class DescribeIdentityProviderResultJsonUnmarshaller implements Unmarshaller<DescribeIdentityProviderResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static DescribeIdentityProviderResultJsonUnmarshaller f7983a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DescribeIdentityProviderResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        DescribeIdentityProviderResult describeIdentityProviderResult = new DescribeIdentityProviderResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("IdentityProvider")) {
                describeIdentityProviderResult.setIdentityProvider(IdentityProviderTypeJsonUnmarshaller.m64047a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return describeIdentityProviderResult;
    }

    /* renamed from: a */
    public static DescribeIdentityProviderResultJsonUnmarshaller m64143a() {
        if (f7983a == null) {
            f7983a = new DescribeIdentityProviderResultJsonUnmarshaller();
        }
        return f7983a;
    }
}
