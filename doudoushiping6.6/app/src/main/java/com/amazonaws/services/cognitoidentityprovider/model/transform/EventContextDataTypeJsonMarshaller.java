package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.cognito.clientcontext.datacollection.DataRecordKey;
import com.amazonaws.services.cognitoidentityprovider.model.EventContextDataType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class EventContextDataTypeJsonMarshaller {

    /* renamed from: a */
    private static EventContextDataTypeJsonMarshaller f8000a;

    EventContextDataTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64102a(EventContextDataType eventContextDataType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (eventContextDataType.getIpAddress() != null) {
            String ipAddress = eventContextDataType.getIpAddress();
            awsJsonWriter.mo61786a("IpAddress");
            awsJsonWriter.mo61781b(ipAddress);
        }
        if (eventContextDataType.getDeviceName() != null) {
            String deviceName = eventContextDataType.getDeviceName();
            awsJsonWriter.mo61786a(DataRecordKey.f6187i);
            awsJsonWriter.mo61781b(deviceName);
        }
        if (eventContextDataType.getTimezone() != null) {
            String timezone = eventContextDataType.getTimezone();
            awsJsonWriter.mo61786a("Timezone");
            awsJsonWriter.mo61781b(timezone);
        }
        if (eventContextDataType.getCity() != null) {
            String city = eventContextDataType.getCity();
            awsJsonWriter.mo61786a("City");
            awsJsonWriter.mo61781b(city);
        }
        if (eventContextDataType.getCountry() != null) {
            String country = eventContextDataType.getCountry();
            awsJsonWriter.mo61786a("Country");
            awsJsonWriter.mo61781b(country);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static EventContextDataTypeJsonMarshaller m64103a() {
        if (f8000a == null) {
            f8000a = new EventContextDataTypeJsonMarshaller();
        }
        return f8000a;
    }
}
