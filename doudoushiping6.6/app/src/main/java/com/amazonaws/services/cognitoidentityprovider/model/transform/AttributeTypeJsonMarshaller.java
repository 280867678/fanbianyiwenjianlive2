package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class AttributeTypeJsonMarshaller {

    /* renamed from: a */
    private static AttributeTypeJsonMarshaller f7952a;

    AttributeTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64224a(AttributeType attributeType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (attributeType.getName() != null) {
            String name = attributeType.getName();
            awsJsonWriter.mo61786a("Name");
            awsJsonWriter.mo61781b(name);
        }
        if (attributeType.getValue() != null) {
            String value = attributeType.getValue();
            awsJsonWriter.mo61786a("Value");
            awsJsonWriter.mo61781b(value);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static AttributeTypeJsonMarshaller m64225a() {
        if (f7952a == null) {
            f7952a = new AttributeTypeJsonMarshaller();
        }
        return f7952a;
    }
}
