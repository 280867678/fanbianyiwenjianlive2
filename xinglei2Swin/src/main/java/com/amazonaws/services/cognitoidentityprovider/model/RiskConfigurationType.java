package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.Date;

public class RiskConfigurationType implements Serializable {
    private AccountTakeoverRiskConfigurationType accountTakeoverRiskConfiguration;
    private String clientId;
    private CompromisedCredentialsRiskConfigurationType compromisedCredentialsRiskConfiguration;
    private Date lastModifiedDate;
    private RiskExceptionConfigurationType riskExceptionConfiguration;
    private String userPoolId;

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public RiskConfigurationType withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }

    public String getClientId() {
        return this.clientId;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public RiskConfigurationType withClientId(String str) {
        this.clientId = str;
        return this;
    }

    public CompromisedCredentialsRiskConfigurationType getCompromisedCredentialsRiskConfiguration() {
        return this.compromisedCredentialsRiskConfiguration;
    }

    public void setCompromisedCredentialsRiskConfiguration(CompromisedCredentialsRiskConfigurationType compromisedCredentialsRiskConfigurationType) {
        this.compromisedCredentialsRiskConfiguration = compromisedCredentialsRiskConfigurationType;
    }

    public RiskConfigurationType withCompromisedCredentialsRiskConfiguration(CompromisedCredentialsRiskConfigurationType compromisedCredentialsRiskConfigurationType) {
        this.compromisedCredentialsRiskConfiguration = compromisedCredentialsRiskConfigurationType;
        return this;
    }

    public AccountTakeoverRiskConfigurationType getAccountTakeoverRiskConfiguration() {
        return this.accountTakeoverRiskConfiguration;
    }

    public void setAccountTakeoverRiskConfiguration(AccountTakeoverRiskConfigurationType accountTakeoverRiskConfigurationType) {
        this.accountTakeoverRiskConfiguration = accountTakeoverRiskConfigurationType;
    }

    public RiskConfigurationType withAccountTakeoverRiskConfiguration(AccountTakeoverRiskConfigurationType accountTakeoverRiskConfigurationType) {
        this.accountTakeoverRiskConfiguration = accountTakeoverRiskConfigurationType;
        return this;
    }

    public RiskExceptionConfigurationType getRiskExceptionConfiguration() {
        return this.riskExceptionConfiguration;
    }

    public void setRiskExceptionConfiguration(RiskExceptionConfigurationType riskExceptionConfigurationType) {
        this.riskExceptionConfiguration = riskExceptionConfigurationType;
    }

    public RiskConfigurationType withRiskExceptionConfiguration(RiskExceptionConfigurationType riskExceptionConfigurationType) {
        this.riskExceptionConfiguration = riskExceptionConfigurationType;
        return this;
    }

    public Date getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public void setLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
    }

    public RiskConfigurationType withLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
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
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getLastModifiedDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("LastModifiedDate: ");
            stringBuilder2.append(getLastModifiedDate());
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
        if (getRiskExceptionConfiguration() == null) {
            i = 0;
        } else {
            i = getRiskExceptionConfiguration().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getLastModifiedDate() != null) {
            i2 = getLastModifiedDate().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof RiskConfigurationType)) {
            return false;
        }
        RiskConfigurationType riskConfigurationType = (RiskConfigurationType) obj;
        if (((riskConfigurationType.getUserPoolId() == null ? 1 : 0) ^ (getUserPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (riskConfigurationType.getUserPoolId() != null && !riskConfigurationType.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if (((riskConfigurationType.getClientId() == null ? 1 : 0) ^ (getClientId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (riskConfigurationType.getClientId() != null && !riskConfigurationType.getClientId().equals(getClientId())) {
            return false;
        }
        if (((riskConfigurationType.getCompromisedCredentialsRiskConfiguration() == null ? 1 : 0) ^ (getCompromisedCredentialsRiskConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (riskConfigurationType.getCompromisedCredentialsRiskConfiguration() != null && !riskConfigurationType.getCompromisedCredentialsRiskConfiguration().equals(getCompromisedCredentialsRiskConfiguration())) {
            return false;
        }
        if (((riskConfigurationType.getAccountTakeoverRiskConfiguration() == null ? 1 : 0) ^ (getAccountTakeoverRiskConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (riskConfigurationType.getAccountTakeoverRiskConfiguration() != null && !riskConfigurationType.getAccountTakeoverRiskConfiguration().equals(getAccountTakeoverRiskConfiguration())) {
            return false;
        }
        if (((riskConfigurationType.getRiskExceptionConfiguration() == null ? 1 : 0) ^ (getRiskExceptionConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (riskConfigurationType.getRiskExceptionConfiguration() != null && !riskConfigurationType.getRiskExceptionConfiguration().equals(getRiskExceptionConfiguration())) {
            return false;
        }
        if (((riskConfigurationType.getLastModifiedDate() == null ? 1 : 0) ^ (getLastModifiedDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        return riskConfigurationType.getLastModifiedDate() == null || riskConfigurationType.getLastModifiedDate().equals(getLastModifiedDate()) != null;
    }
}
