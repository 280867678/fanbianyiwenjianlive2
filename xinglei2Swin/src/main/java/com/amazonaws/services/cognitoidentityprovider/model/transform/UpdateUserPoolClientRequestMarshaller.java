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
import java.io.Writer;
import java.util.List;

public class UpdateUserPoolClientRequestMarshaller implements Marshaller<Request<UpdateUserPoolClientRequest>, UpdateUserPoolClientRequest> {
    public Request<UpdateUserPoolClientRequest> marshall(UpdateUserPoolClientRequest updateUserPoolClientRequest) {
        if (updateUserPoolClientRequest != null) {
            Request<UpdateUserPoolClientRequest> defaultRequest = new DefaultRequest(updateUserPoolClientRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateUserPoolClient");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                List<String> readAttributes;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (updateUserPoolClientRequest.getUserPoolId() != null) {
                    userPoolId = updateUserPoolClientRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (updateUserPoolClientRequest.getClientId() != null) {
                    userPoolId = updateUserPoolClientRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(userPoolId);
                }
                if (updateUserPoolClientRequest.getClientName() != null) {
                    userPoolId = updateUserPoolClientRequest.getClientName();
                    jsonWriter.name("ClientName");
                    jsonWriter.value(userPoolId);
                }
                if (updateUserPoolClientRequest.getRefreshTokenValidity() != null) {
                    Number refreshTokenValidity = updateUserPoolClientRequest.getRefreshTokenValidity();
                    jsonWriter.name("RefreshTokenValidity");
                    jsonWriter.value(refreshTokenValidity);
                }
                if (updateUserPoolClientRequest.getReadAttributes() != null) {
                    readAttributes = updateUserPoolClientRequest.getReadAttributes();
                    jsonWriter.name("ReadAttributes");
                    jsonWriter.beginArray();
                    for (String str : readAttributes) {
                        if (str != null) {
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateUserPoolClientRequest.getWriteAttributes() != null) {
                    readAttributes = updateUserPoolClientRequest.getWriteAttributes();
                    jsonWriter.name("WriteAttributes");
                    jsonWriter.beginArray();
                    for (String str2 : readAttributes) {
                        if (str2 != null) {
                            jsonWriter.value(str2);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateUserPoolClientRequest.getExplicitAuthFlows() != null) {
                    readAttributes = updateUserPoolClientRequest.getExplicitAuthFlows();
                    jsonWriter.name("ExplicitAuthFlows");
                    jsonWriter.beginArray();
                    for (String str22 : readAttributes) {
                        if (str22 != null) {
                            jsonWriter.value(str22);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateUserPoolClientRequest.getSupportedIdentityProviders() != null) {
                    readAttributes = updateUserPoolClientRequest.getSupportedIdentityProviders();
                    jsonWriter.name("SupportedIdentityProviders");
                    jsonWriter.beginArray();
                    for (String str222 : readAttributes) {
                        if (str222 != null) {
                            jsonWriter.value(str222);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateUserPoolClientRequest.getCallbackURLs() != null) {
                    readAttributes = updateUserPoolClientRequest.getCallbackURLs();
                    jsonWriter.name("CallbackURLs");
                    jsonWriter.beginArray();
                    for (String str2222 : readAttributes) {
                        if (str2222 != null) {
                            jsonWriter.value(str2222);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateUserPoolClientRequest.getLogoutURLs() != null) {
                    readAttributes = updateUserPoolClientRequest.getLogoutURLs();
                    jsonWriter.name("LogoutURLs");
                    jsonWriter.beginArray();
                    for (String str22222 : readAttributes) {
                        if (str22222 != null) {
                            jsonWriter.value(str22222);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateUserPoolClientRequest.getDefaultRedirectURI() != null) {
                    userPoolId = updateUserPoolClientRequest.getDefaultRedirectURI();
                    jsonWriter.name("DefaultRedirectURI");
                    jsonWriter.value(userPoolId);
                }
                if (updateUserPoolClientRequest.getAllowedOAuthFlows() != null) {
                    readAttributes = updateUserPoolClientRequest.getAllowedOAuthFlows();
                    jsonWriter.name("AllowedOAuthFlows");
                    jsonWriter.beginArray();
                    for (String str222222 : readAttributes) {
                        if (str222222 != null) {
                            jsonWriter.value(str222222);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateUserPoolClientRequest.getAllowedOAuthScopes() != null) {
                    readAttributes = updateUserPoolClientRequest.getAllowedOAuthScopes();
                    jsonWriter.name("AllowedOAuthScopes");
                    jsonWriter.beginArray();
                    for (String str2222222 : readAttributes) {
                        if (str2222222 != null) {
                            jsonWriter.value(str2222222);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateUserPoolClientRequest.getAllowedOAuthFlowsUserPoolClient() != null) {
                    Boolean allowedOAuthFlowsUserPoolClient = updateUserPoolClientRequest.getAllowedOAuthFlowsUserPoolClient();
                    jsonWriter.name("AllowedOAuthFlowsUserPoolClient");
                    jsonWriter.value(allowedOAuthFlowsUserPoolClient.booleanValue());
                }
                if (updateUserPoolClientRequest.getAnalyticsConfiguration() != null) {
                    AnalyticsConfigurationType analyticsConfiguration = updateUserPoolClientRequest.getAnalyticsConfiguration();
                    jsonWriter.name("AnalyticsConfiguration");
                    AnalyticsConfigurationTypeJsonMarshaller.getInstance().marshall(analyticsConfiguration, jsonWriter);
                }
                if (updateUserPoolClientRequest.getPreventUserExistenceErrors() != null) {
                    updateUserPoolClientRequest = updateUserPoolClientRequest.getPreventUserExistenceErrors();
                    jsonWriter.name("PreventUserExistenceErrors");
                    jsonWriter.value(updateUserPoolClientRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                updateUserPoolClientRequest = stringWriter.toString();
                byte[] bytes = updateUserPoolClientRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(updateUserPoolClientRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str3 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str3) == null) {
                    defaultRequest.addHeader(str3, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (UpdateUserPoolClientRequest updateUserPoolClientRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(updateUserPoolClientRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), updateUserPoolClientRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateUserPoolClientRequest)");
        }
    }
}
