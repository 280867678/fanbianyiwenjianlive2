package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserAttributesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class UpdateUserAttributesResultJsonUnmarshaller implements Unmarshaller<UpdateUserAttributesResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UpdateUserAttributesResultJsonUnmarshaller f8097a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UpdateUserAttributesResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        UpdateUserAttributesResult updateUserAttributesResult = new UpdateUserAttributesResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("CodeDeliveryDetailsList")) {
                updateUserAttributesResult.setCodeDeliveryDetailsList(new ListUnmarshaller(CodeDeliveryDetailsTypeJsonUnmarshaller.m64204a()).mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return updateUserAttributesResult;
    }

    /* renamed from: a */
    public static UpdateUserAttributesResultJsonUnmarshaller m63868a() {
        if (f8097a == null) {
            f8097a = new UpdateUserAttributesResultJsonUnmarshaller();
        }
        return f8097a;
    }
}
