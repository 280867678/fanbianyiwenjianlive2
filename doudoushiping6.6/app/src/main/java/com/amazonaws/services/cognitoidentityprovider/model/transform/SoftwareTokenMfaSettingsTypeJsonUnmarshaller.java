package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SoftwareTokenMfaSettingsType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class SoftwareTokenMfaSettingsTypeJsonUnmarshaller implements Unmarshaller<SoftwareTokenMfaSettingsType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static SoftwareTokenMfaSettingsTypeJsonUnmarshaller f8083a;

    SoftwareTokenMfaSettingsTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public SoftwareTokenMfaSettingsType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        SoftwareTokenMfaSettingsType softwareTokenMfaSettingsType = new SoftwareTokenMfaSettingsType();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("Enabled")) {
                softwareTokenMfaSettingsType.setEnabled(SimpleTypeJsonUnmarshallers.BooleanJsonUnmarshaller.m62074a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("PreferredMfa")) {
                softwareTokenMfaSettingsType.setPreferredMfa(SimpleTypeJsonUnmarshallers.BooleanJsonUnmarshaller.m62074a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return softwareTokenMfaSettingsType;
    }

    /* renamed from: a */
    public static SoftwareTokenMfaSettingsTypeJsonUnmarshaller m63906a() {
        if (f8083a == null) {
            f8083a = new SoftwareTokenMfaSettingsTypeJsonUnmarshaller();
        }
        return f8083a;
    }
}
