package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UpdateUserPoolRequest extends AmazonWebServiceRequest implements Serializable {
    private AccountRecoverySettingType accountRecoverySetting;
    private AdminCreateUserConfigType adminCreateUserConfig;
    private List<String> autoVerifiedAttributes;
    private DeviceConfigurationType deviceConfiguration;
    private EmailConfigurationType emailConfiguration;
    private String emailVerificationMessage;
    private String emailVerificationSubject;
    private LambdaConfigType lambdaConfig;
    private String mfaConfiguration;
    private UserPoolPolicyType policies;
    private String smsAuthenticationMessage;
    private SmsConfigurationType smsConfiguration;
    private String smsVerificationMessage;
    private UserPoolAddOnsType userPoolAddOns;
    private String userPoolId;
    private Map<String, String> userPoolTags;
    private VerificationMessageTemplateType verificationMessageTemplate;

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public UpdateUserPoolRequest withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }

    public UserPoolPolicyType getPolicies() {
        return this.policies;
    }

    public void setPolicies(UserPoolPolicyType userPoolPolicyType) {
        this.policies = userPoolPolicyType;
    }

    public UpdateUserPoolRequest withPolicies(UserPoolPolicyType userPoolPolicyType) {
        this.policies = userPoolPolicyType;
        return this;
    }

    public LambdaConfigType getLambdaConfig() {
        return this.lambdaConfig;
    }

    public void setLambdaConfig(LambdaConfigType lambdaConfigType) {
        this.lambdaConfig = lambdaConfigType;
    }

    public UpdateUserPoolRequest withLambdaConfig(LambdaConfigType lambdaConfigType) {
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

    public UpdateUserPoolRequest withAutoVerifiedAttributes(String... strArr) {
        if (getAutoVerifiedAttributes() == null) {
            this.autoVerifiedAttributes = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.autoVerifiedAttributes.add(add);
        }
        return this;
    }

    public UpdateUserPoolRequest withAutoVerifiedAttributes(Collection<String> collection) {
        setAutoVerifiedAttributes(collection);
        return this;
    }

    public String getSmsVerificationMessage() {
        return this.smsVerificationMessage;
    }

    public void setSmsVerificationMessage(String str) {
        this.smsVerificationMessage = str;
    }

    public UpdateUserPoolRequest withSmsVerificationMessage(String str) {
        this.smsVerificationMessage = str;
        return this;
    }

    public String getEmailVerificationMessage() {
        return this.emailVerificationMessage;
    }

    public void setEmailVerificationMessage(String str) {
        this.emailVerificationMessage = str;
    }

    public UpdateUserPoolRequest withEmailVerificationMessage(String str) {
        this.emailVerificationMessage = str;
        return this;
    }

    public String getEmailVerificationSubject() {
        return this.emailVerificationSubject;
    }

    public void setEmailVerificationSubject(String str) {
        this.emailVerificationSubject = str;
    }

    public UpdateUserPoolRequest withEmailVerificationSubject(String str) {
        this.emailVerificationSubject = str;
        return this;
    }

    public VerificationMessageTemplateType getVerificationMessageTemplate() {
        return this.verificationMessageTemplate;
    }

    public void setVerificationMessageTemplate(VerificationMessageTemplateType verificationMessageTemplateType) {
        this.verificationMessageTemplate = verificationMessageTemplateType;
    }

    public UpdateUserPoolRequest withVerificationMessageTemplate(VerificationMessageTemplateType verificationMessageTemplateType) {
        this.verificationMessageTemplate = verificationMessageTemplateType;
        return this;
    }

    public String getSmsAuthenticationMessage() {
        return this.smsAuthenticationMessage;
    }

    public void setSmsAuthenticationMessage(String str) {
        this.smsAuthenticationMessage = str;
    }

    public UpdateUserPoolRequest withSmsAuthenticationMessage(String str) {
        this.smsAuthenticationMessage = str;
        return this;
    }

    public String getMfaConfiguration() {
        return this.mfaConfiguration;
    }

    public void setMfaConfiguration(String str) {
        this.mfaConfiguration = str;
    }

    public UpdateUserPoolRequest withMfaConfiguration(String str) {
        this.mfaConfiguration = str;
        return this;
    }

    public void setMfaConfiguration(UserPoolMfaType userPoolMfaType) {
        this.mfaConfiguration = userPoolMfaType.toString();
    }

    public UpdateUserPoolRequest withMfaConfiguration(UserPoolMfaType userPoolMfaType) {
        this.mfaConfiguration = userPoolMfaType.toString();
        return this;
    }

    public DeviceConfigurationType getDeviceConfiguration() {
        return this.deviceConfiguration;
    }

    public void setDeviceConfiguration(DeviceConfigurationType deviceConfigurationType) {
        this.deviceConfiguration = deviceConfigurationType;
    }

    public UpdateUserPoolRequest withDeviceConfiguration(DeviceConfigurationType deviceConfigurationType) {
        this.deviceConfiguration = deviceConfigurationType;
        return this;
    }

    public EmailConfigurationType getEmailConfiguration() {
        return this.emailConfiguration;
    }

    public void setEmailConfiguration(EmailConfigurationType emailConfigurationType) {
        this.emailConfiguration = emailConfigurationType;
    }

    public UpdateUserPoolRequest withEmailConfiguration(EmailConfigurationType emailConfigurationType) {
        this.emailConfiguration = emailConfigurationType;
        return this;
    }

    public SmsConfigurationType getSmsConfiguration() {
        return this.smsConfiguration;
    }

    public void setSmsConfiguration(SmsConfigurationType smsConfigurationType) {
        this.smsConfiguration = smsConfigurationType;
    }

    public UpdateUserPoolRequest withSmsConfiguration(SmsConfigurationType smsConfigurationType) {
        this.smsConfiguration = smsConfigurationType;
        return this;
    }

    public Map<String, String> getUserPoolTags() {
        return this.userPoolTags;
    }

    public void setUserPoolTags(Map<String, String> map) {
        this.userPoolTags = map;
    }

    public UpdateUserPoolRequest withUserPoolTags(Map<String, String> map) {
        this.userPoolTags = map;
        return this;
    }

    public UpdateUserPoolRequest addUserPoolTagsEntry(String str, String str2) {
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

    public UpdateUserPoolRequest clearUserPoolTagsEntries() {
        this.userPoolTags = null;
        return this;
    }

    public AdminCreateUserConfigType getAdminCreateUserConfig() {
        return this.adminCreateUserConfig;
    }

    public void setAdminCreateUserConfig(AdminCreateUserConfigType adminCreateUserConfigType) {
        this.adminCreateUserConfig = adminCreateUserConfigType;
    }

    public UpdateUserPoolRequest withAdminCreateUserConfig(AdminCreateUserConfigType adminCreateUserConfigType) {
        this.adminCreateUserConfig = adminCreateUserConfigType;
        return this;
    }

    public UserPoolAddOnsType getUserPoolAddOns() {
        return this.userPoolAddOns;
    }

    public void setUserPoolAddOns(UserPoolAddOnsType userPoolAddOnsType) {
        this.userPoolAddOns = userPoolAddOnsType;
    }

    public UpdateUserPoolRequest withUserPoolAddOns(UserPoolAddOnsType userPoolAddOnsType) {
        this.userPoolAddOns = userPoolAddOnsType;
        return this;
    }

    public AccountRecoverySettingType getAccountRecoverySetting() {
        return this.accountRecoverySetting;
    }

    public void setAccountRecoverySetting(AccountRecoverySettingType accountRecoverySettingType) {
        this.accountRecoverySetting = accountRecoverySettingType;
    }

    public UpdateUserPoolRequest withAccountRecoverySetting(AccountRecoverySettingType accountRecoverySettingType) {
        this.accountRecoverySetting = accountRecoverySettingType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getUserPoolId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserPoolId: ");
            stringBuilder2.append(getUserPoolId());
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
        if (getUserPoolAddOns() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserPoolAddOns: ");
            stringBuilder2.append(getUserPoolAddOns());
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
        int hashCode = ((((((getUserPoolId() == null ? 0 : getUserPoolId().hashCode()) + 31) * 31) + (getPolicies() == null ? 0 : getPolicies().hashCode())) * 31) + (getLambdaConfig() == null ? 0 : getLambdaConfig().hashCode())) * 31;
        if (getAutoVerifiedAttributes() == null) {
            i = 0;
        } else {
            i = getAutoVerifiedAttributes().hashCode();
        }
        hashCode = (hashCode + i) * 31;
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
        hashCode = (((((((((((((((hashCode + i) * 31) + (getMfaConfiguration() == null ? 0 : getMfaConfiguration().hashCode())) * 31) + (getDeviceConfiguration() == null ? 0 : getDeviceConfiguration().hashCode())) * 31) + (getEmailConfiguration() == null ? 0 : getEmailConfiguration().hashCode())) * 31) + (getSmsConfiguration() == null ? 0 : getSmsConfiguration().hashCode())) * 31) + (getUserPoolTags() == null ? 0 : getUserPoolTags().hashCode())) * 31) + (getAdminCreateUserConfig() == null ? 0 : getAdminCreateUserConfig().hashCode())) * 31) + (getUserPoolAddOns() == null ? 0 : getUserPoolAddOns().hashCode())) * 31;
        if (getAccountRecoverySetting() != null) {
            i2 = getAccountRecoverySetting().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UpdateUserPoolRequest)) {
            return false;
        }
        UpdateUserPoolRequest updateUserPoolRequest = (UpdateUserPoolRequest) obj;
        if (((updateUserPoolRequest.getUserPoolId() == null ? 1 : 0) ^ (getUserPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getUserPoolId() != null && !updateUserPoolRequest.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if (((updateUserPoolRequest.getPolicies() == null ? 1 : 0) ^ (getPolicies() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getPolicies() != null && !updateUserPoolRequest.getPolicies().equals(getPolicies())) {
            return false;
        }
        if (((updateUserPoolRequest.getLambdaConfig() == null ? 1 : 0) ^ (getLambdaConfig() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getLambdaConfig() != null && !updateUserPoolRequest.getLambdaConfig().equals(getLambdaConfig())) {
            return false;
        }
        if (((updateUserPoolRequest.getAutoVerifiedAttributes() == null ? 1 : 0) ^ (getAutoVerifiedAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getAutoVerifiedAttributes() != null && !updateUserPoolRequest.getAutoVerifiedAttributes().equals(getAutoVerifiedAttributes())) {
            return false;
        }
        if (((updateUserPoolRequest.getSmsVerificationMessage() == null ? 1 : 0) ^ (getSmsVerificationMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getSmsVerificationMessage() != null && !updateUserPoolRequest.getSmsVerificationMessage().equals(getSmsVerificationMessage())) {
            return false;
        }
        if (((updateUserPoolRequest.getEmailVerificationMessage() == null ? 1 : 0) ^ (getEmailVerificationMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getEmailVerificationMessage() != null && !updateUserPoolRequest.getEmailVerificationMessage().equals(getEmailVerificationMessage())) {
            return false;
        }
        if (((updateUserPoolRequest.getEmailVerificationSubject() == null ? 1 : 0) ^ (getEmailVerificationSubject() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getEmailVerificationSubject() != null && !updateUserPoolRequest.getEmailVerificationSubject().equals(getEmailVerificationSubject())) {
            return false;
        }
        if (((updateUserPoolRequest.getVerificationMessageTemplate() == null ? 1 : 0) ^ (getVerificationMessageTemplate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getVerificationMessageTemplate() != null && !updateUserPoolRequest.getVerificationMessageTemplate().equals(getVerificationMessageTemplate())) {
            return false;
        }
        if (((updateUserPoolRequest.getSmsAuthenticationMessage() == null ? 1 : 0) ^ (getSmsAuthenticationMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getSmsAuthenticationMessage() != null && !updateUserPoolRequest.getSmsAuthenticationMessage().equals(getSmsAuthenticationMessage())) {
            return false;
        }
        if (((updateUserPoolRequest.getMfaConfiguration() == null ? 1 : 0) ^ (getMfaConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getMfaConfiguration() != null && !updateUserPoolRequest.getMfaConfiguration().equals(getMfaConfiguration())) {
            return false;
        }
        if (((updateUserPoolRequest.getDeviceConfiguration() == null ? 1 : 0) ^ (getDeviceConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getDeviceConfiguration() != null && !updateUserPoolRequest.getDeviceConfiguration().equals(getDeviceConfiguration())) {
            return false;
        }
        if (((updateUserPoolRequest.getEmailConfiguration() == null ? 1 : 0) ^ (getEmailConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getEmailConfiguration() != null && !updateUserPoolRequest.getEmailConfiguration().equals(getEmailConfiguration())) {
            return false;
        }
        if (((updateUserPoolRequest.getSmsConfiguration() == null ? 1 : 0) ^ (getSmsConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getSmsConfiguration() != null && !updateUserPoolRequest.getSmsConfiguration().equals(getSmsConfiguration())) {
            return false;
        }
        if (((updateUserPoolRequest.getUserPoolTags() == null ? 1 : 0) ^ (getUserPoolTags() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getUserPoolTags() != null && !updateUserPoolRequest.getUserPoolTags().equals(getUserPoolTags())) {
            return false;
        }
        if (((updateUserPoolRequest.getAdminCreateUserConfig() == null ? 1 : 0) ^ (getAdminCreateUserConfig() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getAdminCreateUserConfig() != null && !updateUserPoolRequest.getAdminCreateUserConfig().equals(getAdminCreateUserConfig())) {
            return false;
        }
        if (((updateUserPoolRequest.getUserPoolAddOns() == null ? 1 : 0) ^ (getUserPoolAddOns() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateUserPoolRequest.getUserPoolAddOns() != null && !updateUserPoolRequest.getUserPoolAddOns().equals(getUserPoolAddOns())) {
            return false;
        }
        if (((updateUserPoolRequest.getAccountRecoverySetting() == null ? 1 : 0) ^ (getAccountRecoverySetting() == null ? 1 : 0)) != 0) {
            return false;
        }
        return updateUserPoolRequest.getAccountRecoverySetting() == null || updateUserPoolRequest.getAccountRecoverySetting().equals(getAccountRecoverySetting()) != null;
    }
}
