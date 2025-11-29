package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserPoolType implements Serializable {
    private AccountRecoverySettingType accountRecoverySetting;
    private AdminCreateUserConfigType adminCreateUserConfig;
    private List<String> aliasAttributes;
    private String arn;
    private List<String> autoVerifiedAttributes;
    private Date creationDate;
    private String customDomain;
    private DeviceConfigurationType deviceConfiguration;
    private String domain;
    private EmailConfigurationType emailConfiguration;
    private String emailConfigurationFailure;
    private String emailVerificationMessage;
    private String emailVerificationSubject;
    private Integer estimatedNumberOfUsers;
    private String id;
    private LambdaConfigType lambdaConfig;
    private Date lastModifiedDate;
    private String mfaConfiguration;
    private String name;
    private UserPoolPolicyType policies;
    private List<SchemaAttributeType> schemaAttributes;
    private String smsAuthenticationMessage;
    private SmsConfigurationType smsConfiguration;
    private String smsConfigurationFailure;
    private String smsVerificationMessage;
    private String status;
    private UserPoolAddOnsType userPoolAddOns;
    private Map<String, String> userPoolTags;
    private List<String> usernameAttributes;
    private UsernameConfigurationType usernameConfiguration;
    private VerificationMessageTemplateType verificationMessageTemplate;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public UserPoolType withId(String str) {
        this.id = str;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public UserPoolType withName(String str) {
        this.name = str;
        return this;
    }

    public UserPoolPolicyType getPolicies() {
        return this.policies;
    }

    public void setPolicies(UserPoolPolicyType userPoolPolicyType) {
        this.policies = userPoolPolicyType;
    }

    public UserPoolType withPolicies(UserPoolPolicyType userPoolPolicyType) {
        this.policies = userPoolPolicyType;
        return this;
    }

    public LambdaConfigType getLambdaConfig() {
        return this.lambdaConfig;
    }

    public void setLambdaConfig(LambdaConfigType lambdaConfigType) {
        this.lambdaConfig = lambdaConfigType;
    }

    public UserPoolType withLambdaConfig(LambdaConfigType lambdaConfigType) {
        this.lambdaConfig = lambdaConfigType;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public UserPoolType withStatus(String str) {
        this.status = str;
        return this;
    }

    public void setStatus(StatusType statusType) {
        this.status = statusType.toString();
    }

    public UserPoolType withStatus(StatusType statusType) {
        this.status = statusType.toString();
        return this;
    }

    public Date getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public void setLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
    }

    public UserPoolType withLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
        return this;
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    public void setCreationDate(Date date) {
        this.creationDate = date;
    }

    public UserPoolType withCreationDate(Date date) {
        this.creationDate = date;
        return this;
    }

    public List<SchemaAttributeType> getSchemaAttributes() {
        return this.schemaAttributes;
    }

    public void setSchemaAttributes(Collection<SchemaAttributeType> collection) {
        if (collection == null) {
            this.schemaAttributes = null;
        } else {
            this.schemaAttributes = new ArrayList(collection);
        }
    }

    public UserPoolType withSchemaAttributes(SchemaAttributeType... schemaAttributeTypeArr) {
        if (getSchemaAttributes() == null) {
            this.schemaAttributes = new ArrayList(schemaAttributeTypeArr.length);
        }
        for (Object add : schemaAttributeTypeArr) {
            this.schemaAttributes.add(add);
        }
        return this;
    }

    public UserPoolType withSchemaAttributes(Collection<SchemaAttributeType> collection) {
        setSchemaAttributes(collection);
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

    public UserPoolType withAutoVerifiedAttributes(String... strArr) {
        if (getAutoVerifiedAttributes() == null) {
            this.autoVerifiedAttributes = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.autoVerifiedAttributes.add(add);
        }
        return this;
    }

    public UserPoolType withAutoVerifiedAttributes(Collection<String> collection) {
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

    public UserPoolType withAliasAttributes(String... strArr) {
        if (getAliasAttributes() == null) {
            this.aliasAttributes = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.aliasAttributes.add(add);
        }
        return this;
    }

    public UserPoolType withAliasAttributes(Collection<String> collection) {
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

    public UserPoolType withUsernameAttributes(String... strArr) {
        if (getUsernameAttributes() == null) {
            this.usernameAttributes = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.usernameAttributes.add(add);
        }
        return this;
    }

    public UserPoolType withUsernameAttributes(Collection<String> collection) {
        setUsernameAttributes(collection);
        return this;
    }

    public String getSmsVerificationMessage() {
        return this.smsVerificationMessage;
    }

    public void setSmsVerificationMessage(String str) {
        this.smsVerificationMessage = str;
    }

    public UserPoolType withSmsVerificationMessage(String str) {
        this.smsVerificationMessage = str;
        return this;
    }

    public String getEmailVerificationMessage() {
        return this.emailVerificationMessage;
    }

    public void setEmailVerificationMessage(String str) {
        this.emailVerificationMessage = str;
    }

    public UserPoolType withEmailVerificationMessage(String str) {
        this.emailVerificationMessage = str;
        return this;
    }

    public String getEmailVerificationSubject() {
        return this.emailVerificationSubject;
    }

    public void setEmailVerificationSubject(String str) {
        this.emailVerificationSubject = str;
    }

    public UserPoolType withEmailVerificationSubject(String str) {
        this.emailVerificationSubject = str;
        return this;
    }

    public VerificationMessageTemplateType getVerificationMessageTemplate() {
        return this.verificationMessageTemplate;
    }

    public void setVerificationMessageTemplate(VerificationMessageTemplateType verificationMessageTemplateType) {
        this.verificationMessageTemplate = verificationMessageTemplateType;
    }

    public UserPoolType withVerificationMessageTemplate(VerificationMessageTemplateType verificationMessageTemplateType) {
        this.verificationMessageTemplate = verificationMessageTemplateType;
        return this;
    }

    public String getSmsAuthenticationMessage() {
        return this.smsAuthenticationMessage;
    }

    public void setSmsAuthenticationMessage(String str) {
        this.smsAuthenticationMessage = str;
    }

    public UserPoolType withSmsAuthenticationMessage(String str) {
        this.smsAuthenticationMessage = str;
        return this;
    }

    public String getMfaConfiguration() {
        return this.mfaConfiguration;
    }

    public void setMfaConfiguration(String str) {
        this.mfaConfiguration = str;
    }

    public UserPoolType withMfaConfiguration(String str) {
        this.mfaConfiguration = str;
        return this;
    }

    public void setMfaConfiguration(UserPoolMfaType userPoolMfaType) {
        this.mfaConfiguration = userPoolMfaType.toString();
    }

    public UserPoolType withMfaConfiguration(UserPoolMfaType userPoolMfaType) {
        this.mfaConfiguration = userPoolMfaType.toString();
        return this;
    }

    public DeviceConfigurationType getDeviceConfiguration() {
        return this.deviceConfiguration;
    }

    public void setDeviceConfiguration(DeviceConfigurationType deviceConfigurationType) {
        this.deviceConfiguration = deviceConfigurationType;
    }

    public UserPoolType withDeviceConfiguration(DeviceConfigurationType deviceConfigurationType) {
        this.deviceConfiguration = deviceConfigurationType;
        return this;
    }

    public Integer getEstimatedNumberOfUsers() {
        return this.estimatedNumberOfUsers;
    }

    public void setEstimatedNumberOfUsers(Integer num) {
        this.estimatedNumberOfUsers = num;
    }

    public UserPoolType withEstimatedNumberOfUsers(Integer num) {
        this.estimatedNumberOfUsers = num;
        return this;
    }

    public EmailConfigurationType getEmailConfiguration() {
        return this.emailConfiguration;
    }

    public void setEmailConfiguration(EmailConfigurationType emailConfigurationType) {
        this.emailConfiguration = emailConfigurationType;
    }

    public UserPoolType withEmailConfiguration(EmailConfigurationType emailConfigurationType) {
        this.emailConfiguration = emailConfigurationType;
        return this;
    }

    public SmsConfigurationType getSmsConfiguration() {
        return this.smsConfiguration;
    }

    public void setSmsConfiguration(SmsConfigurationType smsConfigurationType) {
        this.smsConfiguration = smsConfigurationType;
    }

    public UserPoolType withSmsConfiguration(SmsConfigurationType smsConfigurationType) {
        this.smsConfiguration = smsConfigurationType;
        return this;
    }

    public Map<String, String> getUserPoolTags() {
        return this.userPoolTags;
    }

    public void setUserPoolTags(Map<String, String> map) {
        this.userPoolTags = map;
    }

    public UserPoolType withUserPoolTags(Map<String, String> map) {
        this.userPoolTags = map;
        return this;
    }

    public UserPoolType addUserPoolTagsEntry(String str, String str2) {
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

    public UserPoolType clearUserPoolTagsEntries() {
        this.userPoolTags = null;
        return this;
    }

    public String getSmsConfigurationFailure() {
        return this.smsConfigurationFailure;
    }

    public void setSmsConfigurationFailure(String str) {
        this.smsConfigurationFailure = str;
    }

    public UserPoolType withSmsConfigurationFailure(String str) {
        this.smsConfigurationFailure = str;
        return this;
    }

    public String getEmailConfigurationFailure() {
        return this.emailConfigurationFailure;
    }

    public void setEmailConfigurationFailure(String str) {
        this.emailConfigurationFailure = str;
    }

    public UserPoolType withEmailConfigurationFailure(String str) {
        this.emailConfigurationFailure = str;
        return this;
    }

    public String getDomain() {
        return this.domain;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public UserPoolType withDomain(String str) {
        this.domain = str;
        return this;
    }

    public String getCustomDomain() {
        return this.customDomain;
    }

    public void setCustomDomain(String str) {
        this.customDomain = str;
    }

    public UserPoolType withCustomDomain(String str) {
        this.customDomain = str;
        return this;
    }

    public AdminCreateUserConfigType getAdminCreateUserConfig() {
        return this.adminCreateUserConfig;
    }

    public void setAdminCreateUserConfig(AdminCreateUserConfigType adminCreateUserConfigType) {
        this.adminCreateUserConfig = adminCreateUserConfigType;
    }

    public UserPoolType withAdminCreateUserConfig(AdminCreateUserConfigType adminCreateUserConfigType) {
        this.adminCreateUserConfig = adminCreateUserConfigType;
        return this;
    }

    public UserPoolAddOnsType getUserPoolAddOns() {
        return this.userPoolAddOns;
    }

    public void setUserPoolAddOns(UserPoolAddOnsType userPoolAddOnsType) {
        this.userPoolAddOns = userPoolAddOnsType;
    }

    public UserPoolType withUserPoolAddOns(UserPoolAddOnsType userPoolAddOnsType) {
        this.userPoolAddOns = userPoolAddOnsType;
        return this;
    }

    public UsernameConfigurationType getUsernameConfiguration() {
        return this.usernameConfiguration;
    }

    public void setUsernameConfiguration(UsernameConfigurationType usernameConfigurationType) {
        this.usernameConfiguration = usernameConfigurationType;
    }

    public UserPoolType withUsernameConfiguration(UsernameConfigurationType usernameConfigurationType) {
        this.usernameConfiguration = usernameConfigurationType;
        return this;
    }

    public String getArn() {
        return this.arn;
    }

    public void setArn(String str) {
        this.arn = str;
    }

    public UserPoolType withArn(String str) {
        this.arn = str;
        return this;
    }

    public AccountRecoverySettingType getAccountRecoverySetting() {
        return this.accountRecoverySetting;
    }

    public void setAccountRecoverySetting(AccountRecoverySettingType accountRecoverySettingType) {
        this.accountRecoverySetting = accountRecoverySettingType;
    }

    public UserPoolType withAccountRecoverySetting(AccountRecoverySettingType accountRecoverySettingType) {
        this.accountRecoverySetting = accountRecoverySettingType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Id: ");
            stringBuilder2.append(getId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Name: ");
            stringBuilder2.append(getName());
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
        if (getStatus() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Status: ");
            stringBuilder2.append(getStatus());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getLastModifiedDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("LastModifiedDate: ");
            stringBuilder2.append(getLastModifiedDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCreationDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CreationDate: ");
            stringBuilder2.append(getCreationDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSchemaAttributes() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SchemaAttributes: ");
            stringBuilder2.append(getSchemaAttributes());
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
        if (getEstimatedNumberOfUsers() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EstimatedNumberOfUsers: ");
            stringBuilder2.append(getEstimatedNumberOfUsers());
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
        if (getSmsConfigurationFailure() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SmsConfigurationFailure: ");
            stringBuilder2.append(getSmsConfigurationFailure());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEmailConfigurationFailure() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EmailConfigurationFailure: ");
            stringBuilder2.append(getEmailConfigurationFailure());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDomain() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Domain: ");
            stringBuilder2.append(getDomain());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCustomDomain() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CustomDomain: ");
            stringBuilder2.append(getCustomDomain());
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
        if (getArn() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Arn: ");
            stringBuilder2.append(getArn());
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
        int hashCode = ((((((((((((((((getId() == null ? 0 : getId().hashCode()) + 31) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (getPolicies() == null ? 0 : getPolicies().hashCode())) * 31) + (getLambdaConfig() == null ? 0 : getLambdaConfig().hashCode())) * 31) + (getStatus() == null ? 0 : getStatus().hashCode())) * 31) + (getLastModifiedDate() == null ? 0 : getLastModifiedDate().hashCode())) * 31) + (getCreationDate() == null ? 0 : getCreationDate().hashCode())) * 31) + (getSchemaAttributes() == null ? 0 : getSchemaAttributes().hashCode())) * 31;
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
        hashCode = (((((hashCode + i) * 31) + (getMfaConfiguration() == null ? 0 : getMfaConfiguration().hashCode())) * 31) + (getDeviceConfiguration() == null ? 0 : getDeviceConfiguration().hashCode())) * 31;
        if (getEstimatedNumberOfUsers() == null) {
            i = 0;
        } else {
            i = getEstimatedNumberOfUsers().hashCode();
        }
        hashCode = (((((((hashCode + i) * 31) + (getEmailConfiguration() == null ? 0 : getEmailConfiguration().hashCode())) * 31) + (getSmsConfiguration() == null ? 0 : getSmsConfiguration().hashCode())) * 31) + (getUserPoolTags() == null ? 0 : getUserPoolTags().hashCode())) * 31;
        if (getSmsConfigurationFailure() == null) {
            i = 0;
        } else {
            i = getSmsConfigurationFailure().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getEmailConfigurationFailure() == null) {
            i = 0;
        } else {
            i = getEmailConfigurationFailure().hashCode();
        }
        hashCode = (((((((((((((hashCode + i) * 31) + (getDomain() == null ? 0 : getDomain().hashCode())) * 31) + (getCustomDomain() == null ? 0 : getCustomDomain().hashCode())) * 31) + (getAdminCreateUserConfig() == null ? 0 : getAdminCreateUserConfig().hashCode())) * 31) + (getUserPoolAddOns() == null ? 0 : getUserPoolAddOns().hashCode())) * 31) + (getUsernameConfiguration() == null ? 0 : getUsernameConfiguration().hashCode())) * 31) + (getArn() == null ? 0 : getArn().hashCode())) * 31;
        if (getAccountRecoverySetting() != null) {
            i2 = getAccountRecoverySetting().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UserPoolType)) {
            return false;
        }
        UserPoolType userPoolType = (UserPoolType) obj;
        if (((userPoolType.getId() == null ? 1 : 0) ^ (getId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getId() != null && !userPoolType.getId().equals(getId())) {
            return false;
        }
        if (((userPoolType.getName() == null ? 1 : 0) ^ (getName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getName() != null && !userPoolType.getName().equals(getName())) {
            return false;
        }
        if (((userPoolType.getPolicies() == null ? 1 : 0) ^ (getPolicies() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getPolicies() != null && !userPoolType.getPolicies().equals(getPolicies())) {
            return false;
        }
        if (((userPoolType.getLambdaConfig() == null ? 1 : 0) ^ (getLambdaConfig() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getLambdaConfig() != null && !userPoolType.getLambdaConfig().equals(getLambdaConfig())) {
            return false;
        }
        if (((userPoolType.getStatus() == null ? 1 : 0) ^ (getStatus() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getStatus() != null && !userPoolType.getStatus().equals(getStatus())) {
            return false;
        }
        if (((userPoolType.getLastModifiedDate() == null ? 1 : 0) ^ (getLastModifiedDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getLastModifiedDate() != null && !userPoolType.getLastModifiedDate().equals(getLastModifiedDate())) {
            return false;
        }
        if (((userPoolType.getCreationDate() == null ? 1 : 0) ^ (getCreationDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getCreationDate() != null && !userPoolType.getCreationDate().equals(getCreationDate())) {
            return false;
        }
        if (((userPoolType.getSchemaAttributes() == null ? 1 : 0) ^ (getSchemaAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getSchemaAttributes() != null && !userPoolType.getSchemaAttributes().equals(getSchemaAttributes())) {
            return false;
        }
        if (((userPoolType.getAutoVerifiedAttributes() == null ? 1 : 0) ^ (getAutoVerifiedAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getAutoVerifiedAttributes() != null && !userPoolType.getAutoVerifiedAttributes().equals(getAutoVerifiedAttributes())) {
            return false;
        }
        if (((userPoolType.getAliasAttributes() == null ? 1 : 0) ^ (getAliasAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getAliasAttributes() != null && !userPoolType.getAliasAttributes().equals(getAliasAttributes())) {
            return false;
        }
        if (((userPoolType.getUsernameAttributes() == null ? 1 : 0) ^ (getUsernameAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getUsernameAttributes() != null && !userPoolType.getUsernameAttributes().equals(getUsernameAttributes())) {
            return false;
        }
        if (((userPoolType.getSmsVerificationMessage() == null ? 1 : 0) ^ (getSmsVerificationMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getSmsVerificationMessage() != null && !userPoolType.getSmsVerificationMessage().equals(getSmsVerificationMessage())) {
            return false;
        }
        if (((userPoolType.getEmailVerificationMessage() == null ? 1 : 0) ^ (getEmailVerificationMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getEmailVerificationMessage() != null && !userPoolType.getEmailVerificationMessage().equals(getEmailVerificationMessage())) {
            return false;
        }
        if (((userPoolType.getEmailVerificationSubject() == null ? 1 : 0) ^ (getEmailVerificationSubject() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getEmailVerificationSubject() != null && !userPoolType.getEmailVerificationSubject().equals(getEmailVerificationSubject())) {
            return false;
        }
        if (((userPoolType.getVerificationMessageTemplate() == null ? 1 : 0) ^ (getVerificationMessageTemplate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getVerificationMessageTemplate() != null && !userPoolType.getVerificationMessageTemplate().equals(getVerificationMessageTemplate())) {
            return false;
        }
        if (((userPoolType.getSmsAuthenticationMessage() == null ? 1 : 0) ^ (getSmsAuthenticationMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getSmsAuthenticationMessage() != null && !userPoolType.getSmsAuthenticationMessage().equals(getSmsAuthenticationMessage())) {
            return false;
        }
        if (((userPoolType.getMfaConfiguration() == null ? 1 : 0) ^ (getMfaConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getMfaConfiguration() != null && !userPoolType.getMfaConfiguration().equals(getMfaConfiguration())) {
            return false;
        }
        if (((userPoolType.getDeviceConfiguration() == null ? 1 : 0) ^ (getDeviceConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getDeviceConfiguration() != null && !userPoolType.getDeviceConfiguration().equals(getDeviceConfiguration())) {
            return false;
        }
        if (((userPoolType.getEstimatedNumberOfUsers() == null ? 1 : 0) ^ (getEstimatedNumberOfUsers() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getEstimatedNumberOfUsers() != null && !userPoolType.getEstimatedNumberOfUsers().equals(getEstimatedNumberOfUsers())) {
            return false;
        }
        if (((userPoolType.getEmailConfiguration() == null ? 1 : 0) ^ (getEmailConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getEmailConfiguration() != null && !userPoolType.getEmailConfiguration().equals(getEmailConfiguration())) {
            return false;
        }
        if (((userPoolType.getSmsConfiguration() == null ? 1 : 0) ^ (getSmsConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getSmsConfiguration() != null && !userPoolType.getSmsConfiguration().equals(getSmsConfiguration())) {
            return false;
        }
        if (((userPoolType.getUserPoolTags() == null ? 1 : 0) ^ (getUserPoolTags() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getUserPoolTags() != null && !userPoolType.getUserPoolTags().equals(getUserPoolTags())) {
            return false;
        }
        if (((userPoolType.getSmsConfigurationFailure() == null ? 1 : 0) ^ (getSmsConfigurationFailure() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getSmsConfigurationFailure() != null && !userPoolType.getSmsConfigurationFailure().equals(getSmsConfigurationFailure())) {
            return false;
        }
        if (((userPoolType.getEmailConfigurationFailure() == null ? 1 : 0) ^ (getEmailConfigurationFailure() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getEmailConfigurationFailure() != null && !userPoolType.getEmailConfigurationFailure().equals(getEmailConfigurationFailure())) {
            return false;
        }
        if (((userPoolType.getDomain() == null ? 1 : 0) ^ (getDomain() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getDomain() != null && !userPoolType.getDomain().equals(getDomain())) {
            return false;
        }
        if (((userPoolType.getCustomDomain() == null ? 1 : 0) ^ (getCustomDomain() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getCustomDomain() != null && !userPoolType.getCustomDomain().equals(getCustomDomain())) {
            return false;
        }
        if (((userPoolType.getAdminCreateUserConfig() == null ? 1 : 0) ^ (getAdminCreateUserConfig() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getAdminCreateUserConfig() != null && !userPoolType.getAdminCreateUserConfig().equals(getAdminCreateUserConfig())) {
            return false;
        }
        if (((userPoolType.getUserPoolAddOns() == null ? 1 : 0) ^ (getUserPoolAddOns() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getUserPoolAddOns() != null && !userPoolType.getUserPoolAddOns().equals(getUserPoolAddOns())) {
            return false;
        }
        if (((userPoolType.getUsernameConfiguration() == null ? 1 : 0) ^ (getUsernameConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getUsernameConfiguration() != null && !userPoolType.getUsernameConfiguration().equals(getUsernameConfiguration())) {
            return false;
        }
        if (((userPoolType.getArn() == null ? 1 : 0) ^ (getArn() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userPoolType.getArn() != null && !userPoolType.getArn().equals(getArn())) {
            return false;
        }
        if (((userPoolType.getAccountRecoverySetting() == null ? 1 : 0) ^ (getAccountRecoverySetting() == null ? 1 : 0)) != 0) {
            return false;
        }
        return userPoolType.getAccountRecoverySetting() == null || userPoolType.getAccountRecoverySetting().equals(getAccountRecoverySetting()) != null;
    }
}
