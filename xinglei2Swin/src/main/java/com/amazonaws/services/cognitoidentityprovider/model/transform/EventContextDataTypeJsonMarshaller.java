package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.cognito.clientcontext.datacollection.DataRecordKey;
import com.amazonaws.services.cognitoidentityprovider.model.EventContextDataType;
import com.amazonaws.util.json.AwsJsonWriter;

class EventContextDataTypeJsonMarshaller {
    private static EventContextDataTypeJsonMarshaller instance;

    EventContextDataTypeJsonMarshaller() {
    }

    public void marshall(EventContextDataType eventContextDataType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (eventContextDataType.getIpAddress() != null) {
            String ipAddress = eventContextDataType.getIpAddress();
            awsJsonWriter.name("IpAddress");
            awsJsonWriter.value(ipAddress);
        }
        if (eventContextDataType.getDeviceName() != null) {
            ipAddress = eventContextDataType.getDeviceName();
            awsJsonWriter.name(DataRecordKey.MODEL);
            awsJsonWriter.value(ipAddress);
        }
        if (eventContextDataType.getTimezone() != null) {
            ipAddress = eventContextDataType.getTimezone();
            awsJsonWriter.name("Timezone");
            awsJsonWriter.value(ipAddress);
        }
        if (eventContextDataType.getCity() != null) {
            ipAddress = eventContextDataType.getCity();
            awsJsonWriter.name("City");
            awsJsonWriter.value(ipAddress);
        }
        if (eventContextDataType.getCountry() != null) {
            eventContextDataType = eventContextDataType.getCountry();
            awsJsonWriter.name("Country");
            awsJsonWriter.value(eventContextDataType);
        }
        awsJsonWriter.endObject();
    }

    public static EventContextDataTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new EventContextDataTypeJsonMarshaller();
        }
        return instance;
    }
}
