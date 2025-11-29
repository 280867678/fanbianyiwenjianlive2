package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.CreateCustomKeyStoreResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class CreateCustomKeyStoreResultJsonUnmarshaller implements Unmarshaller<CreateCustomKeyStoreResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static CreateCustomKeyStoreResultJsonUnmarshaller f8163a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CreateCustomKeyStoreResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        CreateCustomKeyStoreResult createCustomKeyStoreResult = new CreateCustomKeyStoreResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("CustomKeyStoreId")) {
                createCustomKeyStoreResult.setCustomKeyStoreId(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return createCustomKeyStoreResult;
    }

    /* renamed from: a */
    public static CreateCustomKeyStoreResultJsonUnmarshaller m63737a() {
        if (f8163a == null) {
            f8163a = new CreateCustomKeyStoreResultJsonUnmarshaller();
        }
        return f8163a;
    }
}
