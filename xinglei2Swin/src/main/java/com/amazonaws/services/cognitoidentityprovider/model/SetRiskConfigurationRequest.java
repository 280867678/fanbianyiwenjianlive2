package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class SetRiskConfigurationRequest extends AmazonWebServiceRequest implements Serializable {
    private AccountTakeoverRiskConfigurationType accountTakeoverRiskConfiguration;
    private String clientId;
    private CompromisedCredentialsRiskConfigurationType compromisedCredentialsRiskConfiguration;
    private RiskExceptionConfigurationType riskExceptionConfiguration;
    private String userPoolId;

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public SetRiskConfigurationRequest withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }

    public String getClientId() {
        return this.clientId;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public SetRiskConfigurationRequest withClientId(String str) {
        this.clientId = str;
        return this;
    }

    public CompromisedCredentialsRiskConfigurationType getCompromisedCredentialsRiskConfiguration() {
        return this.compromisedCredentialsRiskConfiguration;
    }

    public void setCompromisedCredentialsRiskConfiguration(CompromisedCredentialsRiskConfigurationType compromisedCredentialsRiskConfigurationType) {
        this.compromisedCredentialsRiskConfiguration = compromisedCredentialsRiskConfigurationType;
    }

    public SetRiskConfigurationRequest withCompromisedCredentialsRiskConfiguration(CompromisedCredentialsRiskConfigurationType compromisedCredentialsRiskConfigurationType) {
        this.compromisedCredentialsRiskConfiguration = compromisedCredentialsRiskConfigurationType;
        return this;
    }

    public AccountTakeoverRiskConfigurationType getAccountTakeoverRiskConfiguration() {
        return this.accountTakeoverRiskConfiguration;
    }

    public void setAccountTakeoverRiskConfiguration(AccountTakeoverRiskConfigurationType accountTakeoverRiskConfigurationType) {
        this.accountTakeoverRiskConfiguration = accountTakeoverRiskConfigurationType;
    }

    public SetRiskConfigurationRequest withAccountTakeoverRiskConfiguration(AccountTakeoverRiskConfigurationType accountTakeoverRiskConfigurationType) {
        this.accountTakeoverRiskConfiguration = accountTakeoverRiskConfigurationType;
        return this;
    }

    public RiskExceptionConfigurationType getRiskExceptionConfiguration() {
        return this.riskExceptionConfiguration;
    }

    public void setRiskExceptionConfiguration(RiskExceptionConfigurationType riskExceptionConfigurationType) {
        this.riskExceptionConfiguration = riskExceptionConfigurationType;
    }

    public SetRiskConfigurationRequest withRiskExceptionConfiguration(RiskExceptionConfigurationType riskExceptionConfigurationType) {
        this.riskExceptionConfiguration = riskExceptionConfigurationType;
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
        if (getClientId() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ClientId: ");
            stringBuilder2.append(getClientId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCompromisedCredentialsRiskConfiguration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CompromisedCredentialsRiskConfiguration: ");
            stringBuilder2.append(getCompromisedCredentialsRiskConfiguration());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAccountTakeoverRiskConfiguration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AccountTakeoverRiskConfiguration: ");
            stringBuilder2.append(getAccountTakeoverRiskConfiguration());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getRiskExceptionConfiguration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RiskExceptionConfiguration: ");
            stringBuilder2.append(getRiskExceptionConfiguration());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        int hashCode = ((((getUserPoolId() == null ? 0 : getUserPoolId().hashCode()) + 31) * 31) + (getClientId() == null ? 0 : getClientId().hashCode())) * 31;
        if (getCompromisedCredentialsRiskConfiguration() == null) {
            i = 0;
        } else {
            i = getCompromisedCredentialsRiskConfiguration().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getAccountTakeoverRiskConfiguration() == null) {
            i = 0;
        } else {
            i = getAccountTakeoverRiskConfiguration().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getRiskExceptionConfiguration() != null) {
            i2 = getRiskExceptionConfiguration().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SetRiskConfigurationRequest)) {
            return false;
        }
        SetRiskConfigurationRequest setRiskConfigurationRequest = (SetRiskConfigurationRequest) obj;
        if (((setRiskConfigurationRequest.getUserPoolId() == null ? 1 : 0) ^ (getUserPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (setRiskConfigurationRequest.getUserPoolId() != null && !setRiskConfigurationRequest.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if (((setRiskConfigurationRequest.getClientId() == null ? 1 : 0) ^ (getClientId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (setRiskConfigurationRequest.getClientId() != null && !setRiskConfigurationRequest.getClientId().equals(getClientId())) {
            return false;
        }
        if (((setRiskConfigurationRequest.getCompromisedCredentialsRiskConfiguration() == null ? 1 : 0) ^ (getCompromisedCredentialsRiskConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (setRiskConfigurationRequest.getCompromisedCredentialsRiskConfiguration() != null && !setRiskConfigurationRequest.getCompromisedCredentialsRiskConfiguration().equals(getCompromisedCredentialsRiskConfiguration())) {
            return false;
        }
        if (((setRiskConfigurationRequest.getAccountTakeoverRiskConfiguration() == null ? 1 : 0) ^ (getAccountTakeoverRiskConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (setRiskConfigurationRequest.getAccountTakeoverRiskConfiguration() != null && !setRiskConfigurationRequest.getAccountTakeoverRiskConfiguration().equals(getAccountTakeoverRiskConfiguration())) {
            return false;
        }
        if (((setRiskConfigurationRequest.getRiskExceptionConfiguration() == null ? 1 : 0) ^ (getRiskExceptionConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        return setRiskConfigurationRequest.getRiskExceptionConfiguration() == null || setRiskConfigurationRequest.getRiskExceptionConfiguration().equals(getRiskExceptionConfiguration()) != null;
    }
}
