package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminListGroupsForUserResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class AdminListGroupsForUserResultJsonUnmarshaller implements Unmarshaller<AdminListGroupsForUserResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminListGroupsForUserResultJsonUnmarshaller f7936a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminListGroupsForUserResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AdminListGroupsForUserResult adminListGroupsForUserResult = new AdminListGroupsForUserResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("Groups")) {
                adminListGroupsForUserResult.setGroups(new ListUnmarshaller(GroupTypeJsonUnmarshaller.m64055a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("NextToken")) {
                adminListGroupsForUserResult.setNextToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return adminListGroupsForUserResult;
    }

    /* renamed from: a */
    public static AdminListGroupsForUserResultJsonUnmarshaller m64269a() {
        if (f7936a == null) {
            f7936a = new AdminListGroupsForUserResultJsonUnmarshaller();
        }
        return f7936a;
    }
}
