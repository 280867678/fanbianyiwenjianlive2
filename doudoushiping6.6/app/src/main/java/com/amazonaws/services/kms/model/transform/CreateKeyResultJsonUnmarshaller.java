package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.CreateKeyResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class CreateKeyResultJsonUnmarshaller implements Unmarshaller<CreateKeyResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static CreateKeyResultJsonUnmarshaller f8165a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CreateKeyResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        CreateKeyResult createKeyResult = new CreateKeyResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("KeyMetadata")) {
                createKeyResult.setKeyMetadata(KeyMetadataJsonUnmarshaller.m63657a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return createKeyResult;
    }

    /* renamed from: a */
    public static CreateKeyResultJsonUnmarshaller m63731a() {
        if (f8165a == null) {
            f8165a = new CreateKeyResultJsonUnmarshaller();
        }
        return f8165a;
    }
}
