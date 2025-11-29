package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.NumberAttributeConstraintsType;
import com.amazonaws.services.cognitoidentityprovider.model.SchemaAttributeType;
import com.amazonaws.util.json.AwsJsonWriter;

class SchemaAttributeTypeJsonMarshaller {
    private static SchemaAttributeTypeJsonMarshaller instance;

    SchemaAttributeTypeJsonMarshaller() {
    }

    public void marshall(SchemaAttributeType schemaAttributeType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (schemaAttributeType.getName() != null) {
            String name = schemaAttributeType.getName();
            awsJsonWriter.name("Name");
            awsJsonWriter.value(name);
        }
        if (schemaAttributeType.getAttributeDataType() != null) {
            name = schemaAttributeType.getAttributeDataType();
            awsJsonWriter.name("AttributeDataType");
            awsJsonWriter.value(name);
        }
        if (schemaAttributeType.getDeveloperOnlyAttribute() != null) {
            Boolean developerOnlyAttribute = schemaAttributeType.getDeveloperOnlyAttribute();
            awsJsonWriter.name("DeveloperOnlyAttribute");
            awsJsonWriter.value(developerOnlyAttribute.booleanValue());
        }
        if (schemaAttributeType.getMutable() != null) {
            developerOnlyAttribute = schemaAttributeType.getMutable();
            awsJsonWriter.name("Mutable");
            awsJsonWriter.value(developerOnlyAttribute.booleanValue());
        }
        if (schemaAttributeType.getRequired() != null) {
            developerOnlyAttribute = schemaAttributeType.getRequired();
            awsJsonWriter.name("Required");
            awsJsonWriter.value(developerOnlyAttribute.booleanValue());
        }
        if (schemaAttributeType.getNumberAttributeConstraints() != null) {
            NumberAttributeConstraintsType numberAttributeConstraints = schemaAttributeType.getNumberAttributeConstraints();
            awsJsonWriter.name("NumberAttributeConstraints");
            NumberAttributeConstraintsTypeJsonMarshaller.getInstance().marshall(numberAttributeConstraints, awsJsonWriter);
        }
        if (schemaAttributeType.getStringAttributeConstraints() != null) {
            schemaAttributeType = schemaAttributeType.getStringAttributeConstraints();
            awsJsonWriter.name("StringAttributeConstraints");
            StringAttributeConstraintsTypeJsonMarshaller.getInstance().marshall(schemaAttributeType, awsJsonWriter);
        }
        awsJsonWriter.endObject();
    }

    public static SchemaAttributeTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new SchemaAttributeTypeJsonMarshaller();
        }
        return instance;
    }
}
