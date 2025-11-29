package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ResourceServerScopeType;
import com.amazonaws.services.cognitoidentityprovider.model.ResourceServerType;
import com.amazonaws.util.json.AwsJsonWriter;

class ResourceServerTypeJsonMarshaller {
    private static ResourceServerTypeJsonMarshaller instance;

    ResourceServerTypeJsonMarshaller() {
    }

    public void marshall(ResourceServerType resourceServerType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (resourceServerType.getUserPoolId() != null) {
            String userPoolId = resourceServerType.getUserPoolId();
            awsJsonWriter.name("UserPoolId");
            awsJsonWriter.value(userPoolId);
        }
        if (resourceServerType.getIdentifier() != null) {
            userPoolId = resourceServerType.getIdentifier();
            awsJsonWriter.name("Identifier");
            awsJsonWriter.value(userPoolId);
        }
        if (resourceServerType.getName() != null) {
            userPoolId = resourceServerType.getName();
            awsJsonWriter.name("Name");
            awsJsonWriter.value(userPoolId);
        }
        if (resourceServerType.getScopes() != null) {
            ResourceServerType<ResourceServerScopeType> scopes = resourceServerType.getScopes();
            awsJsonWriter.name("Scopes");
            awsJsonWriter.beginArray();
            for (ResourceServerScopeType resourceServerScopeType : scopes) {
                if (resourceServerScopeType != null) {
                    ResourceServerScopeTypeJsonMarshaller.getInstance().marshall(resourceServerScopeType, awsJsonWriter);
                }
            }
            awsJsonWriter.endArray();
        }
        awsJsonWriter.endObject();
    }

    public static ResourceServerTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new ResourceServerTypeJsonMarshaller();
        }
        return instance;
    }
}
