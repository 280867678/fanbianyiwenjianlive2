package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import com.amazonaws.services.cognitoidentityprovider.model.DeviceType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
class DeviceTypeJsonMarshaller {

    /* renamed from: a */
    private static DeviceTypeJsonMarshaller f7994a;

    DeviceTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64114a(DeviceType deviceType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (deviceType.getDeviceKey() != null) {
            String deviceKey = deviceType.getDeviceKey();
            awsJsonWriter.mo61786a("DeviceKey");
            awsJsonWriter.mo61781b(deviceKey);
        }
        if (deviceType.getDeviceAttributes() != null) {
            List<AttributeType> deviceAttributes = deviceType.getDeviceAttributes();
            awsJsonWriter.mo61786a("DeviceAttributes");
            awsJsonWriter.mo61790a();
            for (AttributeType attributeType : deviceAttributes) {
                if (attributeType != null) {
                    AttributeTypeJsonMarshaller.m64225a().m64224a(attributeType, awsJsonWriter);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (deviceType.getDeviceCreateDate() != null) {
            Date deviceCreateDate = deviceType.getDeviceCreateDate();
            awsJsonWriter.mo61786a("DeviceCreateDate");
            awsJsonWriter.mo61784a(deviceCreateDate);
        }
        if (deviceType.getDeviceLastModifiedDate() != null) {
            Date deviceLastModifiedDate = deviceType.getDeviceLastModifiedDate();
            awsJsonWriter.mo61786a("DeviceLastModifiedDate");
            awsJsonWriter.mo61784a(deviceLastModifiedDate);
        }
        if (deviceType.getDeviceLastAuthenticatedDate() != null) {
            Date deviceLastAuthenticatedDate = deviceType.getDeviceLastAuthenticatedDate();
            awsJsonWriter.mo61786a("DeviceLastAuthenticatedDate");
            awsJsonWriter.mo61784a(deviceLastAuthenticatedDate);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static DeviceTypeJsonMarshaller m64115a() {
        if (f7994a == null) {
            f7994a = new DeviceTypeJsonMarshaller();
        }
        return f7994a;
    }
}
