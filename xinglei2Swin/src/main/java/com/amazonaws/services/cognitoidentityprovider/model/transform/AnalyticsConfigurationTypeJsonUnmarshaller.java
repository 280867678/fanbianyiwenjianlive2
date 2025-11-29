package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsConfigurationType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.BooleanJsonUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class AnalyticsConfigurationTypeJsonUnmarshaller implements Unmarshaller<AnalyticsConfigurationType, JsonUnmarshallerContext> {
    private static AnalyticsConfigurationTypeJsonUnmarshaller instance;

    AnalyticsConfigurationTypeJsonUnmarshaller() {
    }

    public AnalyticsConfigurationType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            AnalyticsConfigurationType analyticsConfigurationType = new AnalyticsConfigurationType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("ApplicationId")) {
                    analyticsConfigurationType.setApplicationId(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("RoleArn")) {
                    analyticsConfigurationType.setRoleArn(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("ExternalId")) {
                    analyticsConfigurationType.setExternalId(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("UserDataShared")) {
                    analyticsConfigurationType.setUserDataShared(BooleanJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return analyticsConfigurationType;
        }
        reader.skipValue();
        return null;
    }

    public static AnalyticsConfigurationTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new AnalyticsConfigurationTypeJsonUnmarshaller();
        }
        return instance;
    }
}
