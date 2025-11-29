package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.auth.policy.internal.JsonDocumentFields;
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
import java.util.Map.Entry;

class UserPoolTypeJsonMarshaller {
    private static UserPoolTypeJsonMarshaller instance;

    UserPoolTypeJsonMarshaller() {
    }

    public void marshall(UserPoolType userPoolType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (userPoolType.getId() != null) {
            String id = userPoolType.getId();
            awsJsonWriter.name(JsonDocumentFields.POLICY_ID);
            awsJsonWriter.value(id);
        }
        if (userPoolType.getName() != null) {
            id = userPoolType.getName();
            awsJsonWriter.name("Name");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getPolicies() != null) {
            UserPoolPolicyType policies = userPoolType.getPolicies();
            awsJsonWriter.name("Policies");
            UserPoolPolicyTypeJsonMarshaller.getInstance().marshall(policies, awsJsonWriter);
        }
        if (userPoolType.getLambdaConfig() != null) {
            LambdaConfigType lambdaConfig = userPoolType.getLambdaConfig();
            awsJsonWriter.name("LambdaConfig");
            LambdaConfigTypeJsonMarshaller.getInstance().marshall(lambdaConfig, awsJsonWriter);
        }
        if (userPoolType.getStatus() != null) {
            id = userPoolType.getStatus();
            awsJsonWriter.name("Status");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getLastModifiedDate() != null) {
            Date lastModifiedDate = userPoolType.getLastModifiedDate();
            awsJsonWriter.name("LastModifiedDate");
            awsJsonWriter.value(lastModifiedDate);
        }
        if (userPoolType.getCreationDate() != null) {
            lastModifiedDate = userPoolType.getCreationDate();
            awsJsonWriter.name("CreationDate");
            awsJsonWriter.value(lastModifiedDate);
        }
        if (userPoolType.getSchemaAttributes() != null) {
            List<SchemaAttributeType> schemaAttributes = userPoolType.getSchemaAttributes();
            awsJsonWriter.name("SchemaAttributes");
            awsJsonWriter.beginArray();
            for (SchemaAttributeType schemaAttributeType : schemaAttributes) {
                if (schemaAttributeType != null) {
                    SchemaAttributeTypeJsonMarshaller.getInstance().marshall(schemaAttributeType, awsJsonWriter);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolType.getAutoVerifiedAttributes() != null) {
            List<String> autoVerifiedAttributes = userPoolType.getAutoVerifiedAttributes();
            awsJsonWriter.name("AutoVerifiedAttributes");
            awsJsonWriter.beginArray();
            for (String str : autoVerifiedAttributes) {
                if (str != null) {
                    awsJsonWriter.value(str);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolType.getAliasAttributes() != null) {
            autoVerifiedAttributes = userPoolType.getAliasAttributes();
            awsJsonWriter.name("AliasAttributes");
            awsJsonWriter.beginArray();
            for (String str2 : autoVerifiedAttributes) {
                if (str2 != null) {
                    awsJsonWriter.value(str2);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolType.getUsernameAttributes() != null) {
            autoVerifiedAttributes = userPoolType.getUsernameAttributes();
            awsJsonWriter.name("UsernameAttributes");
            awsJsonWriter.beginArray();
            for (String str22 : autoVerifiedAttributes) {
                if (str22 != null) {
                    awsJsonWriter.value(str22);
                }
            }
            awsJsonWriter.endArray();
        }
        if (userPoolType.getSmsVerificationMessage() != null) {
            id = userPoolType.getSmsVerificationMessage();
            awsJsonWriter.name("SmsVerificationMessage");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getEmailVerificationMessage() != null) {
            id = userPoolType.getEmailVerificationMessage();
            awsJsonWriter.name("EmailVerificationMessage");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getEmailVerificationSubject() != null) {
            id = userPoolType.getEmailVerificationSubject();
            awsJsonWriter.name("EmailVerificationSubject");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getVerificationMessageTemplate() != null) {
            VerificationMessageTemplateType verificationMessageTemplate = userPoolType.getVerificationMessageTemplate();
            awsJsonWriter.name("VerificationMessageTemplate");
            VerificationMessageTemplateTypeJsonMarshaller.getInstance().marshall(verificationMessageTemplate, awsJsonWriter);
        }
        if (userPoolType.getSmsAuthenticationMessage() != null) {
            id = userPoolType.getSmsAuthenticationMessage();
            awsJsonWriter.name("SmsAuthenticationMessage");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getMfaConfiguration() != null) {
            id = userPoolType.getMfaConfiguration();
            awsJsonWriter.name("MfaConfiguration");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getDeviceConfiguration() != null) {
            DeviceConfigurationType deviceConfiguration = userPoolType.getDeviceConfiguration();
            awsJsonWriter.name("DeviceConfiguration");
            DeviceConfigurationTypeJsonMarshaller.getInstance().marshall(deviceConfiguration, awsJsonWriter);
        }
        if (userPoolType.getEstimatedNumberOfUsers() != null) {
            Number estimatedNumberOfUsers = userPoolType.getEstimatedNumberOfUsers();
            awsJsonWriter.name("EstimatedNumberOfUsers");
            awsJsonWriter.value(estimatedNumberOfUsers);
        }
        if (userPoolType.getEmailConfiguration() != null) {
            EmailConfigurationType emailConfiguration = userPoolType.getEmailConfiguration();
            awsJsonWriter.name("EmailConfiguration");
            EmailConfigurationTypeJsonMarshaller.getInstance().marshall(emailConfiguration, awsJsonWriter);
        }
        if (userPoolType.getSmsConfiguration() != null) {
            SmsConfigurationType smsConfiguration = userPoolType.getSmsConfiguration();
            awsJsonWriter.name("SmsConfiguration");
            SmsConfigurationTypeJsonMarshaller.getInstance().marshall(smsConfiguration, awsJsonWriter);
        }
        if (userPoolType.getUserPoolTags() != null) {
            Map userPoolTags = userPoolType.getUserPoolTags();
            awsJsonWriter.name("UserPoolTags");
            awsJsonWriter.beginObject();
            for (Entry entry : userPoolTags.entrySet()) {
                String str3 = (String) entry.getValue();
                if (str3 != null) {
                    awsJsonWriter.name((String) entry.getKey());
                    awsJsonWriter.value(str3);
                }
            }
            awsJsonWriter.endObject();
        }
        if (userPoolType.getSmsConfigurationFailure() != null) {
            id = userPoolType.getSmsConfigurationFailure();
            awsJsonWriter.name("SmsConfigurationFailure");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getEmailConfigurationFailure() != null) {
            id = userPoolType.getEmailConfigurationFailure();
            awsJsonWriter.name("EmailConfigurationFailure");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getDomain() != null) {
            id = userPoolType.getDomain();
            awsJsonWriter.name("Domain");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getCustomDomain() != null) {
            id = userPoolType.getCustomDomain();
            awsJsonWriter.name("CustomDomain");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getAdminCreateUserConfig() != null) {
            AdminCreateUserConfigType adminCreateUserConfig = userPoolType.getAdminCreateUserConfig();
            awsJsonWriter.name("AdminCreateUserConfig");
            AdminCreateUserConfigTypeJsonMarshaller.getInstance().marshall(adminCreateUserConfig, awsJsonWriter);
        }
        if (userPoolType.getUserPoolAddOns() != null) {
            UserPoolAddOnsType userPoolAddOns = userPoolType.getUserPoolAddOns();
            awsJsonWriter.name("UserPoolAddOns");
            UserPoolAddOnsTypeJsonMarshaller.getInstance().marshall(userPoolAddOns, awsJsonWriter);
        }
        if (userPoolType.getUsernameConfiguration() != null) {
            UsernameConfigurationType usernameConfiguration = userPoolType.getUsernameConfiguration();
            awsJsonWriter.name("UsernameConfiguration");
            UsernameConfigurationTypeJsonMarshaller.getInstance().marshall(usernameConfiguration, awsJsonWriter);
        }
        if (userPoolType.getArn() != null) {
            id = userPoolType.getArn();
            awsJsonWriter.name("Arn");
            awsJsonWriter.value(id);
        }
        if (userPoolType.getAccountRecoverySetting() != null) {
            userPoolType = userPoolType.getAccountRecoverySetting();
            awsJsonWriter.name("AccountRecoverySetting");
            AccountRecoverySettingTypeJsonMarshaller.getInstance().marshall(userPoolType, awsJsonWriter);
        }
        awsJsonWriter.endObject();
    }

    public static UserPoolTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new UserPoolTypeJsonMarshaller();
        }
        return instance;
    }
}
