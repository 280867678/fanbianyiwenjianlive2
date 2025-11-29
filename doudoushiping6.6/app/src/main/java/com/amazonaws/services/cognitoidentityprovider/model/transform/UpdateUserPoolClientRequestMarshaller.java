package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolClientRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;

/* loaded from: classes2.dex */
public class UpdateUserPoolClientRequestMarshaller implements Marshaller<Request<UpdateUserPoolClientRequest>, UpdateUserPoolClientRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<UpdateUserPoolClientRequest> mo62079a(UpdateUserPoolClientRequest updateUserPoolClientRequest) {
        if (updateUserPoolClientRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(updateUserPoolClientRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateUserPoolClient");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (updateUserPoolClientRequest.getUserPoolId() != null) {
                    String userPoolId = updateUserPoolClientRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (updateUserPoolClientRequest.getClientId() != null) {
                    String clientId = updateUserPoolClientRequest.getClientId();
                    a.mo61786a("ClientId");
                    a.mo61781b(clientId);
                }
                if (updateUserPoolClientRequest.getClientName() != null) {
                    String clientName = updateUserPoolClientRequest.getClientName();
                    a.mo61786a("ClientName");
                    a.mo61781b(clientName);
                }
                if (updateUserPoolClientRequest.getRefreshTokenValidity() != null) {
                    Integer refreshTokenValidity = updateUserPoolClientRequest.getRefreshTokenValidity();
                    a.mo61786a("RefreshTokenValidity");
                    a.mo61787a(refreshTokenValidity);
                }
                if (updateUserPoolClientRequest.getReadAttributes() != null) {
                    List<String> readAttributes = updateUserPoolClientRequest.getReadAttributes();
                    a.mo61786a("ReadAttributes");
                    a.mo61790a();
                    for (String str : readAttributes) {
                        if (str != null) {
                            a.mo61781b(str);
                        }
                    }
                    a.mo61782b();
                }
                if (updateUserPoolClientRequest.getWriteAttributes() != null) {
                    List<String> writeAttributes = updateUserPoolClientRequest.getWriteAttributes();
                    a.mo61786a("WriteAttributes");
                    a.mo61790a();
                    for (String str2 : writeAttributes) {
                        if (str2 != null) {
                            a.mo61781b(str2);
                        }
                    }
                    a.mo61782b();
                }
                if (updateUserPoolClientRequest.getExplicitAuthFlows() != null) {
                    List<String> explicitAuthFlows = updateUserPoolClientRequest.getExplicitAuthFlows();
                    a.mo61786a("ExplicitAuthFlows");
                    a.mo61790a();
                    for (String str3 : explicitAuthFlows) {
                        if (str3 != null) {
                            a.mo61781b(str3);
                        }
                    }
                    a.mo61782b();
                }
                if (updateUserPoolClientRequest.getSupportedIdentityProviders() != null) {
                    List<String> supportedIdentityProviders = updateUserPoolClientRequest.getSupportedIdentityProviders();
                    a.mo61786a("SupportedIdentityProviders");
                    a.mo61790a();
                    for (String str4 : supportedIdentityProviders) {
                        if (str4 != null) {
                            a.mo61781b(str4);
                        }
                    }
                    a.mo61782b();
                }
                if (updateUserPoolClientRequest.getCallbackURLs() != null) {
                    List<String> callbackURLs = updateUserPoolClientRequest.getCallbackURLs();
                    a.mo61786a("CallbackURLs");
                    a.mo61790a();
                    for (String str5 : callbackURLs) {
                        if (str5 != null) {
                            a.mo61781b(str5);
                        }
                    }
                    a.mo61782b();
                }
                if (updateUserPoolClientRequest.getLogoutURLs() != null) {
                    List<String> logoutURLs = updateUserPoolClientRequest.getLogoutURLs();
                    a.mo61786a("LogoutURLs");
                    a.mo61790a();
                    for (String str6 : logoutURLs) {
                        if (str6 != null) {
                            a.mo61781b(str6);
                        }
                    }
                    a.mo61782b();
                }
                if (updateUserPoolClientRequest.getDefaultRedirectURI() != null) {
                    String defaultRedirectURI = updateUserPoolClientRequest.getDefaultRedirectURI();
                    a.mo61786a("DefaultRedirectURI");
                    a.mo61781b(defaultRedirectURI);
                }
                if (updateUserPoolClientRequest.getAllowedOAuthFlows() != null) {
                    List<String> allowedOAuthFlows = updateUserPoolClientRequest.getAllowedOAuthFlows();
                    a.mo61786a("AllowedOAuthFlows");
                    a.mo61790a();
                    for (String str7 : allowedOAuthFlows) {
                        if (str7 != null) {
                            a.mo61781b(str7);
                        }
                    }
                    a.mo61782b();
                }
                if (updateUserPoolClientRequest.getAllowedOAuthScopes() != null) {
                    List<String> allowedOAuthScopes = updateUserPoolClientRequest.getAllowedOAuthScopes();
                    a.mo61786a("AllowedOAuthScopes");
                    a.mo61790a();
                    for (String str8 : allowedOAuthScopes) {
                        if (str8 != null) {
                            a.mo61781b(str8);
                        }
                    }
                    a.mo61782b();
                }
                if (updateUserPoolClientRequest.getAllowedOAuthFlowsUserPoolClient() != null) {
                    Boolean allowedOAuthFlowsUserPoolClient = updateUserPoolClientRequest.getAllowedOAuthFlowsUserPoolClient();
                    a.mo61786a("AllowedOAuthFlowsUserPoolClient");
                    a.mo61783a(allowedOAuthFlowsUserPoolClient.booleanValue());
                }
                if (updateUserPoolClientRequest.getAnalyticsConfiguration() != null) {
                    AnalyticsConfigurationType analyticsConfiguration = updateUserPoolClientRequest.getAnalyticsConfiguration();
                    a.mo61786a("AnalyticsConfiguration");
                    AnalyticsConfigurationTypeJsonMarshaller.m64236a().m64235a(analyticsConfiguration, a);
                }
                if (updateUserPoolClientRequest.getPreventUserExistenceErrors() != null) {
                    String preventUserExistenceErrors = updateUserPoolClientRequest.getPreventUserExistenceErrors();
                    a.mo61786a("PreventUserExistenceErrors");
                    a.mo61781b(preventUserExistenceErrors);
                }
                a.mo61779d();
                a.mo61776g();
                String stringWriter2 = stringWriter.toString();
                byte[] bytes = stringWriter2.getBytes(StringUtils.f9201a);
                defaultRequest.mo66332a(new StringInputStream(stringWriter2));
                defaultRequest.mo66330a("Content-Length", Integer.toString(bytes.length));
                if (!defaultRequest.mo66326b().containsKey("Content-Type")) {
                    defaultRequest.mo66330a("Content-Type", "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (Throwable th) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + th.getMessage(), th);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateUserPoolClientRequest)");
        }
    }
}
