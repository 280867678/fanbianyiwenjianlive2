package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.RecoveryOptionType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class RecoveryOptionTypeJsonUnmarshaller implements Unmarshaller<RecoveryOptionType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static RecoveryOptionTypeJsonUnmarshaller f8055a;

    RecoveryOptionTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RecoveryOptionType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        RecoveryOptionType recoveryOptionType = new RecoveryOptionType();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("Priority")) {
                recoveryOptionType.setPriority(SimpleTypeJsonUnmarshallers.IntegerJsonUnmarshaller.m62062a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("Name")) {
                recoveryOptionType.setName(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return recoveryOptionType;
    }

    /* renamed from: a */
    public static RecoveryOptionTypeJsonUnmarshaller m63970a() {
        if (f8055a == null) {
            f8055a = new RecoveryOptionTypeJsonUnmarshaller();
        }
        return f8055a;
    }
}
