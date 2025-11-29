package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolDescriptionType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.DateJsonUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class UserPoolDescriptionTypeJsonUnmarshaller implements Unmarshaller<UserPoolDescriptionType, JsonUnmarshallerContext> {
    private static UserPoolDescriptionTypeJsonUnmarshaller instance;

    UserPoolDescriptionTypeJsonUnmarshaller() {
    }

    public UserPoolDescriptionType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            UserPoolDescriptionType userPoolDescriptionType = new UserPoolDescriptionType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals(JsonDocumentFields.POLICY_ID)) {
                    userPoolDescriptionType.setId(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("Name")) {
                    userPoolDescriptionType.setName(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("LambdaConfig")) {
                    userPoolDescriptionType.setLambdaConfig(LambdaConfigTypeJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("Status")) {
                    userPoolDescriptionType.setStatus(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("LastModifiedDate")) {
                    userPoolDescriptionType.setLastModifiedDate(DateJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("CreationDate")) {
                    userPoolDescriptionType.setCreationDate(DateJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return userPoolDescriptionType;
        }
        reader.skipValue();
        return null;
    }

    public static UserPoolDescriptionTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new UserPoolDescriptionTypeJsonUnmarshaller();
        }
        return instance;
    }
}
