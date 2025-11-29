package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminCreateUserConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeviceConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.EmailConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.LambdaConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.SchemaAttributeType;
import com.amazonaws.services.cognitoidentityprovider.model.SmsConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolAddOnsType;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolPolicyType;
import com.amazonaws.services.cognitoidentityprovider.model.UsernameConfigurationType;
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

public class CreateUserPoolRequestMarshaller implements Marshaller<Request<CreateUserPoolRequest>, CreateUserPoolRequest> {
    public Request<CreateUserPoolRequest> marshall(CreateUserPoolRequest createUserPoolRequest) {
        if (createUserPoolRequest != null) {
            Request<CreateUserPoolRequest> defaultRequest = new DefaultRequest(createUserPoolRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.CreateUserPool");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String poolName;
                List<String> autoVerifiedAttributes;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (createUserPoolRequest.getPoolName() != null) {
                    poolName = createUserPoolRequest.getPoolName();
                    jsonWriter.name("PoolName");
                    jsonWriter.value(poolName);
                }
                if (createUserPoolRequest.getPolicies() != null) {
                    UserPoolPolicyType policies = createUserPoolRequest.getPolicies();
                    jsonWriter.name("Policies");
                    UserPoolPolicyTypeJsonMarshaller.getInstance().marshall(policies, jsonWriter);
                }
                if (createUserPoolRequest.getLambdaConfig() != null) {
                    LambdaConfigType lambdaConfig = createUserPoolRequest.getLambdaConfig();
                    jsonWriter.name("LambdaConfig");
                    LambdaConfigTypeJsonMarshaller.getInstance().marshall(lambdaConfig, jsonWriter);
                }
                if (createUserPoolRequest.getAutoVerifiedAttributes() != null) {
                    autoVerifiedAttributes = createUserPoolRequest.getAutoVerifiedAttributes();
                    jsonWriter.name("AutoVerifiedAttributes");
                    jsonWriter.beginArray();
                    for (String str : autoVerifiedAttributes) {
                        if (str != null) {
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolRequest.getAliasAttributes() != null) {
                    autoVerifiedAttributes = createUserPoolRequest.getAliasAttributes();
                    jsonWriter.name("AliasAttributes");
                    jsonWriter.beginArray();
                    for (String str2 : autoVerifiedAttributes) {
                        if (str2 != null) {
                            jsonWriter.value(str2);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolRequest.getUsernameAttributes() != null) {
                    autoVerifiedAttributes = createUserPoolRequest.getUsernameAttributes();
                    jsonWriter.name("UsernameAttributes");
                    jsonWriter.beginArray();
                    for (String str22 : autoVerifiedAttributes) {
                        if (str22 != null) {
                            jsonWriter.value(str22);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolRequest.getSmsVerificationMessage() != null) {
                    poolName = createUserPoolRequest.getSmsVerificationMessage();
                    jsonWriter.name("SmsVerificationMessage");
                    jsonWriter.value(poolName);
                }
                if (createUserPoolRequest.getEmailVerificationMessage() != null) {
                    poolName = createUserPoolRequest.getEmailVerificationMessage();
                    jsonWriter.name("EmailVerificationMessage");
                    jsonWriter.value(poolName);
                }
                if (createUserPoolRequest.getEmailVerificationSubject() != null) {
                    poolName = createUserPoolRequest.getEmailVerificationSubject();
                    jsonWriter.name("EmailVerificationSubject");
                    jsonWriter.value(poolName);
                }
                if (createUserPoolRequest.getVerificationMessageTemplate() != null) {
                    VerificationMessageTemplateType verificationMessageTemplate = createUserPoolRequest.getVerificationMessageTemplate();
                    jsonWriter.name("VerificationMessageTemplate");
                    VerificationMessageTemplateTypeJsonMarshaller.getInstance().marshall(verificationMessageTemplate, jsonWriter);
                }
                if (createUserPoolRequest.getSmsAuthenticationMessage() != null) {
                    poolName = createUserPoolRequest.getSmsAuthenticationMessage();
                    jsonWriter.name("SmsAuthenticationMessage");
                    jsonWriter.value(poolName);
                }
                if (createUserPoolRequest.getMfaConfiguration() != null) {
                    poolName = createUserPoolRequest.getMfaConfiguration();
                    jsonWriter.name("MfaConfiguration");
                    jsonWriter.value(poolName);
                }
                if (createUserPoolRequest.getDeviceConfiguration() != null) {
                    DeviceConfigurationType deviceConfiguration = createUserPoolRequest.getDeviceConfiguration();
                    jsonWriter.name("DeviceConfiguration");
                    DeviceConfigurationTypeJsonMarshaller.getInstance().marshall(deviceConfiguration, jsonWriter);
                }
                if (createUserPoolRequest.getEmailConfiguration() != null) {
                    EmailConfigurationType emailConfiguration = createUserPoolRequest.getEmailConfiguration();
                    jsonWriter.name("EmailConfiguration");
                    EmailConfigurationTypeJsonMarshaller.getInstance().marshall(emailConfiguration, jsonWriter);
                }
                if (createUserPoolRequest.getSmsConfiguration() != null) {
                    SmsConfigurationType smsConfiguration = createUserPoolRequest.getSmsConfiguration();
                    jsonWriter.name("SmsConfiguration");
                    SmsConfigurationTypeJsonMarshaller.getInstance().marshall(smsConfiguration, jsonWriter);
                }
                if (createUserPoolRequest.getUserPoolTags() != null) {
                    Map userPoolTags = createUserPoolRequest.getUserPoolTags();
                    jsonWriter.name("UserPoolTags");
                    jsonWriter.beginObject();
                    for (Entry entry : userPoolTags.entrySet()) {
                        String str3 = (String) entry.getValue();
                        if (str3 != null) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value(str3);
                        }
                    }
                    jsonWriter.endObject();
                }
                if (createUserPoolRequest.getAdminCreateUserConfig() != null) {
                    AdminCreateUserConfigType adminCreateUserConfig = createUserPoolRequest.getAdminCreateUserConfig();
                    jsonWriter.name("AdminCreateUserConfig");
                    AdminCreateUserConfigTypeJsonMarshaller.getInstance().marshall(adminCreateUserConfig, jsonWriter);
                }
                if (createUserPoolRequest.getSchema() != null) {
                    List<SchemaAttributeType> schema = createUserPoolRequest.getSchema();
                    jsonWriter.name("Schema");
                    jsonWriter.beginArray();
                    for (SchemaAttributeType schemaAttributeType : schema) {
                        if (schemaAttributeType != null) {
                            SchemaAttributeTypeJsonMarshaller.getInstance().marshall(schemaAttributeType, jsonWriter);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createUserPoolRequest.getUserPoolAddOns() != null) {
                    UserPoolAddOnsType userPoolAddOns = createUserPoolRequest.getUserPoolAddOns();
                    jsonWriter.name("UserPoolAddOns");
                    UserPoolAddOnsTypeJsonMarshaller.getInstance().marshall(userPoolAddOns, jsonWriter);
                }
                if (createUserPoolRequest.getUsernameConfiguration() != null) {
                    UsernameConfigurationType usernameConfiguration = createUserPoolRequest.getUsernameConfiguration();
                    jsonWriter.name("UsernameConfiguration");
                    UsernameConfigurationTypeJsonMarshaller.getInstance().marshall(usernameConfiguration, jsonWriter);
                }
                if (createUserPoolRequest.getAccountRecoverySetting() != null) {
                    createUserPoolRequest = createUserPoolRequest.getAccountRecoverySetting();
                    jsonWriter.name("AccountRecoverySetting");
                    AccountRecoverySettingTypeJsonMarshaller.getInstance().marshall(createUserPoolRequest, jsonWriter);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                createUserPoolRequest = stringWriter.toString();
                byte[] bytes = createUserPoolRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(createUserPoolRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str4 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str4) == null) {
                    defaultRequest.addHeader(str4, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (CreateUserPoolRequest createUserPoolRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(createUserPoolRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), createUserPoolRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(CreateUserPoolRequest)");
        }
    }
}
