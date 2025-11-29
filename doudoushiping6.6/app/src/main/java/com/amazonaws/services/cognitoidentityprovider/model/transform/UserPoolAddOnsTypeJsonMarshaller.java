package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UserPoolAddOnsType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class UserPoolAddOnsTypeJsonMarshaller {

    /* renamed from: a */
    private static UserPoolAddOnsTypeJsonMarshaller f8105a;

    UserPoolAddOnsTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63848a(UserPoolAddOnsType userPoolAddOnsType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (userPoolAddOnsType.getAdvancedSecurityMode() != null) {
            String advancedSecurityMode = userPoolAddOnsType.getAdvancedSecurityMode();
            awsJsonWriter.mo61786a("AdvancedSecurityMode");
            awsJsonWriter.mo61781b(advancedSecurityMode);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UserPoolAddOnsTypeJsonMarshaller m63849a() {
        if (f8105a == null) {
            f8105a = new UserPoolAddOnsTypeJsonMarshaller();
        }
        return f8105a;
    }
}
