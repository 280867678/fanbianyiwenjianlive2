package com.amazonaws.services.cognitoidentity.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DescribeIdentityPoolResult implements Serializable {
    private Boolean allowClassicFlow;
    private Boolean allowUnauthenticatedIdentities;
    private List<CognitoIdentityProvider> cognitoIdentityProviders;
    private String developerProviderName;
    private String identityPoolId;
    private String identityPoolName;
    private Map<String, String> identityPoolTags;
    private List<String> openIdConnectProviderARNs;
    private List<String> samlProviderARNs;
    private Map<String, String> supportedLoginProviders;

    public String getIdentityPoolId() {
        return this.identityPoolId;
    }

    public void setIdentityPoolId(String str) {
        this.identityPoolId = str;
    }

    public DescribeIdentityPoolResult withIdentityPoolId(String str) {
        this.identityPoolId = str;
        return this;
    }

    public String getIdentityPoolName() {
        return this.identityPoolName;
    }

    public void setIdentityPoolName(String str) {
        this.identityPoolName = str;
    }

    public DescribeIdentityPoolResult withIdentityPoolName(String str) {
        this.identityPoolName = str;
        return this;
    }

    public Boolean isAllowUnauthenticatedIdentities() {
        return this.allowUnauthenticatedIdentities;
    }

    public Boolean getAllowUnauthenticatedIdentities() {
        return this.allowUnauthenticatedIdentities;
    }

    public void setAllowUnauthenticatedIdentities(Boolean bool) {
        this.allowUnauthenticatedIdentities = bool;
    }

    public DescribeIdentityPoolResult withAllowUnauthenticatedIdentities(Boolean bool) {
        this.allowUnauthenticatedIdentities = bool;
        return this;
    }

    public Boolean isAllowClassicFlow() {
        return this.allowClassicFlow;
    }

    public Boolean getAllowClassicFlow() {
        return this.allowClassicFlow;
    }

    public void setAllowClassicFlow(Boolean bool) {
        this.allowClassicFlow = bool;
    }

    public DescribeIdentityPoolResult withAllowClassicFlow(Boolean bool) {
        this.allowClassicFlow = bool;
        return this;
    }

    public Map<String, String> getSupportedLoginProviders() {
        return this.supportedLoginProviders;
    }

    public void setSupportedLoginProviders(Map<String, String> map) {
        this.supportedLoginProviders = map;
    }

    public DescribeIdentityPoolResult withSupportedLoginProviders(Map<String, String> map) {
        this.supportedLoginProviders = map;
        return this;
    }

    public DescribeIdentityPoolResult addSupportedLoginProvidersEntry(String str, String str2) {
        if (this.supportedLoginProviders == null) {
            this.supportedLoginProviders = new HashMap();
        }
        if (this.supportedLoginProviders.containsKey(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Duplicated keys (");
            stringBuilder.append(str.toString());
            stringBuilder.append(") are provided.");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.supportedLoginProviders.put(str, str2);
        return this;
    }

    public DescribeIdentityPoolResult clearSupportedLoginProvidersEntries() {
        this.supportedLoginProviders = null;
        return this;
    }

    public String getDeveloperProviderName() {
        return this.developerProviderName;
    }

    public void setDeveloperProviderName(String str) {
        this.developerProviderName = str;
    }

    public DescribeIdentityPoolResult withDeveloperProviderName(String str) {
        this.developerProviderName = str;
        return this;
    }

    public List<String> getOpenIdConnectProviderARNs() {
        return this.openIdConnectProviderARNs;
    }

    public void setOpenIdConnectProviderARNs(Collection<String> collection) {
        if (collection == null) {
            this.openIdConnectProviderARNs = null;
        } else {
            this.openIdConnectProviderARNs = new ArrayList(collection);
        }
    }

    public DescribeIdentityPoolResult withOpenIdConnectProviderARNs(String... strArr) {
        if (getOpenIdConnectProviderARNs() == null) {
            this.openIdConnectProviderARNs = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.openIdConnectProviderARNs.add(add);
        }
        return this;
    }

    public DescribeIdentityPoolResult withOpenIdConnectProviderARNs(Collection<String> collection) {
        setOpenIdConnectProviderARNs(collection);
        return this;
    }

    public List<CognitoIdentityProvider> getCognitoIdentityProviders() {
        return this.cognitoIdentityProviders;
    }

    public void setCognitoIdentityProviders(Collection<CognitoIdentityProvider> collection) {
        if (collection == null) {
            this.cognitoIdentityProviders = null;
        } else {
            this.cognitoIdentityProviders = new ArrayList(collection);
        }
    }

    public DescribeIdentityPoolResult withCognitoIdentityProviders(CognitoIdentityProvider... cognitoIdentityProviderArr) {
        if (getCognitoIdentityProviders() == null) {
            this.cognitoIdentityProviders = new ArrayList(cognitoIdentityProviderArr.length);
        }
        for (Object add : cognitoIdentityProviderArr) {
            this.cognitoIdentityProviders.add(add);
        }
        return this;
    }

    public DescribeIdentityPoolResult withCognitoIdentityProviders(Collection<CognitoIdentityProvider> collection) {
        setCognitoIdentityProviders(collection);
        return this;
    }

    public List<String> getSamlProviderARNs() {
        return this.samlProviderARNs;
    }

    public void setSamlProviderARNs(Collection<String> collection) {
        if (collection == null) {
            this.samlProviderARNs = null;
        } else {
            this.samlProviderARNs = new ArrayList(collection);
        }
    }

    public DescribeIdentityPoolResult withSamlProviderARNs(String... strArr) {
        if (getSamlProviderARNs() == null) {
            this.samlProviderARNs = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.samlProviderARNs.add(add);
        }
        return this;
    }

    public DescribeIdentityPoolResult withSamlProviderARNs(Collection<String> collection) {
        setSamlProviderARNs(collection);
        return this;
    }

    public Map<String, String> getIdentityPoolTags() {
        return this.identityPoolTags;
    }

    public void setIdentityPoolTags(Map<String, String> map) {
        this.identityPoolTags = map;
    }

    public DescribeIdentityPoolResult withIdentityPoolTags(Map<String, String> map) {
        this.identityPoolTags = map;
        return this;
    }

    public DescribeIdentityPoolResult addIdentityPoolTagsEntry(String str, String str2) {
        if (this.identityPoolTags == null) {
            this.identityPoolTags = new HashMap();
        }
        if (this.identityPoolTags.containsKey(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Duplicated keys (");
            stringBuilder.append(str.toString());
            stringBuilder.append(") are provided.");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.identityPoolTags.put(str, str2);
        return this;
    }

    public DescribeIdentityPoolResult clearIdentityPoolTagsEntries() {
        this.identityPoolTags = null;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getIdentityPoolId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdentityPoolId: ");
            stringBuilder2.append(getIdentityPoolId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getIdentityPoolName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdentityPoolName: ");
            stringBuilder2.append(getIdentityPoolName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAllowUnauthenticatedIdentities() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AllowUnauthenticatedIdentities: ");
            stringBuilder2.append(getAllowUnauthenticatedIdentities());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAllowClassicFlow() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AllowClassicFlow: ");
            stringBuilder2.append(getAllowClassicFlow());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSupportedLoginProviders() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SupportedLoginProviders: ");
            stringBuilder2.append(getSupportedLoginProviders());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeveloperProviderName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeveloperProviderName: ");
            stringBuilder2.append(getDeveloperProviderName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getOpenIdConnectProviderARNs() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("OpenIdConnectProviderARNs: ");
            stringBuilder2.append(getOpenIdConnectProviderARNs());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCognitoIdentityProviders() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CognitoIdentityProviders: ");
            stringBuilder2.append(getCognitoIdentityProviders());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSamlProviderARNs() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SamlProviderARNs: ");
            stringBuilder2.append(getSamlProviderARNs());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getIdentityPoolTags() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdentityPoolTags: ");
            stringBuilder2.append(getIdentityPoolTags());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        int hashCode = ((((getIdentityPoolId() == null ? 0 : getIdentityPoolId().hashCode()) + 31) * 31) + (getIdentityPoolName() == null ? 0 : getIdentityPoolName().hashCode())) * 31;
        if (getAllowUnauthenticatedIdentities() == null) {
            i = 0;
        } else {
            i = getAllowUnauthenticatedIdentities().hashCode();
        }
        hashCode = (((hashCode + i) * 31) + (getAllowClassicFlow() == null ? 0 : getAllowClassicFlow().hashCode())) * 31;
        if (getSupportedLoginProviders() == null) {
            i = 0;
        } else {
            i = getSupportedLoginProviders().hashCode();
        }
        hashCode = (((hashCode + i) * 31) + (getDeveloperProviderName() == null ? 0 : getDeveloperProviderName().hashCode())) * 31;
        if (getOpenIdConnectProviderARNs() == null) {
            i = 0;
        } else {
            i = getOpenIdConnectProviderARNs().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getCognitoIdentityProviders() == null) {
            i = 0;
        } else {
            i = getCognitoIdentityProviders().hashCode();
        }
        hashCode = (((hashCode + i) * 31) + (getSamlProviderARNs() == null ? 0 : getSamlProviderARNs().hashCode())) * 31;
        if (getIdentityPoolTags() != null) {
            i2 = getIdentityPoolTags().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeIdentityPoolResult)) {
            return false;
        }
        DescribeIdentityPoolResult describeIdentityPoolResult = (DescribeIdentityPoolResult) obj;
        if (((describeIdentityPoolResult.getIdentityPoolId() == null ? 1 : 0) ^ (getIdentityPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (describeIdentityPoolResult.getIdentityPoolId() != null && !describeIdentityPoolResult.getIdentityPoolId().equals(getIdentityPoolId())) {
            return false;
        }
        if (((describeIdentityPoolResult.getIdentityPoolName() == null ? 1 : 0) ^ (getIdentityPoolName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (describeIdentityPoolResult.getIdentityPoolName() != null && !describeIdentityPoolResult.getIdentityPoolName().equals(getIdentityPoolName())) {
            return false;
        }
        if (((describeIdentityPoolResult.getAllowUnauthenticatedIdentities() == null ? 1 : 0) ^ (getAllowUnauthenticatedIdentities() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (describeIdentityPoolResult.getAllowUnauthenticatedIdentities() != null && !describeIdentityPoolResult.getAllowUnauthenticatedIdentities().equals(getAllowUnauthenticatedIdentities())) {
            return false;
        }
        if (((describeIdentityPoolResult.getAllowClassicFlow() == null ? 1 : 0) ^ (getAllowClassicFlow() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (describeIdentityPoolResult.getAllowClassicFlow() != null && !describeIdentityPoolResult.getAllowClassicFlow().equals(getAllowClassicFlow())) {
            return false;
        }
        if (((describeIdentityPoolResult.getSupportedLoginProviders() == null ? 1 : 0) ^ (getSupportedLoginProviders() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (describeIdentityPoolResult.getSupportedLoginProviders() != null && !describeIdentityPoolResult.getSupportedLoginProviders().equals(getSupportedLoginProviders())) {
            return false;
        }
        if (((describeIdentityPoolResult.getDeveloperProviderName() == null ? 1 : 0) ^ (getDeveloperProviderName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (describeIdentityPoolResult.getDeveloperProviderName() != null && !describeIdentityPoolResult.getDeveloperProviderName().equals(getDeveloperProviderName())) {
            return false;
        }
        if (((describeIdentityPoolResult.getOpenIdConnectProviderARNs() == null ? 1 : 0) ^ (getOpenIdConnectProviderARNs() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (describeIdentityPoolResult.getOpenIdConnectProviderARNs() != null && !describeIdentityPoolResult.getOpenIdConnectProviderARNs().equals(getOpenIdConnectProviderARNs())) {
            return false;
        }
        if (((describeIdentityPoolResult.getCognitoIdentityProviders() == null ? 1 : 0) ^ (getCognitoIdentityProviders() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (describeIdentityPoolResult.getCognitoIdentityProviders() != null && !describeIdentityPoolResult.getCognitoIdentityProviders().equals(getCognitoIdentityProviders())) {
            return false;
        }
        if (((describeIdentityPoolResult.getSamlProviderARNs() == null ? 1 : 0) ^ (getSamlProviderARNs() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (describeIdentityPoolResult.getSamlProviderARNs() != null && !describeIdentityPoolResult.getSamlProviderARNs().equals(getSamlProviderARNs())) {
            return false;
        }
        if (((describeIdentityPoolResult.getIdentityPoolTags() == null ? 1 : 0) ^ (getIdentityPoolTags() == null ? 1 : 0)) != 0) {
            return false;
        }
        return describeIdentityPoolResult.getIdentityPoolTags() == null || describeIdentityPoolResult.getIdentityPoolTags().equals(getIdentityPoolTags()) != null;
    }
}
