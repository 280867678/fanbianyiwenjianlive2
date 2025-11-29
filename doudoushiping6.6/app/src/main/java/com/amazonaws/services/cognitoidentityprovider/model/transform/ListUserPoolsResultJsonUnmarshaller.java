package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ListUserPoolsResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class ListUserPoolsResultJsonUnmarshaller implements Unmarshaller<ListUserPoolsResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ListUserPoolsResultJsonUnmarshaller f8033a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ListUserPoolsResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ListUserPoolsResult listUserPoolsResult = new ListUserPoolsResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("UserPools")) {
                listUserPoolsResult.setUserPools(new ListUnmarshaller(UserPoolDescriptionTypeJsonUnmarshaller.m63835a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("NextToken")) {
                listUserPoolsResult.setNextToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return listUserPoolsResult;
    }

    /* renamed from: a */
    public static ListUserPoolsResultJsonUnmarshaller m64016a() {
        if (f8033a == null) {
            f8033a = new ListUserPoolsResultJsonUnmarshaller();
        }
        return f8033a;
    }
}
