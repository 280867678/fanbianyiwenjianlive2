package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class UserContextDataTypeJsonMarshaller {

    /* renamed from: a */
    private static UserContextDataTypeJsonMarshaller f8101a;

    UserContextDataTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63856a(UserContextDataType userContextDataType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (userContextDataType.getEncodedData() != null) {
            String encodedData = userContextDataType.getEncodedData();
            awsJsonWriter.mo61786a("EncodedData");
            awsJsonWriter.mo61781b(encodedData);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UserContextDataTypeJsonMarshaller m63857a() {
        if (f8101a == null) {
            f8101a = new UserContextDataTypeJsonMarshaller();
        }
        return f8101a;
    }
}
