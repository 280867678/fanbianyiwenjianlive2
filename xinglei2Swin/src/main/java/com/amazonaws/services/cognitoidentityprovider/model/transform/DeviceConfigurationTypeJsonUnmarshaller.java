package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DeviceConfigurationType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.BooleanJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class DeviceConfigurationTypeJsonUnmarshaller implements Unmarshaller<DeviceConfigurationType, JsonUnmarshallerContext> {
    private static DeviceConfigurationTypeJsonUnmarshaller instance;

    DeviceConfigurationTypeJsonUnmarshaller() {
    }

    public DeviceConfigurationType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            DeviceConfigurationType deviceConfigurationType = new DeviceConfigurationType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("ChallengeRequiredOnNewDevice")) {
                    deviceConfigurationType.setChallengeRequiredOnNewDevice(BooleanJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("DeviceOnlyRememberedOnUserPrompt")) {
                    deviceConfigurationType.setDeviceOnlyRememberedOnUserPrompt(BooleanJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return deviceConfigurationType;
        }
        reader.skipValue();
        return null;
    }

    public static DeviceConfigurationTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new DeviceConfigurationTypeJsonUnmarshaller();
        }
        return instance;
    }
}
