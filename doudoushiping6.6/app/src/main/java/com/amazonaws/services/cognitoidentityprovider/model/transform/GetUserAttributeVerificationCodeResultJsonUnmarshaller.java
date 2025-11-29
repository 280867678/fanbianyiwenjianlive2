package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.GetUserAttributeVerificationCodeResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class GetUserAttributeVerificationCodeResultJsonUnmarshaller implements Unmarshaller<GetUserAttributeVerificationCodeResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static GetUserAttributeVerificationCodeResultJsonUnmarshaller f8013a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GetUserAttributeVerificationCodeResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        GetUserAttributeVerificationCodeResult getUserAttributeVerificationCodeResult = new GetUserAttributeVerificationCodeResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("CodeDeliveryDetails")) {
                getUserAttributeVerificationCodeResult.setCodeDeliveryDetails(CodeDeliveryDetailsTypeJsonUnmarshaller.m64204a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return getUserAttributeVerificationCodeResult;
    }

    /* renamed from: a */
    public static GetUserAttributeVerificationCodeResultJsonUnmarshaller m64068a() {
        if (f8013a == null) {
            f8013a = new GetUserAttributeVerificationCodeResultJsonUnmarshaller();
        }
        return f8013a;
    }
}
