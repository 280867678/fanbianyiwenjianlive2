package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolClientType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;
import java.util.List;

class UserPoolClientTypeJsonMarshaller {
    private static UserPoolClientTypeJsonMarshaller instance;

    UserPoolClientTypeJsonMarshaller() {
    }

    public void marshall(UserPoolClientType userPoolClientType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (userPoolClientType.getUserPoolId() != null) {
            String userPoolId = userPoolClientType.getUserPoolId();
            awsJsonWriter.name("UserPoolId");
            awsJsonWriter.value(userPoolId);
        }
        if (userPoolClientType.getClientName() != null) {
            userPoolId = userPoolClientType.getClientName();
            awsJsonWriter.name("ClientName");
            awsJsonWriter.value(userPoolId);
        }
        if (userPoolClientType.getClientId() != null) {
            userPoolId = userPoolClientType.getClientId();
            awsJsonWriter.name("ClientId");
            awsJsonWriter.value(userPoolId);
        }
        if (userPoolClientType.getClientSecret() != null) {
            userPoolId = userPoolClientType.getClientSecret();
            awsJsonWriter.name("ClientSecret");
            awsJsonWriter.value(userPoolId);
        }
        if (userPoolClientType.getLastModifiedDate() != null) {
            Date lastModifiedDate = userPoolClientType.getLastModifiedDate();
            awsJsonWriter.name("LastModifiedDate");
            awsJsonWriter.value(lastModifiedDate);
        }
        if (userPoolClientType.getCreationDate() != null) {
            lastModifiedDate = userPoolClientType.getCreationDate();
            awsJsonWriter.name("CreationDate");
            awsJsonWriter.value(lastModifiedDate);
        }
        if (userPoolClientType.getRefreshTokenValidity() != null) {
            Number refreshTokenValidity = userPoolClientType.getRefreshTokenValidity();
            awsJsonWriter.name("RefreshTokenValidity");
            awsJsonWriter.value(refreshTokenValidity);
        }
        if (userPoolClientType.getReadAttributes() != null) {
            List<String> readAttributes = userPoolClientType.getReadAttributes();
            awsJsonWriter.name("ReadAttributes");
            awsJsonWriter.beginArray();
            for (String str : readAttributes) {
                if (str != null) {
                    awsJsonWriter.value(str);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolClientType.getWriteAttributes() != null) {
            readAttributes = userPoolClientType.getWriteAttributes();
            awsJsonWriter.name("WriteAttributes");
            awsJsonWriter.beginArray();
            for (String str2 : readAttributes) {
                if (str2 != null) {
                    awsJsonWriter.value(str2);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolClientType.getExplicitAuthFlows() != null) {
            readAttributes = userPoolClientType.getExplicitAuthFlows();
            awsJsonWriter.name("ExplicitAuthFlows");
            awsJsonWriter.beginArray();
            for (String str22 : readAttributes) {
                if (str22 != null) {
                    awsJsonWriter.value(str22);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolClientType.getSupportedIdentityProviders() != null) {
            readAttributes = userPoolClientType.getSupportedIdentityProviders();
            awsJsonWriter.name("SupportedIdentityProviders");
            awsJsonWriter.beginArray();
            for (String str222 : readAttributes) {
                if (str222 != null) {
                    awsJsonWriter.value(str222);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolClientType.getCallbackURLs() != null) {
            readAttributes = userPoolClientType.getCallbackURLs();
            awsJsonWriter.name("CallbackURLs");
            awsJsonWriter.beginArray();
            for (String str2222 : readAttributes) {
                if (str2222 != null) {
                    awsJsonWriter.value(str2222);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolClientType.getLogoutURLs() != null) {
            readAttributes = userPoolClientType.getLogoutURLs();
            awsJsonWriter.name("LogoutURLs");
            awsJsonWriter.beginArray();
            for (String str22222 : readAttributes) {
                if (str22222 != null) {
                    awsJsonWriter.value(str22222);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolClientType.getDefaultRedirectURI() != null) {
            userPoolId = userPoolClientType.getDefaultRedirectURI();
            awsJsonWriter.name("DefaultRedirectURI");
            awsJsonWriter.value(userPoolId);
        }
        if (userPoolClientType.getAllowedOAuthFlows() != null) {
            readAttributes = userPoolClientType.getAllowedOAuthFlows();
            awsJsonWriter.name("AllowedOAuthFlows");
            awsJsonWriter.beginArray();
            for (String str222222 : readAttributes) {
                if (str222222 != null) {
                    awsJsonWriter.value(str222222);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolClientType.getAllowedOAuthScopes() != null) {
            readAttributes = userPoolClientType.getAllowedOAuthScopes();
            awsJsonWriter.name("AllowedOAuthScopes");
            awsJsonWriter.beginArray();
            for (String str2222222 : readAttributes) {
                if (str2222222 != null) {
                    awsJsonWriter.value(str2222222);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolClientType.getAllowedOAuthFlowsUserPoolClient() != null) {
            Boolean allowedOAuthFlowsUserPoolClient = userPoolClientType.getAllowedOAuthFlowsUserPoolClient();
            awsJsonWriter.name("AllowedOAuthFlowsUserPoolClient");
            awsJsonWriter.value(allowedOAuthFlowsUserPoolClient.booleanValue());
        }
        if (userPoolClientType.getAnalyticsConfiguration() != null) {
            AnalyticsConfigurationType analyticsConfiguration = userPoolClientType.getAnalyticsConfiguration();
            awsJsonWriter.name("AnalyticsConfiguration");
            AnalyticsConfigurationTypeJsonMarshaller.getInstance().marshall(analyticsConfiguration, awsJsonWriter);
        }
        if (userPoolClientType.getPreventUserExistenceErrors() != null) {
            userPoolClientType = userPoolClientType.getPreventUserExistenceErrors();
            awsJsonWriter.name("PreventUserExistenceErrors");
            awsJsonWriter.value(userPoolClientType);
        }
        awsJsonWriter.endObject();
    }

    public static UserPoolClientTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new UserPoolClientTypeJsonMarshaller();
        }
        return instance;
    }
}
