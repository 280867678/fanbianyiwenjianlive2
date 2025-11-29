package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ListUsersInGroupResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class ListUsersInGroupResultJsonUnmarshaller implements Unmarshaller<ListUsersInGroupResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ListUsersInGroupResultJsonUnmarshaller f8034a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ListUsersInGroupResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ListUsersInGroupResult listUsersInGroupResult = new ListUsersInGroupResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("Users")) {
                listUsersInGroupResult.setUsers(new ListUnmarshaller(UserTypeJsonUnmarshaller.m63823a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("NextToken")) {
                listUsersInGroupResult.setNextToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return listUsersInGroupResult;
    }

    /* renamed from: a */
    public static ListUsersInGroupResultJsonUnmarshaller m64013a() {
        if (f8034a == null) {
            f8034a = new ListUsersInGroupResultJsonUnmarshaller();
        }
        return f8034a;
    }
}
