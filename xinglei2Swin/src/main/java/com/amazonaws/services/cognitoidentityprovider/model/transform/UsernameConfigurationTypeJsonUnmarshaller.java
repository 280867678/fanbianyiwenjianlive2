package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UsernameConfigurationType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.BooleanJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class UsernameConfigurationTypeJsonUnmarshaller implements Unmarshaller<UsernameConfigurationType, JsonUnmarshallerContext> {
    private static UsernameConfigurationTypeJsonUnmarshaller instance;

    UsernameConfigurationTypeJsonUnmarshaller() {
    }

    public UsernameConfigurationType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            UsernameConfigurationType usernameConfigurationType = new UsernameConfigurationType();
            reader.beginObject();
            while (reader.hasNext()) {
                if (reader.nextName().equals("CaseSensitive")) {
                    usernameConfigurationType.setCaseSensitive(BooleanJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return usernameConfigurationType;
        }
        reader.skipValue();
        return null;
    }

    public static UsernameConfigurationTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new UsernameConfigurationTypeJsonUnmarshaller();
        }
        return instance;
    }
}
