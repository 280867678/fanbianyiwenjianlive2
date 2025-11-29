package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.StringAttributeConstraintsType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class StringAttributeConstraintsTypeJsonUnmarshaller implements Unmarshaller<StringAttributeConstraintsType, JsonUnmarshallerContext> {
    private static StringAttributeConstraintsTypeJsonUnmarshaller instance;

    StringAttributeConstraintsTypeJsonUnmarshaller() {
    }

    public StringAttributeConstraintsType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            StringAttributeConstraintsType stringAttributeConstraintsType = new StringAttributeConstraintsType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("MinLength")) {
                    stringAttributeConstraintsType.setMinLength(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("MaxLength")) {
                    stringAttributeConstraintsType.setMaxLength(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return stringAttributeConstraintsType;
        }
        reader.skipValue();
        return null;
    }

    public static StringAttributeConstraintsTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new StringAttributeConstraintsTypeJsonUnmarshaller();
        }
        return instance;
    }
}
