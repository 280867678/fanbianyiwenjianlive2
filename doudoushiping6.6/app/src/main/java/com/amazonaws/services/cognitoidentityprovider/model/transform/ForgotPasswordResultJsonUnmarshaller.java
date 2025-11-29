package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ForgotPasswordResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class ForgotPasswordResultJsonUnmarshaller implements Unmarshaller<ForgotPasswordResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ForgotPasswordResultJsonUnmarshaller f8006a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ForgotPasswordResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ForgotPasswordResult forgotPasswordResult = new ForgotPasswordResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("CodeDeliveryDetails")) {
                forgotPasswordResult.setCodeDeliveryDetails(CodeDeliveryDetailsTypeJsonUnmarshaller.m64204a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return forgotPasswordResult;
    }

    /* renamed from: a */
    public static ForgotPasswordResultJsonUnmarshaller m64089a() {
        if (f8006a == null) {
            f8006a = new ForgotPasswordResultJsonUnmarshaller();
        }
        return f8006a;
    }
}
