package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ResendConfirmationCodeResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class ResendConfirmationCodeResultJsonUnmarshaller implements Unmarshaller<ResendConfirmationCodeResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ResendConfirmationCodeResultJsonUnmarshaller f8056a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ResendConfirmationCodeResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ResendConfirmationCodeResult resendConfirmationCodeResult = new ResendConfirmationCodeResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("CodeDeliveryDetails")) {
                resendConfirmationCodeResult.setCodeDeliveryDetails(CodeDeliveryDetailsTypeJsonUnmarshaller.m64204a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return resendConfirmationCodeResult;
    }

    /* renamed from: a */
    public static ResendConfirmationCodeResultJsonUnmarshaller m63967a() {
        if (f8056a == null) {
            f8056a = new ResendConfirmationCodeResultJsonUnmarshaller();
        }
        return f8056a;
    }
}
