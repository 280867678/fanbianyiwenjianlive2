package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DeviceSecretVerifierConfigType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class DeviceSecretVerifierConfigTypeJsonUnmarshaller implements Unmarshaller<DeviceSecretVerifierConfigType, JsonUnmarshallerContext> {
    private static DeviceSecretVerifierConfigTypeJsonUnmarshaller instance;

    DeviceSecretVerifierConfigTypeJsonUnmarshaller() {
    }

    public DeviceSecretVerifierConfigType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            DeviceSecretVerifierConfigType deviceSecretVerifierConfigType = new DeviceSecretVerifierConfigType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("PasswordVerifier")) {
                    deviceSecretVerifierConfigType.setPasswordVerifier(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("Salt")) {
                    deviceSecretVerifierConfigType.setSalt(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return deviceSecretVerifierConfigType;
        }
        reader.skipValue();
        return null;
    }

    public static DeviceSecretVerifierConfigTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new DeviceSecretVerifierConfigTypeJsonUnmarshaller();
        }
        return instance;
    }
}
