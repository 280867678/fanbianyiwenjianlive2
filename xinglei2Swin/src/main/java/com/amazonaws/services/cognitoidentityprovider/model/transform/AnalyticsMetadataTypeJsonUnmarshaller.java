package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class AnalyticsMetadataTypeJsonUnmarshaller implements Unmarshaller<AnalyticsMetadataType, JsonUnmarshallerContext> {
    private static AnalyticsMetadataTypeJsonUnmarshaller instance;

    AnalyticsMetadataTypeJsonUnmarshaller() {
    }

    public AnalyticsMetadataType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            reader.beginObject();
            while (reader.hasNext()) {
                if (reader.nextName().equals("AnalyticsEndpointId")) {
                    analyticsMetadataType.setAnalyticsEndpointId(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return analyticsMetadataType;
        }
        reader.skipValue();
        return null;
    }

    public static AnalyticsMetadataTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new AnalyticsMetadataTypeJsonUnmarshaller();
        }
        return instance;
    }
}
