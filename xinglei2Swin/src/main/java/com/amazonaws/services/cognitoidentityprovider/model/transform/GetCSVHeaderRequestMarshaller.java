package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.GetCSVHeaderRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class GetCSVHeaderRequestMarshaller implements Marshaller<Request<GetCSVHeaderRequest>, GetCSVHeaderRequest> {
    public Request<GetCSVHeaderRequest> marshall(GetCSVHeaderRequest getCSVHeaderRequest) {
        if (getCSVHeaderRequest != null) {
            Request<GetCSVHeaderRequest> defaultRequest = new DefaultRequest(getCSVHeaderRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.GetCSVHeader");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (getCSVHeaderRequest.getUserPoolId() != null) {
                    getCSVHeaderRequest = getCSVHeaderRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(getCSVHeaderRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                getCSVHeaderRequest = stringWriter.toString();
                byte[] bytes = getCSVHeaderRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(getCSVHeaderRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (GetCSVHeaderRequest getCSVHeaderRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(getCSVHeaderRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), getCSVHeaderRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(GetCSVHeaderRequest)");
        }
    }
}
