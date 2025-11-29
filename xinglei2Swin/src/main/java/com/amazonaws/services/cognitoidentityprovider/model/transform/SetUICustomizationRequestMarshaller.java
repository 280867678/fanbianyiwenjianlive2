package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.SetUICustomizationRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class SetUICustomizationRequestMarshaller implements Marshaller<Request<SetUICustomizationRequest>, SetUICustomizationRequest> {
    public Request<SetUICustomizationRequest> marshall(SetUICustomizationRequest setUICustomizationRequest) {
        if (setUICustomizationRequest != null) {
            Request<SetUICustomizationRequest> defaultRequest = new DefaultRequest(setUICustomizationRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.SetUICustomization");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (setUICustomizationRequest.getUserPoolId() != null) {
                    userPoolId = setUICustomizationRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (setUICustomizationRequest.getClientId() != null) {
                    userPoolId = setUICustomizationRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(userPoolId);
                }
                if (setUICustomizationRequest.getCSS() != null) {
                    userPoolId = setUICustomizationRequest.getCSS();
                    jsonWriter.name("CSS");
                    jsonWriter.value(userPoolId);
                }
                if (setUICustomizationRequest.getImageFile() != null) {
                    setUICustomizationRequest = setUICustomizationRequest.getImageFile();
                    jsonWriter.name("ImageFile");
                    jsonWriter.value(setUICustomizationRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                setUICustomizationRequest = stringWriter.toString();
                byte[] bytes = setUICustomizationRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(setUICustomizationRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (SetUICustomizationRequest setUICustomizationRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(setUICustomizationRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), setUICustomizationRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(SetUICustomizationRequest)");
        }
    }
}
