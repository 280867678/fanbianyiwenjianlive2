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
import java.io.Writer;
import java.util.List;

public class CreateUserPoolClientRequestMarshaller implements Marshaller<Request<CreateUserPoolClientRequest>, CreateUserPoolClientRequest> {
    public Request<CreateUserPoolClientRequest> marshall(CreateUserPoolClientRequest createUserPoolClientRequest) {
        if (createUserPoolClientRequest != null) {
            Request<CreateUserPoolClientRequest> defaultRequest = new DefaultRequest(createUserPoolClientRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.CreateUserPoolClient");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Boolean generateSecret;
                List<String> readAttributes;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (createUserPoolClientRequest.getUserPoolId() != null) {
                    userPoolId = createUserPoolClientRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (createUserPoolClientRequest.getClientName() != null) {
                    userPoolId = createUserPoolClientRequest.getClientName();
                    jsonWriter.name("ClientName");
                    jsonWriter.value(userPoolId);
                }
                if (createUserPoolClientRequest.getGenerateSecret() != null) {
                    generateSecret = createUserPoolClientRequest.getGenerateSecret();
                    jsonWriter.name("GenerateSecret");
                    jsonWriter.value(generateSecret.booleanValue());
                }
                if (createUserPoolClientRequest.getRefreshTokenValidity() != null) {
                    Number refreshTokenValidity = createUserPoolClientRequest.getRefreshTokenValidity();
                    jsonWriter.name("RefreshTokenValidity");
                    jsonWriter.value(refreshTokenValidity);
                }
                if (createUserPoolClientRequest.getReadAttributes() != null) {
                    readAttributes = createUserPoolClientRequest.getReadAttributes();
                    jsonWriter.name("ReadAttributes");
                    jsonWriter.beginArray();
                    for (String str : readAttributes) {
                        if (str != null) {
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolClientRequest.getWriteAttributes() != null) {
                    readAttributes = createUserPoolClientRequest.getWriteAttributes();
                    jsonWriter.name("WriteAttributes");
                    jsonWriter.beginArray();
                    for (String str2 : readAttributes) {
                        if (str2 != null) {
                            jsonWriter.value(str2);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolClientRequest.getExplicitAuthFlows() != null) {
                    readAttributes = createUserPoolClientRequest.getExplicitAuthFlows();
                    jsonWriter.name("ExplicitAuthFlows");
                    jsonWriter.beginArray();
                    for (String str22 : readAttributes) {
                        if (str22 != null) {
                            jsonWriter.value(str22);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolClientRequest.getSupportedIdentityProviders() != null) {
                    readAttributes = createUserPoolClientRequest.getSupportedIdentityProviders();
                    jsonWriter.name("SupportedIdentityProviders");
                    jsonWriter.beginArray();
                    for (String str222 : readAttributes) {
                        if (str222 != null) {
                            jsonWriter.value(str222);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolClientRequest.getCallbackURLs() != null) {
                    readAttributes = createUserPoolClientRequest.getCallbackURLs();
                    jsonWriter.name("CallbackURLs");
                    jsonWriter.beginArray();
                    for (String str2222 : readAttributes) {
                        if (str2222 != null) {
                            jsonWriter.value(str2222);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolClientRequest.getLogoutURLs() != null) {
                    readAttributes = createUserPoolClientRequest.getLogoutURLs();
                    jsonWriter.name("LogoutURLs");
                    jsonWriter.beginArray();
                    for (String str22222 : readAttributes) {
                        if (str22222 != null) {
                            jsonWriter.value(str22222);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolClientRequest.getDefaultRedirectURI() != null) {
                    userPoolId = createUserPoolClientRequest.getDefaultRedirectURI();
                    jsonWriter.name("DefaultRedirectURI");
                    jsonWriter.value(userPoolId);
                }
                if (createUserPoolClientRequest.getAllowedOAuthFlows() != null) {
                    readAttributes = createUserPoolClientRequest.getAllowedOAuthFlows();
                    jsonWriter.name("AllowedOAuthFlows");
                    jsonWriter.beginArray();
                    for (String str222222 : readAttributes) {
                        if (str222222 != null) {
                            jsonWriter.value(str222222);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolClientRequest.getAllowedOAuthScopes() != null) {
                    readAttributes = createUserPoolClientRequest.getAllowedOAuthScopes();
                    jsonWriter.name("AllowedOAuthScopes");
                    jsonWriter.beginArray();
                    for (String str2222222 : readAttributes) {
                        if (str2222222 != null) {
                            jsonWriter.value(str2222222);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolClientRequest.getAllowedOAuthFlowsUserPoolClient() != null) {
                    generateSecret = createUserPoolClientRequest.getAllowedOAuthFlowsUserPoolClient();
                    jsonWriter.name("AllowedOAuthFlowsUserPoolClient");
                    jsonWriter.value(generateSecret.booleanValue());
                }
                if (createUserPoolClientRequest.getAnalyticsConfiguration() != null) {
                    AnalyticsConfigurationType analyticsConfiguration = createUserPoolClientRequest.getAnalyticsConfiguration();
                    jsonWriter.name("AnalyticsConfiguration");
                    AnalyticsConfigurationTypeJsonMarshaller.getInstance().marshall(analyticsConfiguration, jsonWriter);
                }
                if (createUserPoolClientRequest.getPreventUserExistenceErrors() != null) {
                    createUserPoolClientRequest = createUserPoolClientRequest.getPreventUserExistenceErrors();
                    jsonWriter.name("PreventUserExistenceErrors");
                    jsonWriter.value(createUserPoolClientRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                createUserPoolClientRequest = stringWriter.toString();
                byte[] bytes = createUserPoolClientRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(createUserPoolClientRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str3 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str3) == null) {
                    defaultRequest.addHeader(str3, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (CreateUserPoolClientRequest createUserPoolClientRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(createUserPoolClientRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), createUserPoolClientRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(CreateUserPoolClientRequest)");
        }
    }
}
