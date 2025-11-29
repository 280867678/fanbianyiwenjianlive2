package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.StringAttributeConstraintsType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class StringAttributeConstraintsTypeJsonMarshaller {

    /* renamed from: a */
    private static StringAttributeConstraintsTypeJsonMarshaller f8086a;

    StringAttributeConstraintsTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63897a(StringAttributeConstraintsType stringAttributeConstraintsType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (stringAttributeConstraintsType.getMinLength() != null) {
            String minLength = stringAttributeConstraintsType.getMinLength();
            awsJsonWriter.mo61786a("MinLength");
            awsJsonWriter.mo61781b(minLength);
        }
        if (stringAttributeConstraintsType.getMaxLength() != null) {
            String maxLength = stringAttributeConstraintsType.getMaxLength();
            awsJsonWriter.mo61786a("MaxLength");
            awsJsonWriter.mo61781b(maxLength);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static StringAttributeConstraintsTypeJsonMarshaller m63898a() {
        if (f8086a == null) {
            f8086a = new StringAttributeConstraintsTypeJsonMarshaller();
        }
        return f8086a;
    }
}
