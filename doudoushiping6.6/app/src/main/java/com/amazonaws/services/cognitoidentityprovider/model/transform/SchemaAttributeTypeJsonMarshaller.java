package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.NumberAttributeConstraintsType;
import com.amazonaws.services.cognitoidentityprovider.model.SchemaAttributeType;
import com.amazonaws.services.cognitoidentityprovider.model.StringAttributeConstraintsType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class SchemaAttributeTypeJsonMarshaller {

    /* renamed from: a */
    private static SchemaAttributeTypeJsonMarshaller f8068a;

    SchemaAttributeTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63941a(SchemaAttributeType schemaAttributeType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (schemaAttributeType.getName() != null) {
            String name = schemaAttributeType.getName();
            awsJsonWriter.mo61786a("Name");
            awsJsonWriter.mo61781b(name);
        }
        if (schemaAttributeType.getAttributeDataType() != null) {
            String attributeDataType = schemaAttributeType.getAttributeDataType();
            awsJsonWriter.mo61786a("AttributeDataType");
            awsJsonWriter.mo61781b(attributeDataType);
        }
        if (schemaAttributeType.getDeveloperOnlyAttribute() != null) {
            Boolean developerOnlyAttribute = schemaAttributeType.getDeveloperOnlyAttribute();
            awsJsonWriter.mo61786a("DeveloperOnlyAttribute");
            awsJsonWriter.mo61783a(developerOnlyAttribute.booleanValue());
        }
        if (schemaAttributeType.getMutable() != null) {
            Boolean mutable = schemaAttributeType.getMutable();
            awsJsonWriter.mo61786a("Mutable");
            awsJsonWriter.mo61783a(mutable.booleanValue());
        }
        if (schemaAttributeType.getRequired() != null) {
            Boolean required = schemaAttributeType.getRequired();
            awsJsonWriter.mo61786a("Required");
            awsJsonWriter.mo61783a(required.booleanValue());
        }
        if (schemaAttributeType.getNumberAttributeConstraints() != null) {
            NumberAttributeConstraintsType numberAttributeConstraints = schemaAttributeType.getNumberAttributeConstraints();
            awsJsonWriter.mo61786a("NumberAttributeConstraints");
            NumberAttributeConstraintsTypeJsonMarshaller.m63988a().m63987a(numberAttributeConstraints, awsJsonWriter);
        }
        if (schemaAttributeType.getStringAttributeConstraints() != null) {
            StringAttributeConstraintsType stringAttributeConstraints = schemaAttributeType.getStringAttributeConstraints();
            awsJsonWriter.mo61786a("StringAttributeConstraints");
            StringAttributeConstraintsTypeJsonMarshaller.m63898a().m63897a(stringAttributeConstraints, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static SchemaAttributeTypeJsonMarshaller m63942a() {
        if (f8068a == null) {
            f8068a = new SchemaAttributeTypeJsonMarshaller();
        }
        return f8068a;
    }
}
