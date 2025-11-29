package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.StopUserImportJobResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class StopUserImportJobResultJsonUnmarshaller implements Unmarshaller<StopUserImportJobResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static StopUserImportJobResultJsonUnmarshaller f8085a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public StopUserImportJobResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        StopUserImportJobResult stopUserImportJobResult = new StopUserImportJobResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("UserImportJob")) {
                stopUserImportJobResult.setUserImportJob(UserImportJobTypeJsonUnmarshaller.m63851a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return stopUserImportJobResult;
    }

    /* renamed from: a */
    public static StopUserImportJobResultJsonUnmarshaller m63900a() {
        if (f8085a == null) {
            f8085a = new StopUserImportJobResultJsonUnmarshaller();
        }
        return f8085a;
    }
}
