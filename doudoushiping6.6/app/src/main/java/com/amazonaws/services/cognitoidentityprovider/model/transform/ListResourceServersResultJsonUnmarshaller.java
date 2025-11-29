package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ListResourceServersResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class ListResourceServersResultJsonUnmarshaller implements Unmarshaller<ListResourceServersResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ListResourceServersResultJsonUnmarshaller f8029a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ListResourceServersResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ListResourceServersResult listResourceServersResult = new ListResourceServersResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("ResourceServers")) {
                listResourceServersResult.setResourceServers(new ListUnmarshaller(ResourceServerTypeJsonUnmarshaller.m63959a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("NextToken")) {
                listResourceServersResult.setNextToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return listResourceServersResult;
    }

    /* renamed from: a */
    public static ListResourceServersResultJsonUnmarshaller m64028a() {
        if (f8029a == null) {
            f8029a = new ListResourceServersResultJsonUnmarshaller();
        }
        return f8029a;
    }
}
