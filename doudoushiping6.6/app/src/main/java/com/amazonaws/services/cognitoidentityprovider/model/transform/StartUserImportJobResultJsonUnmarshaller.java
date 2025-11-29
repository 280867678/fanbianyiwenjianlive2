package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.StartUserImportJobResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class StartUserImportJobResultJsonUnmarshaller implements Unmarshaller<StartUserImportJobResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static StartUserImportJobResultJsonUnmarshaller f8084a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public StartUserImportJobResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        StartUserImportJobResult startUserImportJobResult = new StartUserImportJobResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("UserImportJob")) {
                startUserImportJobResult.setUserImportJob(UserImportJobTypeJsonUnmarshaller.m63851a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return startUserImportJobResult;
    }

    /* renamed from: a */
    public static StartUserImportJobResultJsonUnmarshaller m63903a() {
        if (f8084a == null) {
            f8084a = new StartUserImportJobResultJsonUnmarshaller();
        }
        return f8084a;
    }
}
