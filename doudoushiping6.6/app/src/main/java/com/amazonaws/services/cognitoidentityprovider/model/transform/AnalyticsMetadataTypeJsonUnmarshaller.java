package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class AnalyticsMetadataTypeJsonUnmarshaller implements Unmarshaller<AnalyticsMetadataType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AnalyticsMetadataTypeJsonUnmarshaller f7950a;

    AnalyticsMetadataTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AnalyticsMetadataType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("AnalyticsEndpointId")) {
                analyticsMetadataType.setAnalyticsEndpointId(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return analyticsMetadataType;
    }

    /* renamed from: a */
    public static AnalyticsMetadataTypeJsonUnmarshaller m64230a() {
        if (f7950a == null) {
            f7950a = new AnalyticsMetadataTypeJsonUnmarshaller();
        }
        return f7950a;
    }
}
