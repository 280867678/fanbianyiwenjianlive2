package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SetUICustomizationResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class SetUICustomizationResultJsonUnmarshaller implements Unmarshaller<SetUICustomizationResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static SetUICustomizationResultJsonUnmarshaller f8071a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public SetUICustomizationResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        SetUICustomizationResult setUICustomizationResult = new SetUICustomizationResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("UICustomization")) {
                setUICustomizationResult.setUICustomization(UICustomizationTypeJsonUnmarshaller.m63889a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return setUICustomizationResult;
    }

    /* renamed from: a */
    public static SetUICustomizationResultJsonUnmarshaller m63934a() {
        if (f8071a == null) {
            f8071a = new SetUICustomizationResultJsonUnmarshaller();
        }
        return f8071a;
    }
}
