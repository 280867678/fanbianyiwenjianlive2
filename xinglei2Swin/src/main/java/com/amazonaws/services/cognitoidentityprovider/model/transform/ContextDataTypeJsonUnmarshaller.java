package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ContextDataType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class ContextDataTypeJsonUnmarshaller implements Unmarshaller<ContextDataType, JsonUnmarshallerContext> {
    private static ContextDataTypeJsonUnmarshaller instance;

    ContextDataTypeJsonUnmarshaller() {
    }

    public ContextDataType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            ContextDataType contextDataType = new ContextDataType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("IpAddress")) {
                    contextDataType.setIpAddress(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("ServerName")) {
                    contextDataType.setServerName(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("ServerPath")) {
                    contextDataType.setServerPath(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("HttpHeaders")) {
                    contextDataType.setHttpHeaders(new ListUnmarshaller(HttpHeaderJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("EncodedData")) {
                    contextDataType.setEncodedData(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return contextDataType;
        }
        reader.skipValue();
        return null;
    }

    public static ContextDataTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new ContextDataTypeJsonUnmarshaller();
        }
        return instance;
    }
}
