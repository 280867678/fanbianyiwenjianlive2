package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class AnalyticsMetadataTypeJsonMarshaller {

    /* renamed from: a */
    private static AnalyticsMetadataTypeJsonMarshaller f7949a;

    AnalyticsMetadataTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64231a(AnalyticsMetadataType analyticsMetadataType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (analyticsMetadataType.getAnalyticsEndpointId() != null) {
            String analyticsEndpointId = analyticsMetadataType.getAnalyticsEndpointId();
            awsJsonWriter.mo61786a("AnalyticsEndpointId");
            awsJsonWriter.mo61781b(analyticsEndpointId);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static AnalyticsMetadataTypeJsonMarshaller m64232a() {
        if (f7949a == null) {
            f7949a = new AnalyticsMetadataTypeJsonMarshaller();
        }
        return f7949a;
    }
}
