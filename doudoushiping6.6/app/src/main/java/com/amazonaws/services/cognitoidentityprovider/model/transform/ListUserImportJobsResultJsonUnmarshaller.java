package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ListUserImportJobsResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class ListUserImportJobsResultJsonUnmarshaller implements Unmarshaller<ListUserImportJobsResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ListUserImportJobsResultJsonUnmarshaller f8031a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ListUserImportJobsResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ListUserImportJobsResult listUserImportJobsResult = new ListUserImportJobsResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("UserImportJobs")) {
                listUserImportJobsResult.setUserImportJobs(new ListUnmarshaller(UserImportJobTypeJsonUnmarshaller.m63851a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("PaginationToken")) {
                listUserImportJobsResult.setPaginationToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return listUserImportJobsResult;
    }

    /* renamed from: a */
    public static ListUserImportJobsResultJsonUnmarshaller m64022a() {
        if (f8031a == null) {
            f8031a = new ListUserImportJobsResultJsonUnmarshaller();
        }
        return f8031a;
    }
}
