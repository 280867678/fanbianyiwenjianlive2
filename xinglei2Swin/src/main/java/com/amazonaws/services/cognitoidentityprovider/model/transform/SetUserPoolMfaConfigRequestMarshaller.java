package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserPoolMfaConfigRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SmsMfaConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.SoftwareTokenMfaConfigType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class SetUserPoolMfaConfigRequestMarshaller implements Marshaller<Request<SetUserPoolMfaConfigRequest>, SetUserPoolMfaConfigRequest> {
    public Request<SetUserPoolMfaConfigRequest> marshall(SetUserPoolMfaConfigRequest setUserPoolMfaConfigRequest) {
        if (setUserPoolMfaConfigRequest != null) {
            Request<SetUserPoolMfaConfigRequest> defaultRequest = new DefaultRequest(setUserPoolMfaConfigRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.SetUserPoolMfaConfig");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (setUserPoolMfaConfigRequest.getUserPoolId() != null) {
                    String userPoolId = setUserPoolMfaConfigRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (setUserPoolMfaConfigRequest.getSmsMfaConfiguration() != null) {
                    SmsMfaConfigType smsMfaConfiguration = setUserPoolMfaConfigRequest.getSmsMfaConfiguration();
                    jsonWriter.name("SmsMfaConfiguration");
                    SmsMfaConfigTypeJsonMarshaller.getInstance().marshall(smsMfaConfiguration, jsonWriter);
                }
                if (setUserPoolMfaConfigRequest.getSoftwareTokenMfaConfiguration() != null) {
                    SoftwareTokenMfaConfigType softwareTokenMfaConfiguration = setUserPoolMfaConfigRequest.getSoftwareTokenMfaConfiguration();
                    jsonWriter.name("SoftwareTokenMfaConfiguration");
                    SoftwareTokenMfaConfigTypeJsonMarshaller.getInstance().marshall(softwareTokenMfaConfiguration, jsonWriter);
                }
                if (setUserPoolMfaConfigRequest.getMfaConfiguration() != null) {
                    setUserPoolMfaConfigRequest = setUserPoolMfaConfigRequest.getMfaConfiguration();
                    jsonWriter.name("MfaConfiguration");
                    jsonWriter.value(setUserPoolMfaConfigRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                setUserPoolMfaConfigRequest = stringWriter.toString();
                byte[] bytes = setUserPoolMfaConfigRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(setUserPoolMfaConfigRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (SetUserPoolMfaConfigRequest setUserPoolMfaConfigRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(setUserPoolMfaConfigRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), setUserPoolMfaConfigRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(SetUserPoolMfaConfigRequest)");
        }
    }
}
