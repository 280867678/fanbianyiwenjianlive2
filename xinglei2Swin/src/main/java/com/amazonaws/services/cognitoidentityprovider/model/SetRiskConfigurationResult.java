package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class SetRiskConfigurationResult implements Serializable {
    private RiskConfigurationType riskConfiguration;

    public RiskConfigurationType getRiskConfiguration() {
        return this.riskConfiguration;
    }

    public void setRiskConfiguration(RiskConfigurationType riskConfigurationType) {
        this.riskConfiguration = riskConfigurationType;
    }

    public SetRiskConfigurationResult withRiskConfiguration(RiskConfigurationType riskConfigurationType) {
        this.riskConfiguration = riskConfigurationType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getRiskConfiguration() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RiskConfiguration: ");
            stringBuilder2.append(getRiskConfiguration());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getRiskConfiguration() == null ? 0 : getRiskConfiguration().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SetRiskConfigurationResult)) {
            return false;
        }
        SetRiskConfigurationResult setRiskConfigurationResult = (SetRiskConfigurationResult) obj;
        if (((setRiskConfigurationResult.getRiskConfiguration() == null ? 1 : 0) ^ (getRiskConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        return setRiskConfigurationResult.getRiskConfiguration() == null || setRiskConfigurationResult.getRiskConfiguration().equals(getRiskConfiguration()) != null;
    }
}
