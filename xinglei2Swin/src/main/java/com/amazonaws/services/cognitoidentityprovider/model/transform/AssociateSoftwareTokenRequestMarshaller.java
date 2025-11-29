package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AssociateSoftwareTokenRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AssociateSoftwareTokenRequestMarshaller implements Marshaller<Request<AssociateSoftwareTokenRequest>, AssociateSoftwareTokenRequest> {
    public Request<AssociateSoftwareTokenRequest> marshall(AssociateSoftwareTokenRequest associateSoftwareTokenRequest) {
        if (associateSoftwareTokenRequest != null) {
            Request<AssociateSoftwareTokenRequest> defaultRequest = new DefaultRequest(associateSoftwareTokenRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AssociateSoftwareToken");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (associateSoftwareTokenRequest.getAccessToken() != null) {
                    String accessToken = associateSoftwareTokenRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(accessToken);
                }
                if (associateSoftwareTokenRequest.getSession() != null) {
                    associateSoftwareTokenRequest = associateSoftwareTokenRequest.getSession();
                    jsonWriter.name("Session");
                    jsonWriter.value(associateSoftwareTokenRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                associateSoftwareTokenRequest = stringWriter.toString();
                byte[] bytes = associateSoftwareTokenRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(associateSoftwareTokenRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AssociateSoftwareTokenRequest associateSoftwareTokenRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(associateSoftwareTokenRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), associateSoftwareTokenRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AssociateSoftwareTokenRequest)");
        }
    }
}
