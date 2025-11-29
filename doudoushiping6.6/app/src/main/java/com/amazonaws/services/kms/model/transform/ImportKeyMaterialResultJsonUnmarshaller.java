package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.ImportKeyMaterialResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class ImportKeyMaterialResultJsonUnmarshaller implements Unmarshaller<ImportKeyMaterialResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ImportKeyMaterialResultJsonUnmarshaller f8187a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ImportKeyMaterialResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new ImportKeyMaterialResult();
    }

    /* renamed from: a */
    public static ImportKeyMaterialResultJsonUnmarshaller m63665a() {
        if (f8187a == null) {
            f8187a = new ImportKeyMaterialResultJsonUnmarshaller();
        }
        return f8187a;
    }
}
