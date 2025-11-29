package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AccountRecoverySettingType;
import com.amazonaws.services.cognitoidentityprovider.model.AdminCreateUserConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.DeviceConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.EmailConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.LambdaConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.SchemaAttributeType;
import com.amazonaws.services.cognitoidentityprovider.model.SmsConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolAddOnsType;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolPolicyType;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolType;
import com.amazonaws.services.cognitoidentityprovider.model.UsernameConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.VerificationMessageTemplateType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
class UserPoolTypeJsonMarshaller {

    /* renamed from: a */
    private static UserPoolTypeJsonMarshaller f8115a;

    UserPoolTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63828a(UserPoolType userPoolType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (userPoolType.getId() != null) {
            String id = userPoolType.getId();
            awsJsonWriter.mo61786a("Id");
            awsJsonWriter.mo61781b(id);
        }
        if (userPoolType.getName() != null) {
            String name = userPoolType.getName();
            awsJsonWriter.mo61786a("Name");
            awsJsonWriter.mo61781b(name);
        }
        if (userPoolType.getPolicies() != null) {
            UserPoolPolicyType policies = userPoolType.getPolicies();
            awsJsonWriter.mo61786a("Policies");
            UserPoolPolicyTypeJsonMarshaller.m63833a().m63832a(policies, awsJsonWriter);
        }
        if (userPoolType.getLambdaConfig() != null) {
            LambdaConfigType lambdaConfig = userPoolType.getLambdaConfig();
            awsJsonWriter.mo61786a("LambdaConfig");
            LambdaConfigTypeJsonMarshaller.m64042a().m64041a(lambdaConfig, awsJsonWriter);
        }
        if (userPoolType.getStatus() != null) {
            String status = userPoolType.getStatus();
            awsJsonWriter.mo61786a("Status");
            awsJsonWriter.mo61781b(status);
        }
        if (userPoolType.getLastModifiedDate() != null) {
            Date lastModifiedDate = userPoolType.getLastModifiedDate();
            awsJsonWriter.mo61786a("LastModifiedDate");
            awsJsonWriter.mo61784a(lastModifiedDate);
        }
        if (userPoolType.getCreationDate() != null) {
            Date creationDate = userPoolType.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        if (userPoolType.getSchemaAttributes() != null) {
            List<SchemaAttributeType> schemaAttributes = userPoolType.getSchemaAttributes();
            awsJsonWriter.mo61786a("SchemaAttributes");
            awsJsonWriter.mo61790a();
            for (SchemaAttributeType schemaAttributeType : schemaAttributes) {
                if (schemaAttributeType != null) {
                    SchemaAttributeTypeJsonMarshaller.m63942a().m63941a(schemaAttributeType, awsJsonWriter);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolType.getAutoVerifiedAttributes() != null) {
            List<String> autoVerifiedAttributes = userPoolType.getAutoVerifiedAttributes();
            awsJsonWriter.mo61786a("AutoVerifiedAttributes");
            awsJsonWriter.mo61790a();
            for (String str : autoVerifiedAttributes) {
                if (str != null) {
                    awsJsonWriter.mo61781b(str);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolType.getAliasAttributes() != null) {
            List<String> aliasAttributes = userPoolType.getAliasAttributes();
            awsJsonWriter.mo61786a("AliasAttributes");
            awsJsonWriter.mo61790a();
            for (String str2 : aliasAttributes) {
                if (str2 != null) {
                    awsJsonWriter.mo61781b(str2);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolType.getUsernameAttributes() != null) {
            List<String> usernameAttributes = userPoolType.getUsernameAttributes();
            awsJsonWriter.mo61786a("UsernameAttributes");
            awsJsonWriter.mo61790a();
            for (String str3 : usernameAttributes) {
                if (str3 != null) {
                    awsJsonWriter.mo61781b(str3);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userPoolType.getSmsVerificationMessage() != null) {
            String smsVerificationMessage = userPoolType.getSmsVerificationMessage();
            awsJsonWriter.mo61786a("SmsVerificationMessage");
            awsJsonWriter.mo61781b(smsVerificationMessage);
        }
        if (userPoolType.getEmailVerificationMessage() != null) {
            String emailVerificationMessage = userPoolType.getEmailVerificationMessage();
            awsJsonWriter.mo61786a("EmailVerificationMessage");
            awsJsonWriter.mo61781b(emailVerificationMessage);
        }
        if (userPoolType.getEmailVerificationSubject() != null) {
            String emailVerificationSubject = userPoolType.getEmailVerificationSubject();
            awsJsonWriter.mo61786a("EmailVerificationSubject");
            awsJsonWriter.mo61781b(emailVerificationSubject);
        }
        if (userPoolType.getVerificationMessageTemplate() != null) {
            VerificationMessageTemplateType verificationMessageTemplate = userPoolType.getVerificationMessageTemplate();
            awsJsonWriter.mo61786a("VerificationMessageTemplate");
            VerificationMessageTemplateTypeJsonMarshaller.m63817a().m63816a(verificationMessageTemplate, awsJsonWriter);
        }
        if (userPoolType.getSmsAuthenticationMessage() != null) {
            String smsAuthenticationMessage = userPoolType.getSmsAuthenticationMessage();
            awsJsonWriter.mo61786a("SmsAuthenticationMessage");
            awsJsonWriter.mo61781b(smsAuthenticationMessage);
        }
        if (userPoolType.getMfaConfiguration() != null) {
            String mfaConfiguration = userPoolType.getMfaConfiguration();
            awsJsonWriter.mo61786a("MfaConfiguration");
            awsJsonWriter.mo61781b(mfaConfiguration);
        }
        if (userPoolType.getDeviceConfiguration() != null) {
            DeviceConfigurationType deviceConfiguration = userPoolType.getDeviceConfiguration();
            awsJsonWriter.mo61786a("DeviceConfiguration");
            DeviceConfigurationTypeJsonMarshaller.m64123a().m64122a(deviceConfiguration, awsJsonWriter);
        }
        if (userPoolType.getEstimatedNumberOfUsers() != null) {
            Integer estimatedNumberOfUsers = userPoolType.getEstimatedNumberOfUsers();
            awsJsonWriter.mo61786a("EstimatedNumberOfUsers");
            awsJsonWriter.mo61787a(estimatedNumberOfUsers);
        }
        if (userPoolType.getEmailConfiguration() != null) {
            EmailConfigurationType emailConfiguration = userPoolType.getEmailConfiguration();
            awsJsonWriter.mo61786a("EmailConfiguration");
            EmailConfigurationTypeJsonMarshaller.m64107a().m64106a(emailConfiguration, awsJsonWriter);
        }
        if (userPoolType.getSmsConfiguration() != null) {
            SmsConfigurationType smsConfiguration = userPoolType.getSmsConfiguration();
            awsJsonWriter.mo61786a("SmsConfiguration");
            SmsConfigurationTypeJsonMarshaller.m63920a().m63919a(smsConfiguration, awsJsonWriter);
        }
        if (userPoolType.getUserPoolTags() != null) {
            Map<String, String> userPoolTags = userPoolType.getUserPoolTags();
            awsJsonWriter.mo61786a("UserPoolTags");
            awsJsonWriter.mo61780c();
            for (Map.Entry<String, String> entry : userPoolTags.entrySet()) {
                String value = entry.getValue();
                if (value != null) {
                    awsJsonWriter.mo61786a(entry.getKey());
                    awsJsonWriter.mo61781b(value);
                }
            }
            awsJsonWriter.mo61779d();
        }
        if (userPoolType.getSmsConfigurationFailure() != null) {
            String smsConfigurationFailure = userPoolType.getSmsConfigurationFailure();
            awsJsonWriter.mo61786a("SmsConfigurationFailure");
            awsJsonWriter.mo61781b(smsConfigurationFailure);
        }
        if (userPoolType.getEmailConfigurationFailure() != null) {
            String emailConfigurationFailure = userPoolType.getEmailConfigurationFailure();
            awsJsonWriter.mo61786a("EmailConfigurationFailure");
            awsJsonWriter.mo61781b(emailConfigurationFailure);
        }
        if (userPoolType.getDomain() != null) {
            String domain = userPoolType.getDomain();
            awsJsonWriter.mo61786a("Domain");
            awsJsonWriter.mo61781b(domain);
        }
        if (userPoolType.getCustomDomain() != null) {
            String customDomain = userPoolType.getCustomDomain();
            awsJsonWriter.mo61786a("CustomDomain");
            awsJsonWriter.mo61781b(customDomain);
        }
        if (userPoolType.getAdminCreateUserConfig() != null) {
            AdminCreateUserConfigType adminCreateUserConfig = userPoolType.getAdminCreateUserConfig();
            awsJsonWriter.mo61786a("AdminCreateUserConfig");
            AdminCreateUserConfigTypeJsonMarshaller.m64306a().m64305a(adminCreateUserConfig, awsJsonWriter);
        }
        if (userPoolType.getUserPoolAddOns() != null) {
            UserPoolAddOnsType userPoolAddOns = userPoolType.getUserPoolAddOns();
            awsJsonWriter.mo61786a("UserPoolAddOns");
            UserPoolAddOnsTypeJsonMarshaller.m63849a().m63848a(userPoolAddOns, awsJsonWriter);
        }
        if (userPoolType.getUsernameConfiguration() != null) {
            UsernameConfigurationType usernameConfiguration = userPoolType.getUsernameConfiguration();
            awsJsonWriter.mo61786a("UsernameConfiguration");
            UsernameConfigurationTypeJsonMarshaller.m63821a().m63820a(usernameConfiguration, awsJsonWriter);
        }
        if (userPoolType.getArn() != null) {
            String arn = userPoolType.getArn();
            awsJsonWriter.mo61786a("Arn");
            awsJsonWriter.mo61781b(arn);
        }
        if (userPoolType.getAccountRecoverySetting() != null) {
            AccountRecoverySettingType accountRecoverySetting = userPoolType.getAccountRecoverySetting();
            awsJsonWriter.mo61786a("AccountRecoverySetting");
            AccountRecoverySettingTypeJsonMarshaller.m64329a().m64328a(accountRecoverySetting, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UserPoolTypeJsonMarshaller m63829a() {
        if (f8115a == null) {
            f8115a = new UserPoolTypeJsonMarshaller();
        }
        return f8115a;
    }
}
