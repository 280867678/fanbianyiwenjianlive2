package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ListUserPoolClientsResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class ListUserPoolClientsResultJsonUnmarshaller implements Unmarshaller<ListUserPoolClientsResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ListUserPoolClientsResultJsonUnmarshaller f8032a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ListUserPoolClientsResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ListUserPoolClientsResult listUserPoolClientsResult = new ListUserPoolClientsResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("UserPoolClients")) {
                listUserPoolClientsResult.setUserPoolClients(new ListUnmarshaller(UserPoolClientDescriptionJsonUnmarshaller.m63843a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("NextToken")) {
                listUserPoolClientsResult.setNextToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return listUserPoolClientsResult;
    }

    /* renamed from: a */
    public static ListUserPoolClientsResultJsonUnmarshaller m64019a() {
        if (f8032a == null) {
            f8032a = new ListUserPoolClientsResultJsonUnmarshaller();
        }
        return f8032a;
    }
}
