package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;

class AnalyticsConfigurationTypeJsonMarshaller {
    private static AnalyticsConfigurationTypeJsonMarshaller instance;

    AnalyticsConfigurationTypeJsonMarshaller() {
    }

    public void marshall(AnalyticsConfigurationType analyticsConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (analyticsConfigurationType.getApplicationId() != null) {
            String applicationId = analyticsConfigurationType.getApplicationId();
            awsJsonWriter.name("ApplicationId");
            awsJsonWriter.value(applicationId);
        }
        if (analyticsConfigurationType.getRoleArn() != null) {
            applicationId = analyticsConfigurationType.getRoleArn();
            awsJsonWriter.name("RoleArn");
            awsJsonWriter.value(applicationId);
        }
        if (analyticsConfigurationType.getExternalId() != null) {
            applicationId = analyticsConfigurationType.getExternalId();
            awsJsonWriter.name("ExternalId");
            awsJsonWriter.value(applicationId);
        }
        if (analyticsConfigurationType.getUserDataShared() != null) {
            analyticsConfigurationType = analyticsConfigurationType.getUserDataShared();
            awsJsonWriter.name("UserDataShared");
            awsJsonWriter.value(analyticsConfigurationType.booleanValue());
        }
        awsJsonWriter.endObject();
    }

    public static AnalyticsConfigurationTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new AnalyticsConfigurationTypeJsonMarshaller();
        }
        return instance;
    }
}
