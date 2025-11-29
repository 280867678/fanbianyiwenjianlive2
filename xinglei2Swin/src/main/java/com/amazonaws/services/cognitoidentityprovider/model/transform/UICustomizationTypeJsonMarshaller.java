package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UICustomizationType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

class UICustomizationTypeJsonMarshaller {
    private static UICustomizationTypeJsonMarshaller instance;

    UICustomizationTypeJsonMarshaller() {
    }

    public void marshall(UICustomizationType uICustomizationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (uICustomizationType.getUserPoolId() != null) {
            String userPoolId = uICustomizationType.getUserPoolId();
            awsJsonWriter.name("UserPoolId");
            awsJsonWriter.value(userPoolId);
        }
        if (uICustomizationType.getClientId() != null) {
            userPoolId = uICustomizationType.getClientId();
            awsJsonWriter.name("ClientId");
            awsJsonWriter.value(userPoolId);
        }
        if (uICustomizationType.getImageUrl() != null) {
            userPoolId = uICustomizationType.getImageUrl();
            awsJsonWriter.name("ImageUrl");
            awsJsonWriter.value(userPoolId);
        }
        if (uICustomizationType.getCSS() != null) {
            userPoolId = uICustomizationType.getCSS();
            awsJsonWriter.name("CSS");
            awsJsonWriter.value(userPoolId);
        }
        if (uICustomizationType.getCSSVersion() != null) {
            userPoolId = uICustomizationType.getCSSVersion();
            awsJsonWriter.name("CSSVersion");
            awsJsonWriter.value(userPoolId);
        }
        if (uICustomizationType.getLastModifiedDate() != null) {
            Date lastModifiedDate = uICustomizationType.getLastModifiedDate();
            awsJsonWriter.name("LastModifiedDate");
            awsJsonWriter.value(lastModifiedDate);
        }
        if (uICustomizationType.getCreationDate() != null) {
            uICustomizationType = uICustomizationType.getCreationDate();
            awsJsonWriter.name("CreationDate");
            awsJsonWriter.value(uICustomizationType);
        }
        awsJsonWriter.endObject();
    }

    public static UICustomizationTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new UICustomizationTypeJsonMarshaller();
        }
        return instance;
    }
}
