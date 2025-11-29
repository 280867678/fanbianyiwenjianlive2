package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UpdateGroupResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class UpdateGroupResultJsonUnmarshaller implements Unmarshaller<UpdateGroupResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UpdateGroupResultJsonUnmarshaller f8094a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UpdateGroupResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        UpdateGroupResult updateGroupResult = new UpdateGroupResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("Group")) {
                updateGroupResult.setGroup(GroupTypeJsonUnmarshaller.m64055a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return updateGroupResult;
    }

    /* renamed from: a */
    public static UpdateGroupResultJsonUnmarshaller m63877a() {
        if (f8094a == null) {
            f8094a = new UpdateGroupResultJsonUnmarshaller();
        }
        return f8094a;
    }
}
