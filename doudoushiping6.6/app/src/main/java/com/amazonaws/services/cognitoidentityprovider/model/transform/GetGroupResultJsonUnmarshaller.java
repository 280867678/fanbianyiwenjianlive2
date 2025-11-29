package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.GetGroupResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class GetGroupResultJsonUnmarshaller implements Unmarshaller<GetGroupResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static GetGroupResultJsonUnmarshaller f8009a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GetGroupResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        GetGroupResult getGroupResult = new GetGroupResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("Group")) {
                getGroupResult.setGroup(GroupTypeJsonUnmarshaller.m64055a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return getGroupResult;
    }

    /* renamed from: a */
    public static GetGroupResultJsonUnmarshaller m64080a() {
        if (f8009a == null) {
            f8009a = new GetGroupResultJsonUnmarshaller();
        }
        return f8009a;
    }
}
