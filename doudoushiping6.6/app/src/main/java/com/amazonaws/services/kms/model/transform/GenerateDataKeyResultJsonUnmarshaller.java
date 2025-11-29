package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.GenerateDataKeyResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class GenerateDataKeyResultJsonUnmarshaller implements Unmarshaller<GenerateDataKeyResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static GenerateDataKeyResultJsonUnmarshaller f8176a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GenerateDataKeyResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        GenerateDataKeyResult generateDataKeyResult = new GenerateDataKeyResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("CiphertextBlob")) {
                generateDataKeyResult.setCiphertextBlob(SimpleTypeJsonUnmarshallers.ByteBufferJsonUnmarshaller.m62072a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("Plaintext")) {
                generateDataKeyResult.setPlaintext(SimpleTypeJsonUnmarshallers.ByteBufferJsonUnmarshaller.m62072a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("KeyId")) {
                generateDataKeyResult.setKeyId(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return generateDataKeyResult;
    }

    /* renamed from: a */
    public static GenerateDataKeyResultJsonUnmarshaller m63694a() {
        if (f8176a == null) {
            f8176a = new GenerateDataKeyResultJsonUnmarshaller();
        }
        return f8176a;
    }
}
