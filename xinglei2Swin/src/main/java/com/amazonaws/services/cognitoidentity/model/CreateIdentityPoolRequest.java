package com.amazonaws.services.cognitoidentity.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateIdentityPoolRequest extends AmazonWebServiceRequest implements Serializable {
    private Boolean allowClassicFlow;
    private Boolean allowUnauthenticatedIdentities;
    private List<CognitoIdentityProvider> cognitoIdentityProviders;
    private String developerProviderName;
    private String identityPoolName;
    private Map<String, String> identityPoolTags;
    private List<String> openIdConnectProviderARNs;
    private List<String> samlProviderARNs;
    private Map<String, String> supportedLoginProviders;

    public String getIdentityPoolName() {
        return this.identityPoolName;
    }

    public void setIdentityPoolName(String str) {
        this.identityPoolName = str;
    }

    public CreateIdentityPoolRequest withIdentityPoolName(String str) {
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

    public CreateIdentityPoolRequest withAllowUnauthenticatedIdentities(Boolean bool) {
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

    public CreateIdentityPoolRequest withAllowClassicFlow(Boolean bool) {
        this.allowClassicFlow = bool;
        return this;
    }

    public Map<String, String> getSupportedLoginProviders() {
        return this.supportedLoginProviders;
    }

    public void setSupportedLoginProviders(Map<String, String> map) {
        this.supportedLoginProviders = map;
    }

    public CreateIdentityPoolRequest withSupportedLoginProviders(Map<String, String> map) {
        this.supportedLoginProviders = map;
        return this;
    }

    public CreateIdentityPoolRequest addSupportedLoginProvidersEntry(String str, String str2) {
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

    public CreateIdentityPoolRequest clearSupportedLoginProvidersEntries() {
        this.supportedLoginProviders = null;
        return this;
    }

    public String getDeveloperProviderName() {
        return this.developerProviderName;
    }

    public void setDeveloperProviderName(String str) {
        this.developerProviderName = str;
    }

    public CreateIdentityPoolRequest withDeveloperProviderName(String str) {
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

    public CreateIdentityPoolRequest withOpenIdConnectProviderARNs(String... strArr) {
        if (getOpenIdConnectProviderARNs() == null) {
            this.openIdConnectProviderARNs = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.openIdConnectProviderARNs.add(add);
        }
        return this;
    }

    public CreateIdentityPoolRequest withOpenIdConnectProviderARNs(Collection<String> collection) {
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

    public CreateIdentityPoolRequest withCognitoIdentityProviders(CognitoIdentityProvider... cognitoIdentityProviderArr) {
        if (getCognitoIdentityProviders() == null) {
            this.cognitoIdentityProviders = new ArrayList(cognitoIdentityProviderArr.length);
        }
        for (Object add : cognitoIdentityProviderArr) {
            this.cognitoIdentityProviders.add(add);
        }
        return this;
    }

    public CreateIdentityPoolRequest withCognitoIdentityProviders(Collection<CognitoIdentityProvider> collection) {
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

    public CreateIdentityPoolRequest withSamlProviderARNs(String... strArr) {
        if (getSamlProviderARNs() == null) {
            this.samlProviderARNs = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.samlProviderARNs.add(add);
        }
        return this;
    }

    public CreateIdentityPoolRequest withSamlProviderARNs(Collection<String> collection) {
        setSamlProviderARNs(collection);
        return this;
    }

    public Map<String, String> getIdentityPoolTags() {
        return this.identityPoolTags;
    }

    public void setIdentityPoolTags(Map<String, String> map) {
        this.identityPoolTags = map;
    }

    public CreateIdentityPoolRequest withIdentityPoolTags(Map<String, String> map) {
        this.identityPoolTags = map;
        return this;
    }

    public CreateIdentityPoolRequest addIdentityPoolTagsEntry(String str, String str2) {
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

    public CreateIdentityPoolRequest clearIdentityPoolTagsEntries() {
        this.identityPoolTags = null;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getIdentityPoolName() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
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
        int hashCode = ((getIdentityPoolName() == null ? 0 : getIdentityPoolName().hashCode()) + 31) * 31;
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
        if (obj == null || !(obj instanceof CreateIdentityPoolRequest)) {
            return false;
        }
        CreateIdentityPoolRequest createIdentityPoolRequest = (CreateIdentityPoolRequest) obj;
        if (((createIdentityPoolRequest.getIdentityPoolName() == null ? 1 : 0) ^ (getIdentityPoolName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createIdentityPoolRequest.getIdentityPoolName() != null && !createIdentityPoolRequest.getIdentityPoolName().equals(getIdentityPoolName())) {
            return false;
        }
        if (((createIdentityPoolRequest.getAllowUnauthenticatedIdentities() == null ? 1 : 0) ^ (getAllowUnauthenticatedIdentities() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createIdentityPoolRequest.getAllowUnauthenticatedIdentities() != null && !createIdentityPoolRequest.getAllowUnauthenticatedIdentities().equals(getAllowUnauthenticatedIdentities())) {
            return false;
        }
        if (((createIdentityPoolRequest.getAllowClassicFlow() == null ? 1 : 0) ^ (getAllowClassicFlow() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createIdentityPoolRequest.getAllowClassicFlow() != null && !createIdentityPoolRequest.getAllowClassicFlow().equals(getAllowClassicFlow())) {
            return false;
        }
        if (((createIdentityPoolRequest.getSupportedLoginProviders() == null ? 1 : 0) ^ (getSupportedLoginProviders() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createIdentityPoolRequest.getSupportedLoginProviders() != null && !createIdentityPoolRequest.getSupportedLoginProviders().equals(getSupportedLoginProviders())) {
            return false;
        }
        if (((createIdentityPoolRequest.getDeveloperProviderName() == null ? 1 : 0) ^ (getDeveloperProviderName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createIdentityPoolRequest.getDeveloperProviderName() != null && !createIdentityPoolRequest.getDeveloperProviderName().equals(getDeveloperProviderName())) {
            return false;
        }
        if (((createIdentityPoolRequest.getOpenIdConnectProviderARNs() == null ? 1 : 0) ^ (getOpenIdConnectProviderARNs() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createIdentityPoolRequest.getOpenIdConnectProviderARNs() != null && !createIdentityPoolRequest.getOpenIdConnectProviderARNs().equals(getOpenIdConnectProviderARNs())) {
            return false;
        }
        if (((createIdentityPoolRequest.getCognitoIdentityProviders() == null ? 1 : 0) ^ (getCognitoIdentityProviders() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createIdentityPoolRequest.getCognitoIdentityProviders() != null && !createIdentityPoolRequest.getCognitoIdentityProviders().equals(getCognitoIdentityProviders())) {
            return false;
        }
        if (((createIdentityPoolRequest.getSamlProviderARNs() == null ? 1 : 0) ^ (getSamlProviderARNs() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createIdentityPoolRequest.getSamlProviderARNs() != null && !createIdentityPoolRequest.getSamlProviderARNs().equals(getSamlProviderARNs())) {
            return false;
        }
        if (((createIdentityPoolRequest.getIdentityPoolTags() == null ? 1 : 0) ^ (getIdentityPoolTags() == null ? 1 : 0)) != 0) {
            return false;
        }
        return createIdentityPoolRequest.getIdentityPoolTags() == null || createIdentityPoolRequest.getIdentityPoolTags().equals(getIdentityPoolTags()) != null;
    }
}
