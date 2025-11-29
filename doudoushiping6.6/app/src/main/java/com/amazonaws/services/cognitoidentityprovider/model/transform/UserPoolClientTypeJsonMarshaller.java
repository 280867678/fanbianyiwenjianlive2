package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolClientType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
class UserPoolClientTypeJsonMarshaller {

    /* renamed from: a */
    private static UserPoolClientTypeJsonMarshaller f8109a;

    UserPoolClientTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63840a(UserPoolClientType userPoolClientType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (userPoolClientType.getUserPoolId() != null) {
            String userPoolId = userPoolClientType.getUserPoolId();
            awsJsonWriter.mo61786a("UserPoolId");
            awsJsonWriter.mo61781b(userPoolId);
        }
        if (userPoolClientType.getClientName() != null) {
            String clientName = userPoolClientType.getClientName();
            awsJsonWriter.mo61786a("ClientName");
            awsJsonWriter.mo61781b(clientName);
        }
        if (userPoolClientType.getClientId() != null) {
            String clientId = userPoolClientType.getClientId();
            awsJsonWriter.mo61786a("ClientId");
            awsJsonWriter.mo61781b(clientId);
        }
        if (userPoolClientType.getClientSecret() != null) {
            String clientSecret = userPoolClientType.getClientSecret();
            awsJsonWriter.mo61786a("ClientSecret");
            awsJsonWriter.mo61781b(clientSecret);
        }
        if (userPoolClientType.getLastModifiedDate() != null) {
            Date lastModifiedDate = userPoolClientType.getLastModifiedDate();
            awsJsonWriter.mo61786a("LastModifiedDate");
            awsJsonWriter.mo61784a(lastModifiedDate);
        }
        if (userPoolClientType.getCreationDate() != null) {
            Date creationDate = userPoolClientType.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        if (userPoolClientType.getRefreshTokenValidity() != null) {
            Integer refreshTokenValidity = userPoolClientType.getRefreshTokenValidity();
            awsJsonWriter.mo61786a("RefreshTokenValidity");
            awsJsonWriter.mo61787a(refreshTokenValidity);
        }
        if (userPoolClientType.getReadAttributes() != null) {
            List<String> readAttributes = userPoolClientType.getReadAttributes();
            awsJsonWriter.mo61786a("ReadAttributes");
            awsJsonWriter.mo61790a();
            for (String str : readAttributes) {
                if (str != null) {
                    awsJsonWriter.mo61781b(str);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolClientType.getWriteAttributes() != null) {
            List<String> writeAttributes = userPoolClientType.getWriteAttributes();
            awsJsonWriter.mo61786a("WriteAttributes");
            awsJsonWriter.mo61790a();
            for (String str2 : writeAttributes) {
                if (str2 != null) {
                    awsJsonWriter.mo61781b(str2);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolClientType.getExplicitAuthFlows() != null) {
            List<String> explicitAuthFlows = userPoolClientType.getExplicitAuthFlows();
            awsJsonWriter.mo61786a("ExplicitAuthFlows");
            awsJsonWriter.mo61790a();
            for (String str3 : explicitAuthFlows) {
                if (str3 != null) {
                    awsJsonWriter.mo61781b(str3);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolClientType.getSupportedIdentityProviders() != null) {
            List<String> supportedIdentityProviders = userPoolClientType.getSupportedIdentityProviders();
            awsJsonWriter.mo61786a("SupportedIdentityProviders");
            awsJsonWriter.mo61790a();
            for (String str4 : supportedIdentityProviders) {
                if (str4 != null) {
                    awsJsonWriter.mo61781b(str4);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolClientType.getCallbackURLs() != null) {
            List<String> callbackURLs = userPoolClientType.getCallbackURLs();
            awsJsonWriter.mo61786a("CallbackURLs");
            awsJsonWriter.mo61790a();
            for (String str5 : callbackURLs) {
                if (str5 != null) {
                    awsJsonWriter.mo61781b(str5);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolClientType.getLogoutURLs() != null) {
            List<String> logoutURLs = userPoolClientType.getLogoutURLs();
            awsJsonWriter.mo61786a("LogoutURLs");
            awsJsonWriter.mo61790a();
            for (String str6 : logoutURLs) {
                if (str6 != null) {
                    awsJsonWriter.mo61781b(str6);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolClientType.getDefaultRedirectURI() != null) {
            String defaultRedirectURI = userPoolClientType.getDefaultRedirectURI();
            awsJsonWriter.mo61786a("DefaultRedirectURI");
            awsJsonWriter.mo61781b(defaultRedirectURI);
        }
        if (userPoolClientType.getAllowedOAuthFlows() != null) {
            List<String> allowedOAuthFlows = userPoolClientType.getAllowedOAuthFlows();
            awsJsonWriter.mo61786a("AllowedOAuthFlows");
            awsJsonWriter.mo61790a();
            for (String str7 : allowedOAuthFlows) {
                if (str7 != null) {
                    awsJsonWriter.mo61781b(str7);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolClientType.getAllowedOAuthScopes() != null) {
            List<String> allowedOAuthScopes = userPoolClientType.getAllowedOAuthScopes();
            awsJsonWriter.mo61786a("AllowedOAuthScopes");
            awsJsonWriter.mo61790a();
            for (String str8 : allowedOAuthScopes) {
                if (str8 != null) {
                    awsJsonWriter.mo61781b(str8);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolClientType.getAllowedOAuthFlowsUserPoolClient() != null) {
            Boolean allowedOAuthFlowsUserPoolClient = userPoolClientType.getAllowedOAuthFlowsUserPoolClient();
            awsJsonWriter.mo61786a("AllowedOAuthFlowsUserPoolClient");
            awsJsonWriter.mo61783a(allowedOAuthFlowsUserPoolClient.booleanValue());
        }
        if (userPoolClientType.getAnalyticsConfiguration() != null) {
            AnalyticsConfigurationType analyticsConfiguration = userPoolClientType.getAnalyticsConfiguration();
            awsJsonWriter.mo61786a("AnalyticsConfiguration");
            AnalyticsConfigurationTypeJsonMarshaller.m64236a().m64235a(analyticsConfiguration, awsJsonWriter);
        }
        if (userPoolClientType.getPreventUserExistenceErrors() != null) {
            String preventUserExistenceErrors = userPoolClientType.getPreventUserExistenceErrors();
            awsJsonWriter.mo61786a("PreventUserExistenceErrors");
            awsJsonWriter.mo61781b(preventUserExistenceErrors);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UserPoolClientTypeJsonMarshaller m63841a() {
        if (f8109a == null) {
            f8109a = new UserPoolClientTypeJsonMarshaller();
        }
        return f8109a;
    }
}
