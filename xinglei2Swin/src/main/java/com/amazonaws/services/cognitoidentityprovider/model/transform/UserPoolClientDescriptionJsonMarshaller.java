package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UserPoolClientDescription;
import com.amazonaws.util.json.AwsJsonWriter;

class UserPoolClientDescriptionJsonMarshaller {
    private static UserPoolClientDescriptionJsonMarshaller instance;

    UserPoolClientDescriptionJsonMarshaller() {
    }

    public void marshall(UserPoolClientDescription userPoolClientDescription, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (userPoolClientDescription.getClientId() != null) {
            String clientId = userPoolClientDescription.getClientId();
            awsJsonWriter.name("ClientId");
            awsJsonWriter.value(clientId);
        }
        if (userPoolClientDescription.getUserPoolId() != null) {
            clientId = userPoolClientDescription.getUserPoolId();
            awsJsonWriter.name("UserPoolId");
            awsJsonWriter.value(clientId);
        }
        if (userPoolClientDescription.getClientName() != null) {
            userPoolClientDescription = userPoolClientDescription.getClientName();
            awsJsonWriter.name("ClientName");
            awsJsonWriter.value(userPoolClientDescription);
        }
        awsJsonWriter.endObject();
    }

    public static UserPoolClientDescriptionJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new UserPoolClientDescriptionJsonMarshaller();
        }
        return instance;
    }
}
