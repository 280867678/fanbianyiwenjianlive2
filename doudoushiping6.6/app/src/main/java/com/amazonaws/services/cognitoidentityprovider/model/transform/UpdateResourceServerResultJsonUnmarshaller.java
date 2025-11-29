package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UpdateResourceServerResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class UpdateResourceServerResultJsonUnmarshaller implements Unmarshaller<UpdateResourceServerResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UpdateResourceServerResultJsonUnmarshaller f8096a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UpdateResourceServerResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        UpdateResourceServerResult updateResourceServerResult = new UpdateResourceServerResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("ResourceServer")) {
                updateResourceServerResult.setResourceServer(ResourceServerTypeJsonUnmarshaller.m63959a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return updateResourceServerResult;
    }

    /* renamed from: a */
    public static UpdateResourceServerResultJsonUnmarshaller m63871a() {
        if (f8096a == null) {
            f8096a = new UpdateResourceServerResultJsonUnmarshaller();
        }
        return f8096a;
    }
}
