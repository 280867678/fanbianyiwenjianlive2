package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.NewDeviceMetadataType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class NewDeviceMetadataTypeJsonMarshaller {

    /* renamed from: a */
    private static NewDeviceMetadataTypeJsonMarshaller f8040a;

    NewDeviceMetadataTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63999a(NewDeviceMetadataType newDeviceMetadataType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (newDeviceMetadataType.getDeviceKey() != null) {
            String deviceKey = newDeviceMetadataType.getDeviceKey();
            awsJsonWriter.mo61786a("DeviceKey");
            awsJsonWriter.mo61781b(deviceKey);
        }
        if (newDeviceMetadataType.getDeviceGroupKey() != null) {
            String deviceGroupKey = newDeviceMetadataType.getDeviceGroupKey();
            awsJsonWriter.mo61786a("DeviceGroupKey");
            awsJsonWriter.mo61781b(deviceGroupKey);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static NewDeviceMetadataTypeJsonMarshaller m64000a() {
        if (f8040a == null) {
            f8040a = new NewDeviceMetadataTypeJsonMarshaller();
        }
        return f8040a;
    }
}
