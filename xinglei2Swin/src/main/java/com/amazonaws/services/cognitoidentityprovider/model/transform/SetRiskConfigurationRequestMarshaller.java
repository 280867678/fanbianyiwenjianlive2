package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AccountTakeoverRiskConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.CompromisedCredentialsRiskConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.SetRiskConfigurationRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class SetRiskConfigurationRequestMarshaller implements Marshaller<Request<SetRiskConfigurationRequest>, SetRiskConfigurationRequest> {
    public Request<SetRiskConfigurationRequest> marshall(SetRiskConfigurationRequest setRiskConfigurationRequest) {
        if (setRiskConfigurationRequest != null) {
            Request<SetRiskConfigurationRequest> defaultRequest = new DefaultRequest(setRiskConfigurationRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.SetRiskConfiguration");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (setRiskConfigurationRequest.getUserPoolId() != null) {
                    userPoolId = setRiskConfigurationRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (setRiskConfigurationRequest.getClientId() != null) {
                    userPoolId = setRiskConfigurationRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(userPoolId);
                }
                if (setRiskConfigurationRequest.getCompromisedCredentialsRiskConfiguration() != null) {
                    CompromisedCredentialsRiskConfigurationType compromisedCredentialsRiskConfiguration = setRiskConfigurationRequest.getCompromisedCredentialsRiskConfiguration();
                    jsonWriter.name("CompromisedCredentialsRiskConfiguration");
                    CompromisedCredentialsRiskConfigurationTypeJsonMarshaller.getInstance().marshall(compromisedCredentialsRiskConfiguration, jsonWriter);
                }
                if (setRiskConfigurationRequest.getAccountTakeoverRiskConfiguration() != null) {
                    AccountTakeoverRiskConfigurationType accountTakeoverRiskConfiguration = setRiskConfigurationRequest.getAccountTakeoverRiskConfiguration();
                    jsonWriter.name("AccountTakeoverRiskConfiguration");
                    AccountTakeoverRiskConfigurationTypeJsonMarshaller.getInstance().marshall(accountTakeoverRiskConfiguration, jsonWriter);
                }
                if (setRiskConfigurationRequest.getRiskExceptionConfiguration() != null) {
                    setRiskConfigurationRequest = setRiskConfigurationRequest.getRiskExceptionConfiguration();
                    jsonWriter.name("RiskExceptionConfiguration");
                    RiskExceptionConfigurationTypeJsonMarshaller.getInstance().marshall(setRiskConfigurationRequest, jsonWriter);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                setRiskConfigurationRequest = stringWriter.toString();
                byte[] bytes = setRiskConfigurationRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(setRiskConfigurationRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (SetRiskConfigurationRequest setRiskConfigurationRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(setRiskConfigurationRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), setRiskConfigurationRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(SetRiskConfigurationRequest)");
        }
    }
}
