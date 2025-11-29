package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ListGroupsResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class ListGroupsResultJsonUnmarshaller implements Unmarshaller<ListGroupsResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ListGroupsResultJsonUnmarshaller f8027a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ListGroupsResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ListGroupsResult listGroupsResult = new ListGroupsResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("Groups")) {
                listGroupsResult.setGroups(new ListUnmarshaller(GroupTypeJsonUnmarshaller.m64055a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("NextToken")) {
                listGroupsResult.setNextToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return listGroupsResult;
    }

    /* renamed from: a */
    public static ListGroupsResultJsonUnmarshaller m64034a() {
        if (f8027a == null) {
            f8027a = new ListGroupsResultJsonUnmarshaller();
        }
        return f8027a;
    }
}
