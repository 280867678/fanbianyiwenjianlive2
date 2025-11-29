package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class AnalyticsConfigurationTypeJsonMarshaller {

    /* renamed from: a */
    private static AnalyticsConfigurationTypeJsonMarshaller f7947a;

    AnalyticsConfigurationTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64235a(AnalyticsConfigurationType analyticsConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (analyticsConfigurationType.getApplicationId() != null) {
            String applicationId = analyticsConfigurationType.getApplicationId();
            awsJsonWriter.mo61786a("ApplicationId");
            awsJsonWriter.mo61781b(applicationId);
        }
        if (analyticsConfigurationType.getRoleArn() != null) {
            String roleArn = analyticsConfigurationType.getRoleArn();
            awsJsonWriter.mo61786a("RoleArn");
            awsJsonWriter.mo61781b(roleArn);
        }
        if (analyticsConfigurationType.getExternalId() != null) {
            String externalId = analyticsConfigurationType.getExternalId();
            awsJsonWriter.mo61786a("ExternalId");
            awsJsonWriter.mo61781b(externalId);
        }
        if (analyticsConfigurationType.getUserDataShared() != null) {
            Boolean userDataShared = analyticsConfigurationType.getUserDataShared();
            awsJsonWriter.mo61786a("UserDataShared");
            awsJsonWriter.mo61783a(userDataShared.booleanValue());
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static AnalyticsConfigurationTypeJsonMarshaller m64236a() {
        if (f7947a == null) {
            f7947a = new AnalyticsConfigurationTypeJsonMarshaller();
        }
        return f7947a;
    }
}
