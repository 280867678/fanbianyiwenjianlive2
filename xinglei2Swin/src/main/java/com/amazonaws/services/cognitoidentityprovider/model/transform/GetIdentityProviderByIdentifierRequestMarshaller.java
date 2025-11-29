package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.GetIdentityProviderByIdentifierRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class GetIdentityProviderByIdentifierRequestMarshaller implements Marshaller<Request<GetIdentityProviderByIdentifierRequest>, GetIdentityProviderByIdentifierRequest> {
    public Request<GetIdentityProviderByIdentifierRequest> marshall(GetIdentityProviderByIdentifierRequest getIdentityProviderByIdentifierRequest) {
        if (getIdentityProviderByIdentifierRequest != null) {
            Request<GetIdentityProviderByIdentifierRequest> defaultRequest = new DefaultRequest(getIdentityProviderByIdentifierRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.GetIdentityProviderByIdentifier");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (getIdentityProviderByIdentifierRequest.getUserPoolId() != null) {
                    String userPoolId = getIdentityProviderByIdentifierRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (getIdentityProviderByIdentifierRequest.getIdpIdentifier() != null) {
                    getIdentityProviderByIdentifierRequest = getIdentityProviderByIdentifierRequest.getIdpIdentifier();
                    jsonWriter.name("IdpIdentifier");
                    jsonWriter.value(getIdentityProviderByIdentifierRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                getIdentityProviderByIdentifierRequest = stringWriter.toString();
                byte[] bytes = getIdentityProviderByIdentifierRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(getIdentityProviderByIdentifierRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (GetIdentityProviderByIdentifierRequest getIdentityProviderByIdentifierRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(getIdentityProviderByIdentifierRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), getIdentityProviderByIdentifierRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(GetIdentityProviderByIdentifierRequest)");
        }
    }
}
