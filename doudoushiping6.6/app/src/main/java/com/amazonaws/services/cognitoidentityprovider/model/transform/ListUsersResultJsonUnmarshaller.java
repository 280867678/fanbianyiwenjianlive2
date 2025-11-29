package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ListUsersResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class ListUsersResultJsonUnmarshaller implements Unmarshaller<ListUsersResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ListUsersResultJsonUnmarshaller f8035a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ListUsersResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ListUsersResult listUsersResult = new ListUsersResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("Users")) {
                listUsersResult.setUsers(new ListUnmarshaller(UserTypeJsonUnmarshaller.m63823a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("PaginationToken")) {
                listUsersResult.setPaginationToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return listUsersResult;
    }

    /* renamed from: a */
    public static ListUsersResultJsonUnmarshaller m64010a() {
        if (f8035a == null) {
            f8035a = new ListUsersResultJsonUnmarshaller();
        }
        return f8035a;
    }
}
