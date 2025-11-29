package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AccountRecoverySettingType;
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
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class CreateUserPoolRequestMarshaller implements Marshaller<Request<CreateUserPoolRequest>, CreateUserPoolRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<CreateUserPoolRequest> mo62079a(CreateUserPoolRequest createUserPoolRequest) {
        if (createUserPoolRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(createUserPoolRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.CreateUserPool");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (createUserPoolRequest.getPoolName() != null) {
                    String poolName = createUserPoolRequest.getPoolName();
                    a.mo61786a("PoolName");
                    a.mo61781b(poolName);
                }
                if (createUserPoolRequest.getPolicies() != null) {
                    UserPoolPolicyType policies = createUserPoolRequest.getPolicies();
                    a.mo61786a("Policies");
                    UserPoolPolicyTypeJsonMarshaller.m63833a().m63832a(policies, a);
                }
                if (createUserPoolRequest.getLambdaConfig() != null) {
                    LambdaConfigType lambdaConfig = createUserPoolRequest.getLambdaConfig();
                    a.mo61786a("LambdaConfig");
                    LambdaConfigTypeJsonMarshaller.m64042a().m64041a(lambdaConfig, a);
                }
                if (createUserPoolRequest.getAutoVerifiedAttributes() != null) {
                    List<String> autoVerifiedAttributes = createUserPoolRequest.getAutoVerifiedAttributes();
                    a.mo61786a("AutoVerifiedAttributes");
                    a.mo61790a();
                    for (String str : autoVerifiedAttributes) {
                        if (str != null) {
                            a.mo61781b(str);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolRequest.getAliasAttributes() != null) {
                    List<String> aliasAttributes = createUserPoolRequest.getAliasAttributes();
                    a.mo61786a("AliasAttributes");
                    a.mo61790a();
                    for (String str2 : aliasAttributes) {
                        if (str2 != null) {
                            a.mo61781b(str2);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolRequest.getUsernameAttributes() != null) {
                    List<String> usernameAttributes = createUserPoolRequest.getUsernameAttributes();
                    a.mo61786a("UsernameAttributes");
                    a.mo61790a();
                    for (String str3 : usernameAttributes) {
                        if (str3 != null) {
                            a.mo61781b(str3);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolRequest.getSmsVerificationMessage() != null) {
                    String smsVerificationMessage = createUserPoolRequest.getSmsVerificationMessage();
                    a.mo61786a("SmsVerificationMessage");
                    a.mo61781b(smsVerificationMessage);
                }
                if (createUserPoolRequest.getEmailVerificationMessage() != null) {
                    String emailVerificationMessage = createUserPoolRequest.getEmailVerificationMessage();
                    a.mo61786a("EmailVerificationMessage");
                    a.mo61781b(emailVerificationMessage);
                }
                if (createUserPoolRequest.getEmailVerificationSubject() != null) {
                    String emailVerificationSubject = createUserPoolRequest.getEmailVerificationSubject();
                    a.mo61786a("EmailVerificationSubject");
                    a.mo61781b(emailVerificationSubject);
                }
                if (createUserPoolRequest.getVerificationMessageTemplate() != null) {
                    VerificationMessageTemplateType verificationMessageTemplate = createUserPoolRequest.getVerificationMessageTemplate();
                    a.mo61786a("VerificationMessageTemplate");
                    VerificationMessageTemplateTypeJsonMarshaller.m63817a().m63816a(verificationMessageTemplate, a);
                }
                if (createUserPoolRequest.getSmsAuthenticationMessage() != null) {
                    String smsAuthenticationMessage = createUserPoolRequest.getSmsAuthenticationMessage();
                    a.mo61786a("SmsAuthenticationMessage");
                    a.mo61781b(smsAuthenticationMessage);
                }
                if (createUserPoolRequest.getMfaConfiguration() != null) {
                    String mfaConfiguration = createUserPoolRequest.getMfaConfiguration();
                    a.mo61786a("MfaConfiguration");
                    a.mo61781b(mfaConfiguration);
                }
                if (createUserPoolRequest.getDeviceConfiguration() != null) {
                    DeviceConfigurationType deviceConfiguration = createUserPoolRequest.getDeviceConfiguration();
                    a.mo61786a("DeviceConfiguration");
                    DeviceConfigurationTypeJsonMarshaller.m64123a().m64122a(deviceConfiguration, a);
                }
                if (createUserPoolRequest.getEmailConfiguration() != null) {
                    EmailConfigurationType emailConfiguration = createUserPoolRequest.getEmailConfiguration();
                    a.mo61786a("EmailConfiguration");
                    EmailConfigurationTypeJsonMarshaller.m64107a().m64106a(emailConfiguration, a);
                }
                if (createUserPoolRequest.getSmsConfiguration() != null) {
                    SmsConfigurationType smsConfiguration = createUserPoolRequest.getSmsConfiguration();
                    a.mo61786a("SmsConfiguration");
                    SmsConfigurationTypeJsonMarshaller.m63920a().m63919a(smsConfiguration, a);
                }
                if (createUserPoolRequest.getUserPoolTags() != null) {
                    Map<String, String> userPoolTags = createUserPoolRequest.getUserPoolTags();
                    a.mo61786a("UserPoolTags");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry : userPoolTags.entrySet()) {
                        String value = entry.getValue();
                        if (value != null) {
                            a.mo61786a(entry.getKey());
                            a.mo61781b(value);
                        }
                    }
                    a.mo61779d();
                }
                if (createUserPoolRequest.getAdminCreateUserConfig() != null) {
                    AdminCreateUserConfigType adminCreateUserConfig = createUserPoolRequest.getAdminCreateUserConfig();
                    a.mo61786a("AdminCreateUserConfig");
                    AdminCreateUserConfigTypeJsonMarshaller.m64306a().m64305a(adminCreateUserConfig, a);
                }
                if (createUserPoolRequest.getSchema() != null) {
                    List<SchemaAttributeType> schema = createUserPoolRequest.getSchema();
                    a.mo61786a("Schema");
                    a.mo61790a();
                    for (SchemaAttributeType schemaAttributeType : schema) {
                        if (schemaAttributeType != null) {
                            SchemaAttributeTypeJsonMarshaller.m63942a().m63941a(schemaAttributeType, a);
                        }
                    }
                    a.mo61782b();
                }
                if (createUserPoolRequest.getUserPoolAddOns() != null) {
                    UserPoolAddOnsType userPoolAddOns = createUserPoolRequest.getUserPoolAddOns();
                    a.mo61786a("UserPoolAddOns");
                    UserPoolAddOnsTypeJsonMarshaller.m63849a().m63848a(userPoolAddOns, a);
                }
                if (createUserPoolRequest.getUsernameConfiguration() != null) {
                    UsernameConfigurationType usernameConfiguration = createUserPoolRequest.getUsernameConfiguration();
                    a.mo61786a("UsernameConfiguration");
                    UsernameConfigurationTypeJsonMarshaller.m63821a().m63820a(usernameConfiguration, a);
                }
                if (createUserPoolRequest.getAccountRecoverySetting() != null) {
                    AccountRecoverySettingType accountRecoverySetting = createUserPoolRequest.getAccountRecoverySetting();
                    a.mo61786a("AccountRecoverySetting");
                    AccountRecoverySettingTypeJsonMarshaller.m64329a().m64328a(accountRecoverySetting, a);
                }
                a.mo61779d();
                a.mo61776g();
                String stringWriter2 = stringWriter.toString();
                byte[] bytes = stringWriter2.getBytes(StringUtils.f9201a);
                defaultRequest.mo66332a(new StringInputStream(stringWriter2));
                defaultRequest.mo66330a("Content-Length", Integer.toString(bytes.length));
                if (!defaultRequest.mo66326b().containsKey("Content-Type")) {
                    defaultRequest.mo66330a("Content-Type", "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (Throwable th) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + th.getMessage(), th);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(CreateUserPoolRequest)");
        }
    }
}
