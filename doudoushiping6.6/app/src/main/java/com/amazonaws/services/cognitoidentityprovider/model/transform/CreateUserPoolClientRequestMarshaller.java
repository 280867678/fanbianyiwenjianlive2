package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolClientRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;

/* loaded from: classes2.dex */
public class CreateUserPoolClientRequestMarshaller implements Marshaller<Request<CreateUserPoolClientRequest>, CreateUserPoolClientRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<CreateUserPoolClientRequest> mo62079a(CreateUserPoolClientRequest createUserPoolClientRequest) {
        if (createUserPoolClientRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(createUserPoolClientRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.CreateUserPoolClient");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (createUserPoolClientRequest.getUserPoolId() != null) {
                    String userPoolId = createUserPoolClientRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (createUserPoolClientRequest.getClientName() != null) {
                    String clientName = createUserPoolClientRequest.getClientName();
                    a.mo61786a("ClientName");
                    a.mo61781b(clientName);
                }
                if (createUserPoolClientRequest.getGenerateSecret() != null) {
                    Boolean generateSecret = createUserPoolClientRequest.getGenerateSecret();
                    a.mo61786a("GenerateSecret");
                    a.mo61783a(generateSecret.booleanValue());
                }
                if (createUserPoolClientRequest.getRefreshTokenValidity() != null) {
                    Integer refreshTokenValidity = createUserPoolClientRequest.getRefreshTokenValidity();
                    a.mo61786a("RefreshTokenValidity");
                    a.mo61787a(refreshTokenValidity);
                }
                if (createUserPoolClientRequest.getReadAttributes() != null) {
                    List<String> readAttributes = createUserPoolClientRequest.getReadAttributes();
                    a.mo61786a("ReadAttributes");
                    a.mo61790a();
                    for (String str : readAttributes) {
                        if (str != null) {
                            a.mo61781b(str);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolClientRequest.getWriteAttributes() != null) {
                    List<String> writeAttributes = createUserPoolClientRequest.getWriteAttributes();
                    a.mo61786a("WriteAttributes");
                    a.mo61790a();
                    for (String str2 : writeAttributes) {
                        if (str2 != null) {
                            a.mo61781b(str2);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolClientRequest.getExplicitAuthFlows() != null) {
                    List<String> explicitAuthFlows = createUserPoolClientRequest.getExplicitAuthFlows();
                    a.mo61786a("ExplicitAuthFlows");
                    a.mo61790a();
                    for (String str3 : explicitAuthFlows) {
                        if (str3 != null) {
                            a.mo61781b(str3);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolClientRequest.getSupportedIdentityProviders() != null) {
                    List<String> supportedIdentityProviders = createUserPoolClientRequest.getSupportedIdentityProviders();
                    a.mo61786a("SupportedIdentityProviders");
                    a.mo61790a();
                    for (String str4 : supportedIdentityProviders) {
                        if (str4 != null) {
                            a.mo61781b(str4);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolClientRequest.getCallbackURLs() != null) {
                    List<String> callbackURLs = createUserPoolClientRequest.getCallbackURLs();
                    a.mo61786a("CallbackURLs");
                    a.mo61790a();
                    for (String str5 : callbackURLs) {
                        if (str5 != null) {
                            a.mo61781b(str5);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolClientRequest.getLogoutURLs() != null) {
                    List<String> logoutURLs = createUserPoolClientRequest.getLogoutURLs();
                    a.mo61786a("LogoutURLs");
                    a.mo61790a();
                    for (String str6 : logoutURLs) {
                        if (str6 != null) {
                            a.mo61781b(str6);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolClientRequest.getDefaultRedirectURI() != null) {
                    String defaultRedirectURI = createUserPoolClientRequest.getDefaultRedirectURI();
                    a.mo61786a("DefaultRedirectURI");
                    a.mo61781b(defaultRedirectURI);
                }
                if (createUserPoolClientRequest.getAllowedOAuthFlows() != null) {
                    List<String> allowedOAuthFlows = createUserPoolClientRequest.getAllowedOAuthFlows();
                    a.mo61786a("AllowedOAuthFlows");
                    a.mo61790a();
                    for (String str7 : allowedOAuthFlows) {
                        if (str7 != null) {
                            a.mo61781b(str7);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolClientRequest.getAllowedOAuthScopes() != null) {
                    List<String> allowedOAuthScopes = createUserPoolClientRequest.getAllowedOAuthScopes();
                    a.mo61786a("AllowedOAuthScopes");
                    a.mo61790a();
                    for (String str8 : allowedOAuthScopes) {
                        if (str8 != null) {
                            a.mo61781b(str8);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolClientRequest.getAllowedOAuthFlowsUserPoolClient() != null) {
                    Boolean allowedOAuthFlowsUserPoolClient = createUserPoolClientRequest.getAllowedOAuthFlowsUserPoolClient();
                    a.mo61786a("AllowedOAuthFlowsUserPoolClient");
                    a.mo61783a(allowedOAuthFlowsUserPoolClient.booleanValue());
                }
                if (createUserPoolClientRequest.getAnalyticsConfiguration() != null) {
                    AnalyticsConfigurationType analyticsConfiguration = createUserPoolClientRequest.getAnalyticsConfiguration();
                    a.mo61786a("AnalyticsConfiguration");
                    AnalyticsConfigurationTypeJsonMarshaller.m64236a().m64235a(analyticsConfiguration, a);
                }
                if (createUserPoolClientRequest.getPreventUserExistenceErrors() != null) {
                    String preventUserExistenceErrors = createUserPoolClientRequest.getPreventUserExistenceErrors();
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
            throw new AmazonClientException("Invalid argument passed to marshall(CreateUserPoolClientRequest)");
        }
    }
}
