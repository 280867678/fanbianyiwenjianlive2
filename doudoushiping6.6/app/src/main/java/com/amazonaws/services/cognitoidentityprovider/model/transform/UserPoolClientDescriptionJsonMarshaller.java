package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UserPoolClientDescription;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class UserPoolClientDescriptionJsonMarshaller {

    /* renamed from: a */
    private static UserPoolClientDescriptionJsonMarshaller f8107a;

    UserPoolClientDescriptionJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63844a(UserPoolClientDescription userPoolClientDescription, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (userPoolClientDescription.getClientId() != null) {
            String clientId = userPoolClientDescription.getClientId();
            awsJsonWriter.mo61786a("ClientId");
            awsJsonWriter.mo61781b(clientId);
        }
        if (userPoolClientDescription.getUserPoolId() != null) {
            String userPoolId = userPoolClientDescription.getUserPoolId();
            awsJsonWriter.mo61786a("UserPoolId");
            awsJsonWriter.mo61781b(userPoolId);
        }
        if (userPoolClientDescription.getClientName() != null) {
            String clientName = userPoolClientDescription.getClientName();
            awsJsonWriter.mo61786a("ClientName");
            awsJsonWriter.mo61781b(clientName);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UserPoolClientDescriptionJsonMarshaller m63845a() {
        if (f8107a == null) {
            f8107a = new UserPoolClientDescriptionJsonMarshaller();
        }
        return f8107a;
    }
}
