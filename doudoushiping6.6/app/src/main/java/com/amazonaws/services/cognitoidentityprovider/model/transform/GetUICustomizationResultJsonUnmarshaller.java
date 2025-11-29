package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.GetUICustomizationResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class GetUICustomizationResultJsonUnmarshaller implements Unmarshaller<GetUICustomizationResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static GetUICustomizationResultJsonUnmarshaller f8012a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GetUICustomizationResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        GetUICustomizationResult getUICustomizationResult = new GetUICustomizationResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("UICustomization")) {
                getUICustomizationResult.setUICustomization(UICustomizationTypeJsonUnmarshaller.m63889a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return getUICustomizationResult;
    }

    /* renamed from: a */
    public static GetUICustomizationResultJsonUnmarshaller m64071a() {
        if (f8012a == null) {
            f8012a = new GetUICustomizationResultJsonUnmarshaller();
        }
        return f8012a;
    }
}
