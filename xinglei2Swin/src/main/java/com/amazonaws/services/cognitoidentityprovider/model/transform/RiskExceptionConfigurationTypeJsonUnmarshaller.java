package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.RiskExceptionConfigurationType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class RiskExceptionConfigurationTypeJsonUnmarshaller implements Unmarshaller<RiskExceptionConfigurationType, JsonUnmarshallerContext> {
    private static RiskExceptionConfigurationTypeJsonUnmarshaller instance;

    RiskExceptionConfigurationTypeJsonUnmarshaller() {
    }

    public RiskExceptionConfigurationType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            RiskExceptionConfigurationType riskExceptionConfigurationType = new RiskExceptionConfigurationType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("BlockedIPRangeList")) {
                    riskExceptionConfigurationType.setBlockedIPRangeList(new ListUnmarshaller(StringJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("SkippedIPRangeList")) {
                    riskExceptionConfigurationType.setSkippedIPRangeList(new ListUnmarshaller(StringJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return riskExceptionConfigurationType;
        }
        reader.skipValue();
        return null;
    }

    public static RiskExceptionConfigurationTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new RiskExceptionConfigurationTypeJsonUnmarshaller();
        }
        return instance;
    }
}
