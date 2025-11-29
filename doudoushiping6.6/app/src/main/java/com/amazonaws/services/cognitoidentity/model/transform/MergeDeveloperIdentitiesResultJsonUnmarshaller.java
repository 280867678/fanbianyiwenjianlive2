package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.MergeDeveloperIdentitiesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class MergeDeveloperIdentitiesResultJsonUnmarshaller implements Unmarshaller<MergeDeveloperIdentitiesResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static MergeDeveloperIdentitiesResultJsonUnmarshaller f7833a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public MergeDeveloperIdentitiesResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        MergeDeveloperIdentitiesResult mergeDeveloperIdentitiesResult = new MergeDeveloperIdentitiesResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("IdentityId")) {
                mergeDeveloperIdentitiesResult.setIdentityId(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return mergeDeveloperIdentitiesResult;
    }

    /* renamed from: a */
    public static MergeDeveloperIdentitiesResultJsonUnmarshaller m64462a() {
        if (f7833a == null) {
            f7833a = new MergeDeveloperIdentitiesResultJsonUnmarshaller();
        }
        return f7833a;
    }
}
