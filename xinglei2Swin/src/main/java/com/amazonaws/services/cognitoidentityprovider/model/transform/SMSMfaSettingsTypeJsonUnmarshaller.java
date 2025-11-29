package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SMSMfaSettingsType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.BooleanJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class SMSMfaSettingsTypeJsonUnmarshaller implements Unmarshaller<SMSMfaSettingsType, JsonUnmarshallerContext> {
    private static SMSMfaSettingsTypeJsonUnmarshaller instance;

    SMSMfaSettingsTypeJsonUnmarshaller() {
    }

    public SMSMfaSettingsType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            SMSMfaSettingsType sMSMfaSettingsType = new SMSMfaSettingsType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("Enabled")) {
                    sMSMfaSettingsType.setEnabled(BooleanJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("PreferredMfa")) {
                    sMSMfaSettingsType.setPreferredMfa(BooleanJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return sMSMfaSettingsType;
        }
        reader.skipValue();
        return null;
    }

    public static SMSMfaSettingsTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new SMSMfaSettingsTypeJsonUnmarshaller();
        }
        return instance;
    }
}
