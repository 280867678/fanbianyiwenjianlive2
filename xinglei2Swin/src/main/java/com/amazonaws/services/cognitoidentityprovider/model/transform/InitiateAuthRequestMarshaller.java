package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.InitiateAuthRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map;
import java.util.Map.Entry;

public class InitiateAuthRequestMarshaller implements Marshaller<Request<InitiateAuthRequest>, InitiateAuthRequest> {
    public Request<InitiateAuthRequest> marshall(InitiateAuthRequest initiateAuthRequest) {
        if (initiateAuthRequest != null) {
            Request<InitiateAuthRequest> defaultRequest = new DefaultRequest(initiateAuthRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.InitiateAuth");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String authFlow;
                Map authParameters;
                String str;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (initiateAuthRequest.getAuthFlow() != null) {
                    authFlow = initiateAuthRequest.getAuthFlow();
                    jsonWriter.name("AuthFlow");
                    jsonWriter.value(authFlow);
                }
                if (initiateAuthRequest.getAuthParameters() != null) {
                    authParameters = initiateAuthRequest.getAuthParameters();
                    jsonWriter.name("AuthParameters");
                    jsonWriter.beginObject();
                    for (Entry entry : authParameters.entrySet()) {
                        str = (String) entry.getValue();
                        if (str != null) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endObject();
                }
                if (initiateAuthRequest.getClientMetadata() != null) {
                    authParameters = initiateAuthRequest.getClientMetadata();
                    jsonWriter.name("ClientMetadata");
                    jsonWriter.beginObject();
                    for (Entry entry2 : authParameters.entrySet()) {
                        str = (String) entry2.getValue();
                        if (str != null) {
                            jsonWriter.name((String) entry2.getKey());
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endObject();
                }
                if (initiateAuthRequest.getClientId() != null) {
                    authFlow = initiateAuthRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(authFlow);
                }
                if (initiateAuthRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = initiateAuthRequest.getAnalyticsMetadata();
                    jsonWriter.name("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.getInstance().marshall(analyticsMetadata, jsonWriter);
                }
                if (initiateAuthRequest.getUserContextData() != null) {
                    initiateAuthRequest = initiateAuthRequest.getUserContextData();
                    jsonWriter.name("UserContextData");
                    UserContextDataTypeJsonMarshaller.getInstance().marshall(initiateAuthRequest, jsonWriter);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                initiateAuthRequest = stringWriter.toString();
                byte[] bytes = initiateAuthRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(initiateAuthRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (InitiateAuthRequest initiateAuthRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(initiateAuthRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), initiateAuthRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(InitiateAuthRequest)");
        }
    }
}
