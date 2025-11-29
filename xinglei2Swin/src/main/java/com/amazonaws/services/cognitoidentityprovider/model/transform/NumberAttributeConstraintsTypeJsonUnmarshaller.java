package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.NumberAttributeConstraintsType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class NumberAttributeConstraintsTypeJsonUnmarshaller implements Unmarshaller<NumberAttributeConstraintsType, JsonUnmarshallerContext> {
    private static NumberAttributeConstraintsTypeJsonUnmarshaller instance;

    NumberAttributeConstraintsTypeJsonUnmarshaller() {
    }

    public NumberAttributeConstraintsType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            NumberAttributeConstraintsType numberAttributeConstraintsType = new NumberAttributeConstraintsType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("MinValue")) {
                    numberAttributeConstraintsType.setMinValue(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("MaxValue")) {
                    numberAttributeConstraintsType.setMaxValue(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return numberAttributeConstraintsType;
        }
        reader.skipValue();
        return null;
    }

    public static NumberAttributeConstraintsTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new NumberAttributeConstraintsTypeJsonUnmarshaller();
        }
        return instance;
    }
}
