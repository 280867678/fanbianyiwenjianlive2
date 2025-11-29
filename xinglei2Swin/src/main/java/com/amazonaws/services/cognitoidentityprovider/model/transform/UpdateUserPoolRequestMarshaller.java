package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminCreateUserConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.DeviceConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.EmailConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.LambdaConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.SmsConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolAddOnsType;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolPolicyType;
import com.amazonaws.services.cognitoidentityprovider.model.VerificationMessageTemplateType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class UpdateUserPoolRequestMarshaller implements Marshaller<Request<UpdateUserPoolRequest>, UpdateUserPoolRequest> {
    public Request<UpdateUserPoolRequest> marshall(UpdateUserPoolRequest updateUserPoolRequest) {
        if (updateUserPoolRequest != null) {
            Request<UpdateUserPoolRequest> defaultRequest = new DefaultRequest(updateUserPoolRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateUserPool");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (updateUserPoolRequest.getUserPoolId() != null) {
                    userPoolId = updateUserPoolRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (updateUserPoolRequest.getPolicies() != null) {
                    UserPoolPolicyType policies = updateUserPoolRequest.getPolicies();
                    jsonWriter.name("Policies");
                    UserPoolPolicyTypeJsonMarshaller.getInstance().marshall(policies, jsonWriter);
                }
                if (updateUserPoolRequest.getLambdaConfig() != null) {
                    LambdaConfigType lambdaConfig = updateUserPoolRequest.getLambdaConfig();
                    jsonWriter.name("LambdaConfig");
                    LambdaConfigTypeJsonMarshaller.getInstance().marshall(lambdaConfig, jsonWriter);
                }
                if (updateUserPoolRequest.getAutoVerifiedAttributes() != null) {
                    List<String> autoVerifiedAttributes = updateUserPoolRequest.getAutoVerifiedAttributes();
                    jsonWriter.name("AutoVerifiedAttributes");
                    jsonWriter.beginArray();
                    for (String str : autoVerifiedAttributes) {
                        if (str != null) {
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateUserPoolRequest.getSmsVerificationMessage() != null) {
                    userPoolId = updateUserPoolRequest.getSmsVerificationMessage();
                    jsonWriter.name("SmsVerificationMessage");
                    jsonWriter.value(userPoolId);
                }
                if (updateUserPoolRequest.getEmailVerificationMessage() != null) {
                    userPoolId = updateUserPoolRequest.getEmailVerificationMessage();
                    jsonWriter.name("EmailVerificationMessage");
                    jsonWriter.value(userPoolId);
                }
                if (updateUserPoolRequest.getEmailVerificationSubject() != null) {
                    userPoolId = updateUserPoolRequest.getEmailVerificationSubject();
                    jsonWriter.name("EmailVerificationSubject");
                    jsonWriter.value(userPoolId);
                }
                if (updateUserPoolRequest.getVerificationMessageTemplate() != null) {
                    VerificationMessageTemplateType verificationMessageTemplate = updateUserPoolRequest.getVerificationMessageTemplate();
                    jsonWriter.name("VerificationMessageTemplate");
                    VerificationMessageTemplateTypeJsonMarshaller.getInstance().marshall(verificationMessageTemplate, jsonWriter);
                }
                if (updateUserPoolRequest.getSmsAuthenticationMessage() != null) {
                    userPoolId = updateUserPoolRequest.getSmsAuthenticationMessage();
                    jsonWriter.name("SmsAuthenticationMessage");
                    jsonWriter.value(userPoolId);
                }
                if (updateUserPoolRequest.getMfaConfiguration() != null) {
                    userPoolId = updateUserPoolRequest.getMfaConfiguration();
                    jsonWriter.name("MfaConfiguration");
                    jsonWriter.value(userPoolId);
                }
                if (updateUserPoolRequest.getDeviceConfiguration() != null) {
                    DeviceConfigurationType deviceConfiguration = updateUserPoolRequest.getDeviceConfiguration();
                    jsonWriter.name("DeviceConfiguration");
                    DeviceConfigurationTypeJsonMarshaller.getInstance().marshall(deviceConfiguration, jsonWriter);
                }
                if (updateUserPoolRequest.getEmailConfiguration() != null) {
                    EmailConfigurationType emailConfiguration = updateUserPoolRequest.getEmailConfiguration();
                    jsonWriter.name("EmailConfiguration");
                    EmailConfigurationTypeJsonMarshaller.getInstance().marshall(emailConfiguration, jsonWriter);
                }
                if (updateUserPoolRequest.getSmsConfiguration() != null) {
                    SmsConfigurationType smsConfiguration = updateUserPoolRequest.getSmsConfiguration();
                    jsonWriter.name("SmsConfiguration");
                    SmsConfigurationTypeJsonMarshaller.getInstance().marshall(smsConfiguration, jsonWriter);
                }
                if (updateUserPoolRequest.getUserPoolTags() != null) {
                    Map userPoolTags = updateUserPoolRequest.getUserPoolTags();
                    jsonWriter.name("UserPoolTags");
                    jsonWriter.beginObject();
                    for (Entry entry : userPoolTags.entrySet()) {
                        String str2 = (String) entry.getValue();
                        if (str2 != null) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value(str2);
                        }
                    }
                    jsonWriter.endObject();
                }
                if (updateUserPoolRequest.getAdminCreateUserConfig() != null) {
                    AdminCreateUserConfigType adminCreateUserConfig = updateUserPoolRequest.getAdminCreateUserConfig();
                    jsonWriter.name("AdminCreateUserConfig");
                    AdminCreateUserConfigTypeJsonMarshaller.getInstance().marshall(adminCreateUserConfig, jsonWriter);
                }
                if (updateUserPoolRequest.getUserPoolAddOns() != null) {
                    UserPoolAddOnsType userPoolAddOns = updateUserPoolRequest.getUserPoolAddOns();
                    jsonWriter.name("UserPoolAddOns");
                    UserPoolAddOnsTypeJsonMarshaller.getInstance().marshall(userPoolAddOns, jsonWriter);
                }
                if (updateUserPoolRequest.getAccountRecoverySetting() != null) {
                    updateUserPoolRequest = updateUserPoolRequest.getAccountRecoverySetting();
                    jsonWriter.name("AccountRecoverySetting");
                    AccountRecoverySettingTypeJsonMarshaller.getInstance().marshall(updateUserPoolRequest, jsonWriter);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                updateUserPoolRequest = stringWriter.toString();
                byte[] bytes = updateUserPoolRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(updateUserPoolRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str3 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str3) == null) {
                    defaultRequest.addHeader(str3, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (UpdateUserPoolRequest updateUserPoolRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(updateUserPoolRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), updateUserPoolRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateUserPoolRequest)");
        }
    }
}
