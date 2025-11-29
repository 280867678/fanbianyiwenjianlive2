package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CreateGroupResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class CreateGroupResultJsonUnmarshaller implements Unmarshaller<CreateGroupResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static CreateGroupResultJsonUnmarshaller f7972a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CreateGroupResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        CreateGroupResult createGroupResult = new CreateGroupResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("Group")) {
                createGroupResult.setGroup(GroupTypeJsonUnmarshaller.m64055a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return createGroupResult;
    }

    /* renamed from: a */
    public static CreateGroupResultJsonUnmarshaller m64180a() {
        if (f7972a == null) {
            f7972a = new CreateGroupResultJsonUnmarshaller();
        }
        return f7972a;
    }
}
