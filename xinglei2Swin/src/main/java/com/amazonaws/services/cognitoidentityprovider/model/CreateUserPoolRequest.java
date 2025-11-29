package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateUserPoolRequest extends AmazonWebServiceRequest implements Serializable {
    private AccountRecoverySettingType accountRecoverySetting;
    private AdminCreateUserConfigType adminCreateUserConfig;
    private List<String> aliasAttributes;
    private List<String> autoVerifiedAttributes;
    private DeviceConfigurationType deviceConfiguration;
    private EmailConfigurationType emailConfiguration;
    private String emailVerificationMessage;
    private String emailVerificationSubject;
    private LambdaConfigType lambdaConfig;
    private String mfaConfiguration;
    private UserPoolPolicyType policies;
    private String poolName;
    private List<SchemaAttributeType> schema;
    private String smsAuthenticationMessage;
    private SmsConfigurationType smsConfiguration;
    private String smsVerificationMessage;
    private UserPoolAddOnsType userPoolAddOns;
    private Map<String, String> userPoolTags;
    private List<String> usernameAttributes;
    private UsernameConfigurationType usernameConfiguration;
    private VerificationMessageTemplateType verificationMessageTemplate;

    public String getPoolName() {
        return this.poolName;
    }

    public void setPoolName(String str) {
        this.poolName = str;
    }

    public CreateUserPoolRequest withPoolName(String str) {
        this.poolName = str;
        return this;
    }

    public UserPoolPolicyType getPolicies() {
        return this.policies;
    }

    public void setPolicies(UserPoolPolicyType userPoolPolicyType) {
        this.policies = userPoolPolicyType;
    }

    public CreateUserPoolRequest withPolicies(UserPoolPolicyType userPoolPolicyType) {
        this.policies = userPoolPolicyType;
        return this;
    }

    public LambdaConfigType getLambdaConfig() {
        return this.lambdaConfig;
    }

    public void setLambdaConfig(LambdaConfigType lambdaConfigType) {
        this.lambdaConfig = lambdaConfigType;
    }

    public CreateUserPoolRequest withLambdaConfig(LambdaConfigType lambdaConfigType) {
        this.lambdaConfig = lambdaConfigType;
        return this;
    }

    public List<String> getAutoVerifiedAttributes() {
        return this.autoVerifiedAttributes;
    }

    public void setAutoVerifiedAttributes(Collection<String> collection) {
        if (collection == null) {
            this.autoVerifiedAttributes = null;
        } else {
            this.autoVerifiedAttributes = new ArrayList(collection);
        }
    }

    public CreateUserPoolRequest withAutoVerifiedAttributes(String... strArr) {
        if (getAutoVerifiedAttributes() == null) {
            this.autoVerifiedAttributes = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.autoVerifiedAttributes.add(add);
        }
        return this;
    }

    public CreateUserPoolRequest withAutoVerifiedAttributes(Collection<String> collection) {
        setAutoVerifiedAttributes(collection);
        return this;
    }

    public List<String> getAliasAttributes() {
        return this.aliasAttributes;
    }

    public void setAliasAttributes(Collection<String> collection) {
        if (collection == null) {
            this.aliasAttributes = null;
        } else {
            this.aliasAttributes = new ArrayList(collection);
        }
    }

    public CreateUserPoolRequest withAliasAttributes(String... strArr) {
        if (getAliasAttributes() == null) {
            this.aliasAttributes = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.aliasAttributes.add(add);
        }
        return this;
    }

    public CreateUserPoolRequest withAliasAttributes(Collection<String> collection) {
        setAliasAttributes(collection);
        return this;
    }

    public List<String> getUsernameAttributes() {
        return this.usernameAttributes;
    }

    public void setUsernameAttributes(Collection<String> collection) {
        if (collection == null) {
            this.usernameAttributes = null;
        } else {
            this.usernameAttributes = new ArrayList(collection);
        }
    }

    public CreateUserPoolRequest withUsernameAttributes(String... strArr) {
        if (getUsernameAttributes() == null) {
            this.usernameAttributes = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.usernameAttributes.add(add);
        }
        return this;
    }

    public CreateUserPoolRequest withUsernameAttributes(Collection<String> collection) {
        setUsernameAttributes(collection);
        return this;
    }

    public String getSmsVerificationMessage() {
        return this.smsVerificationMessage;
    }

    public void setSmsVerificationMessage(String str) {
        this.smsVerificationMessage = str;
    }

    public CreateUserPoolRequest withSmsVerificationMessage(String str) {
        this.smsVerificationMessage = str;
        return this;
    }

    public String getEmailVerificationMessage() {
        return this.emailVerificationMessage;
    }

    public void setEmailVerificationMessage(String str) {
        this.emailVerificationMessage = str;
    }

    public CreateUserPoolRequest withEmailVerificationMessage(String str) {
        this.emailVerificationMessage = str;
        return this;
    }

    public String getEmailVerificationSubject() {
        return this.emailVerificationSubject;
    }

    public void setEmailVerificationSubject(String str) {
        this.emailVerificationSubject = str;
    }

    public CreateUserPoolRequest withEmailVerificationSubject(String str) {
        this.emailVerificationSubject = str;
        return this;
    }

    public VerificationMessageTemplateType getVerificationMessageTemplate() {
        return this.verificationMessageTemplate;
    }

    public void setVerificationMessageTemplate(VerificationMessageTemplateType verificationMessageTemplateType) {
        this.verificationMessageTemplate = verificationMessageTemplateType;
    }

    public CreateUserPoolRequest withVerificationMessageTemplate(VerificationMessageTemplateType verificationMessageTemplateType) {
        this.verificationMessageTemplate = verificationMessageTemplateType;
        return this;
    }

    public String getSmsAuthenticationMessage() {
        return this.smsAuthenticationMessage;
    }

    public void setSmsAuthenticationMessage(String str) {
        this.smsAuthenticationMessage = str;
    }

    public CreateUserPoolRequest withSmsAuthenticationMessage(String str) {
        this.smsAuthenticationMessage = str;
        return this;
    }

    public String getMfaConfiguration() {
        return this.mfaConfiguration;
    }

    public void setMfaConfiguration(String str) {
        this.mfaConfiguration = str;
    }

    public CreateUserPoolRequest withMfaConfiguration(String str) {
        this.mfaConfiguration = str;
        return this;
    }

    public void setMfaConfiguration(UserPoolMfaType userPoolMfaType) {
        this.mfaConfiguration = userPoolMfaType.toString();
    }

    public CreateUserPoolRequest withMfaConfiguration(UserPoolMfaType userPoolMfaType) {
        this.mfaConfiguration = userPoolMfaType.toString();
        return this;
    }

    public DeviceConfigurationType getDeviceConfiguration() {
        return this.deviceConfiguration;
    }

    public void setDeviceConfiguration(DeviceConfigurationType deviceConfigurationType) {
        this.deviceConfiguration = deviceConfigurationType;
    }

    public CreateUserPoolRequest withDeviceConfiguration(DeviceConfigurationType deviceConfigurationType) {
        this.deviceConfiguration = deviceConfigurationType;
        return this;
    }

    public EmailConfigurationType getEmailConfiguration() {
        return this.emailConfiguration;
    }

    public void setEmailConfiguration(EmailConfigurationType emailConfigurationType) {
        this.emailConfiguration = emailConfigurationType;
    }

    public CreateUserPoolRequest withEmailConfiguration(EmailConfigurationType emailConfigurationType) {
        this.emailConfiguration = emailConfigurationType;
        return this;
    }

    public SmsConfigurationType getSmsConfiguration() {
        return this.smsConfiguration;
    }

    public void setSmsConfiguration(SmsConfigurationType smsConfigurationType) {
        this.smsConfiguration = smsConfigurationType;
    }

    public CreateUserPoolRequest withSmsConfiguration(SmsConfigurationType smsConfigurationType) {
        this.smsConfiguration = smsConfigurationType;
        return this;
    }

    public Map<String, String> getUserPoolTags() {
        return this.userPoolTags;
    }

    public void setUserPoolTags(Map<String, String> map) {
        this.userPoolTags = map;
    }

    public CreateUserPoolRequest withUserPoolTags(Map<String, String> map) {
        this.userPoolTags = map;
        return this;
    }

    public CreateUserPoolRequest addUserPoolTagsEntry(String str, String str2) {
        if (this.userPoolTags == null) {
            this.userPoolTags = new HashMap();
        }
        if (this.userPoolTags.containsKey(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Duplicated keys (");
            stringBuilder.append(str.toString());
            stringBuilder.append(") are provided.");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.userPoolTags.put(str, str2);
        return this;
    }

    public CreateUserPoolRequest clearUserPoolTagsEntries() {
        this.userPoolTags = null;
        return this;
    }

    public AdminCreateUserConfigType getAdminCreateUserConfig() {
        return this.adminCreateUserConfig;
    }

    public void setAdminCreateUserConfig(AdminCreateUserConfigType adminCreateUserConfigType) {
        this.adminCreateUserConfig = adminCreateUserConfigType;
    }

    public CreateUserPoolRequest withAdminCreateUserConfig(AdminCreateUserConfigType adminCreateUserConfigType) {
        this.adminCreateUserConfig = adminCreateUserConfigType;
        return this;
    }

    public List<SchemaAttributeType> getSchema() {
        return this.schema;
    }

    public void setSchema(Collection<SchemaAttributeType> collection) {
        if (collection == null) {
            this.schema = null;
        } else {
            this.schema = new ArrayList(collection);
        }
    }

    public CreateUserPoolRequest withSchema(SchemaAttributeType... schemaAttributeTypeArr) {
        if (getSchema() == null) {
            this.schema = new ArrayList(schemaAttributeTypeArr.length);
        }
        for (Object add : schemaAttributeTypeArr) {
            this.schema.add(add);
        }
        return this;
    }

    public CreateUserPoolRequest withSchema(Collection<SchemaAttributeType> collection) {
        setSchema(collection);
        return this;
    }

    public UserPoolAddOnsType getUserPoolAddOns() {
        return this.userPoolAddOns;
    }

    public void setUserPoolAddOns(UserPoolAddOnsType userPoolAddOnsType) {
        this.userPoolAddOns = userPoolAddOnsType;
    }

    public CreateUserPoolRequest withUserPoolAddOns(UserPoolAddOnsType userPoolAddOnsType) {
        this.userPoolAddOns = userPoolAddOnsType;
        return this;
    }

    public UsernameConfigurationType getUsernameConfiguration() {
        return this.usernameConfiguration;
    }

    public void setUsernameConfiguration(UsernameConfigurationType usernameConfigurationType) {
        this.usernameConfiguration = usernameConfigurationType;
    }

    public CreateUserPoolRequest withUsernameConfiguration(UsernameConfigurationType usernameConfigurationType) {
        this.usernameConfiguration = usernameConfigurationType;
        return this;
    }

    public AccountRecoverySettingType getAccountRecoverySetting() {
        return this.accountRecoverySetting;
    }

    public void setAccountRecoverySetting(AccountRecoverySettingType accountRecoverySettingType) {
        this.accountRecoverySetting = accountRecoverySettingType;
    }

    public CreateUserPoolRequest withAccountRecoverySetting(AccountRecoverySettingType accountRecoverySettingType) {
        this.accountRecoverySetting = accountRecoverySettingType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getPoolName() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PoolName: ");
            stringBuilder2.append(getPoolName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getPolicies() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Policies: ");
            stringBuilder2.append(getPolicies());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getLambdaConfig() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("LambdaConfig: ");
            stringBuilder2.append(getLambdaConfig());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAutoVerifiedAttributes() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AutoVerifiedAttributes: ");
            stringBuilder2.append(getAutoVerifiedAttributes());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAliasAttributes() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AliasAttributes: ");
            stringBuilder2.append(getAliasAttributes());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUsernameAttributes() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UsernameAttributes: ");
            stringBuilder2.append(getUsernameAttributes());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSmsVerificationMessage() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SmsVerificationMessage: ");
            stringBuilder2.append(getSmsVerificationMessage());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEmailVerificationMessage() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EmailVerificationMessage: ");
            stringBuilder2.append(getEmailVerificationMessage());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEmailVerificationSubject() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EmailVerificationSubject: ");
            stringBuilder2.append(getEmailVerificationSubject());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getVerificationMessageTemplate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("VerificationMessageTemplate: ");
            stringBuilder2.append(getVerificationMessageTemplate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSmsAuthenticationMessage() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SmsAuthenticationMessage: ");
            stringBuilder2.append(getSmsAuthenticationMessage());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getMfaConfiguration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MfaConfiguration: ");
            stringBuilder2.append(getMfaConfiguration());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceConfiguration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceConfiguration: ");
            stringBuilder2.append(getDeviceConfiguration());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEmailConfiguration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EmailConfiguration: ");
            stringBuilder2.append(getEmailConfiguration());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSmsConfiguration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SmsConfiguration: ");
            stringBuilder2.append(getSmsConfiguration());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUserPoolTags() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserPoolTags: ");
            stringBuilder2.append(getUserPoolTags());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAdminCreateUserConfig() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AdminCreateUserConfig: ");
            stringBuilder2.append(getAdminCreateUserConfig());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSchema() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Schema: ");
            stringBuilder2.append(getSchema());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUserPoolAddOns() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserPoolAddOns: ");
            stringBuilder2.append(getUserPoolAddOns());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUsernameConfiguration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UsernameConfiguration: ");
            stringBuilder2.append(getUsernameConfiguration());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAccountRecoverySetting() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AccountRecoverySetting: ");
            stringBuilder2.append(getAccountRecoverySetting());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        int hashCode = ((((((getPoolName() == null ? 0 : getPoolName().hashCode()) + 31) * 31) + (getPolicies() == null ? 0 : getPolicies().hashCode())) * 31) + (getLambdaConfig() == null ? 0 : getLambdaConfig().hashCode())) * 31;
        if (getAutoVerifiedAttributes() == null) {
            i = 0;
        } else {
            i = getAutoVerifiedAttributes().hashCode();
        }
        hashCode = (((((hashCode + i) * 31) + (getAliasAttributes() == null ? 0 : getAliasAttributes().hashCode())) * 31) + (getUsernameAttributes() == null ? 0 : getUsernameAttributes().hashCode())) * 31;
        if (getSmsVerificationMessage() == null) {
            i = 0;
        } else {
            i = getSmsVerificationMessage().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getEmailVerificationMessage() == null) {
            i = 0;
        } else {
            i = getEmailVerificationMessage().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getEmailVerificationSubject() == null) {
            i = 0;
        } else {
            i = getEmailVerificationSubject().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getVerificationMessageTemplate() == null) {
            i = 0;
        } else {
            i = getVerificationMessageTemplate().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getSmsAuthenticationMessage() == null) {
            i = 0;
        } else {
            i = getSmsAuthenticationMessage().hashCode();
        }
        hashCode = (((((((((((((((((((hashCode + i) * 31) + (getMfaConfiguration() == null ? 0 : getMfaConfiguration().hashCode())) * 31) + (getDeviceConfiguration() == null ? 0 : getDeviceConfiguration().hashCode())) * 31) + (getEmailConfiguration() == null ? 0 : getEmailConfiguration().hashCode())) * 31) + (getSmsConfiguration() == null ? 0 : getSmsConfiguration().hashCode())) * 31) + (getUserPoolTags() == null ? 0 : getUserPoolTags().hashCode())) * 31) + (getAdminCreateUserConfig() == null ? 0 : getAdminCreateUserConfig().hashCode())) * 31) + (getSchema() == null ? 0 : getSchema().hashCode())) * 31) + (getUserPoolAddOns() == null ? 0 : getUserPoolAddOns().hashCode())) * 31) + (getUsernameConfiguration() == null ? 0 : getUsernameConfiguration().hashCode())) * 31;
        if (getAccountRecoverySetting() != null) {
            i2 = getAccountRecoverySetting().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CreateUserPoolRequest)) {
            return false;
        }
        CreateUserPoolRequest createUserPoolRequest = (CreateUserPoolRequest) obj;
        if (((createUserPoolRequest.getPoolName() == null ? 1 : 0) ^ (getPoolName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getPoolName() != null && !createUserPoolRequest.getPoolName().equals(getPoolName())) {
            return false;
        }
        if (((createUserPoolRequest.getPolicies() == null ? 1 : 0) ^ (getPolicies() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getPolicies() != null && !createUserPoolRequest.getPolicies().equals(getPolicies())) {
            return false;
        }
        if (((createUserPoolRequest.getLambdaConfig() == null ? 1 : 0) ^ (getLambdaConfig() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getLambdaConfig() != null && !createUserPoolRequest.getLambdaConfig().equals(getLambdaConfig())) {
            return false;
        }
        if (((createUserPoolRequest.getAutoVerifiedAttributes() == null ? 1 : 0) ^ (getAutoVerifiedAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getAutoVerifiedAttributes() != null && !createUserPoolRequest.getAutoVerifiedAttributes().equals(getAutoVerifiedAttributes())) {
            return false;
        }
        if (((createUserPoolRequest.getAliasAttributes() == null ? 1 : 0) ^ (getAliasAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getAliasAttributes() != null && !createUserPoolRequest.getAliasAttributes().equals(getAliasAttributes())) {
            return false;
        }
        if (((createUserPoolRequest.getUsernameAttributes() == null ? 1 : 0) ^ (getUsernameAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getUsernameAttributes() != null && !createUserPoolRequest.getUsernameAttributes().equals(getUsernameAttributes())) {
            return false;
        }
        if (((createUserPoolRequest.getSmsVerificationMessage() == null ? 1 : 0) ^ (getSmsVerificationMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getSmsVerificationMessage() != null && !createUserPoolRequest.getSmsVerificationMessage().equals(getSmsVerificationMessage())) {
            return false;
        }
        if (((createUserPoolRequest.getEmailVerificationMessage() == null ? 1 : 0) ^ (getEmailVerificationMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getEmailVerificationMessage() != null && !createUserPoolRequest.getEmailVerificationMessage().equals(getEmailVerificationMessage())) {
            return false;
        }
        if (((createUserPoolRequest.getEmailVerificationSubject() == null ? 1 : 0) ^ (getEmailVerificationSubject() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getEmailVerificationSubject() != null && !createUserPoolRequest.getEmailVerificationSubject().equals(getEmailVerificationSubject())) {
            return false;
        }
        if (((createUserPoolRequest.getVerificationMessageTemplate() == null ? 1 : 0) ^ (getVerificationMessageTemplate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getVerificationMessageTemplate() != null && !createUserPoolRequest.getVerificationMessageTemplate().equals(getVerificationMessageTemplate())) {
            return false;
        }
        if (((createUserPoolRequest.getSmsAuthenticationMessage() == null ? 1 : 0) ^ (getSmsAuthenticationMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getSmsAuthenticationMessage() != null && !createUserPoolRequest.getSmsAuthenticationMessage().equals(getSmsAuthenticationMessage())) {
            return false;
        }
        if (((createUserPoolRequest.getMfaConfiguration() == null ? 1 : 0) ^ (getMfaConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getMfaConfiguration() != null && !createUserPoolRequest.getMfaConfiguration().equals(getMfaConfiguration())) {
            return false;
        }
        if (((createUserPoolRequest.getDeviceConfiguration() == null ? 1 : 0) ^ (getDeviceConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getDeviceConfiguration() != null && !createUserPoolRequest.getDeviceConfiguration().equals(getDeviceConfiguration())) {
            return false;
        }
        if (((createUserPoolRequest.getEmailConfiguration() == null ? 1 : 0) ^ (getEmailConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getEmailConfiguration() != null && !createUserPoolRequest.getEmailConfiguration().equals(getEmailConfiguration())) {
            return false;
        }
        if (((createUserPoolRequest.getSmsConfiguration() == null ? 1 : 0) ^ (getSmsConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getSmsConfiguration() != null && !createUserPoolRequest.getSmsConfiguration().equals(getSmsConfiguration())) {
            return false;
        }
        if (((createUserPoolRequest.getUserPoolTags() == null ? 1 : 0) ^ (getUserPoolTags() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getUserPoolTags() != null && !createUserPoolRequest.getUserPoolTags().equals(getUserPoolTags())) {
            return false;
        }
        if (((createUserPoolRequest.getAdminCreateUserConfig() == null ? 1 : 0) ^ (getAdminCreateUserConfig() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getAdminCreateUserConfig() != null && !createUserPoolRequest.getAdminCreateUserConfig().equals(getAdminCreateUserConfig())) {
            return false;
        }
        if (((createUserPoolRequest.getSchema() == null ? 1 : 0) ^ (getSchema() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getSchema() != null && !createUserPoolRequest.getSchema().equals(getSchema())) {
            return false;
        }
        if (((createUserPoolRequest.getUserPoolAddOns() == null ? 1 : 0) ^ (getUserPoolAddOns() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getUserPoolAddOns() != null && !createUserPoolRequest.getUserPoolAddOns().equals(getUserPoolAddOns())) {
            return false;
        }
        if (((createUserPoolRequest.getUsernameConfiguration() == null ? 1 : 0) ^ (getUsernameConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolRequest.getUsernameConfiguration() != null && !createUserPoolRequest.getUsernameConfiguration().equals(getUsernameConfiguration())) {
            return false;
        }
        if (((createUserPoolRequest.getAccountRecoverySetting() == null ? 1 : 0) ^ (getAccountRecoverySetting() == null ? 1 : 0)) != 0) {
            return false;
        }
        return createUserPoolRequest.getAccountRecoverySetting() == null || createUserPoolRequest.getAccountRecoverySetting().equals(getAccountRecoverySetting()) != null;
    }
}
