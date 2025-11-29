package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UICustomizationType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.DateJsonUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class UICustomizationTypeJsonUnmarshaller implements Unmarshaller<UICustomizationType, JsonUnmarshallerContext> {
    private static UICustomizationTypeJsonUnmarshaller instance;

    UICustomizationTypeJsonUnmarshaller() {
    }

    public UICustomizationType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            UICustomizationType uICustomizationType = new UICustomizationType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("UserPoolId")) {
                    uICustomizationType.setUserPoolId(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("ClientId")) {
                    uICustomizationType.setClientId(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("ImageUrl")) {
                    uICustomizationType.setImageUrl(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("CSS")) {
                    uICustomizationType.setCSS(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("CSSVersion")) {
                    uICustomizationType.setCSSVersion(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("LastModifiedDate")) {
                    uICustomizationType.setLastModifiedDate(DateJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("CreationDate")) {
                    uICustomizationType.setCreationDate(DateJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return uICustomizationType;
        }
        reader.skipValue();
        return null;
    }

    public static UICustomizationTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new UICustomizationTypeJsonUnmarshaller();
        }
        return instance;
    }
}
