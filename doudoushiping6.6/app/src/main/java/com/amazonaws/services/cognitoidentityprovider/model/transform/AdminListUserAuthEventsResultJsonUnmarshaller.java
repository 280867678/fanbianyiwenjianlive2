package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminListUserAuthEventsResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class AdminListUserAuthEventsResultJsonUnmarshaller implements Unmarshaller<AdminListUserAuthEventsResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminListUserAuthEventsResultJsonUnmarshaller f7937a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminListUserAuthEventsResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AdminListUserAuthEventsResult adminListUserAuthEventsResult = new AdminListUserAuthEventsResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("AuthEvents")) {
                adminListUserAuthEventsResult.setAuthEvents(new ListUnmarshaller(AuthEventTypeJsonUnmarshaller.m64219a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("NextToken")) {
                adminListUserAuthEventsResult.setNextToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return adminListUserAuthEventsResult;
    }

    /* renamed from: a */
    public static AdminListUserAuthEventsResultJsonUnmarshaller m64266a() {
        if (f7937a == null) {
            f7937a = new AdminListUserAuthEventsResultJsonUnmarshaller();
        }
        return f7937a;
    }
}
