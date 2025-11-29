package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CreateUserPoolClientRequest extends AmazonWebServiceRequest implements Serializable {
    private List<String> allowedOAuthFlows;
    private Boolean allowedOAuthFlowsUserPoolClient;
    private List<String> allowedOAuthScopes;
    private AnalyticsConfigurationType analyticsConfiguration;
    private List<String> callbackURLs;
    private String clientName;
    private String defaultRedirectURI;
    private List<String> explicitAuthFlows;
    private Boolean generateSecret;
    private List<String> logoutURLs;
    private String preventUserExistenceErrors;
    private List<String> readAttributes;
    private Integer refreshTokenValidity;
    private List<String> supportedIdentityProviders;
    private String userPoolId;
    private List<String> writeAttributes;

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public CreateUserPoolClientRequest withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }

    public String getClientName() {
        return this.clientName;
    }

    public void setClientName(String str) {
        this.clientName = str;
    }

    public CreateUserPoolClientRequest withClientName(String str) {
        this.clientName = str;
        return this;
    }

    public Boolean isGenerateSecret() {
        return this.generateSecret;
    }

    public Boolean getGenerateSecret() {
        return this.generateSecret;
    }

    public void setGenerateSecret(Boolean bool) {
        this.generateSecret = bool;
    }

    public CreateUserPoolClientRequest withGenerateSecret(Boolean bool) {
        this.generateSecret = bool;
        return this;
    }

    public Integer getRefreshTokenValidity() {
        return this.refreshTokenValidity;
    }

    public void setRefreshTokenValidity(Integer num) {
        this.refreshTokenValidity = num;
    }

    public CreateUserPoolClientRequest withRefreshTokenValidity(Integer num) {
        this.refreshTokenValidity = num;
        return this;
    }

    public List<String> getReadAttributes() {
        return this.readAttributes;
    }

    public void setReadAttributes(Collection<String> collection) {
        if (collection == null) {
            this.readAttributes = null;
        } else {
            this.readAttributes = new ArrayList(collection);
        }
    }

    public CreateUserPoolClientRequest withReadAttributes(String... strArr) {
        if (getReadAttributes() == null) {
            this.readAttributes = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.readAttributes.add(add);
        }
        return this;
    }

    public CreateUserPoolClientRequest withReadAttributes(Collection<String> collection) {
        setReadAttributes(collection);
        return this;
    }

    public List<String> getWriteAttributes() {
        return this.writeAttributes;
    }

    public void setWriteAttributes(Collection<String> collection) {
        if (collection == null) {
            this.writeAttributes = null;
        } else {
            this.writeAttributes = new ArrayList(collection);
        }
    }

    public CreateUserPoolClientRequest withWriteAttributes(String... strArr) {
        if (getWriteAttributes() == null) {
            this.writeAttributes = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.writeAttributes.add(add);
        }
        return this;
    }

    public CreateUserPoolClientRequest withWriteAttributes(Collection<String> collection) {
        setWriteAttributes(collection);
        return this;
    }

    public List<String> getExplicitAuthFlows() {
        return this.explicitAuthFlows;
    }

    public void setExplicitAuthFlows(Collection<String> collection) {
        if (collection == null) {
            this.explicitAuthFlows = null;
        } else {
            this.explicitAuthFlows = new ArrayList(collection);
        }
    }

    public CreateUserPoolClientRequest withExplicitAuthFlows(String... strArr) {
        if (getExplicitAuthFlows() == null) {
            this.explicitAuthFlows = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.explicitAuthFlows.add(add);
        }
        return this;
    }

    public CreateUserPoolClientRequest withExplicitAuthFlows(Collection<String> collection) {
        setExplicitAuthFlows(collection);
        return this;
    }

    public List<String> getSupportedIdentityProviders() {
        return this.supportedIdentityProviders;
    }

    public void setSupportedIdentityProviders(Collection<String> collection) {
        if (collection == null) {
            this.supportedIdentityProviders = null;
        } else {
            this.supportedIdentityProviders = new ArrayList(collection);
        }
    }

    public CreateUserPoolClientRequest withSupportedIdentityProviders(String... strArr) {
        if (getSupportedIdentityProviders() == null) {
            this.supportedIdentityProviders = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.supportedIdentityProviders.add(add);
        }
        return this;
    }

    public CreateUserPoolClientRequest withSupportedIdentityProviders(Collection<String> collection) {
        setSupportedIdentityProviders(collection);
        return this;
    }

    public List<String> getCallbackURLs() {
        return this.callbackURLs;
    }

    public void setCallbackURLs(Collection<String> collection) {
        if (collection == null) {
            this.callbackURLs = null;
        } else {
            this.callbackURLs = new ArrayList(collection);
        }
    }

    public CreateUserPoolClientRequest withCallbackURLs(String... strArr) {
        if (getCallbackURLs() == null) {
            this.callbackURLs = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.callbackURLs.add(add);
        }
        return this;
    }

    public CreateUserPoolClientRequest withCallbackURLs(Collection<String> collection) {
        setCallbackURLs(collection);
        return this;
    }

    public List<String> getLogoutURLs() {
        return this.logoutURLs;
    }

    public void setLogoutURLs(Collection<String> collection) {
        if (collection == null) {
            this.logoutURLs = null;
        } else {
            this.logoutURLs = new ArrayList(collection);
        }
    }

    public CreateUserPoolClientRequest withLogoutURLs(String... strArr) {
        if (getLogoutURLs() == null) {
            this.logoutURLs = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.logoutURLs.add(add);
        }
        return this;
    }

    public CreateUserPoolClientRequest withLogoutURLs(Collection<String> collection) {
        setLogoutURLs(collection);
        return this;
    }

    public String getDefaultRedirectURI() {
        return this.defaultRedirectURI;
    }

    public void setDefaultRedirectURI(String str) {
        this.defaultRedirectURI = str;
    }

    public CreateUserPoolClientRequest withDefaultRedirectURI(String str) {
        this.defaultRedirectURI = str;
        return this;
    }

    public List<String> getAllowedOAuthFlows() {
        return this.allowedOAuthFlows;
    }

    public void setAllowedOAuthFlows(Collection<String> collection) {
        if (collection == null) {
            this.allowedOAuthFlows = null;
        } else {
            this.allowedOAuthFlows = new ArrayList(collection);
        }
    }

    public CreateUserPoolClientRequest withAllowedOAuthFlows(String... strArr) {
        if (getAllowedOAuthFlows() == null) {
            this.allowedOAuthFlows = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.allowedOAuthFlows.add(add);
        }
        return this;
    }

    public CreateUserPoolClientRequest withAllowedOAuthFlows(Collection<String> collection) {
        setAllowedOAuthFlows(collection);
        return this;
    }

    public List<String> getAllowedOAuthScopes() {
        return this.allowedOAuthScopes;
    }

    public void setAllowedOAuthScopes(Collection<String> collection) {
        if (collection == null) {
            this.allowedOAuthScopes = null;
        } else {
            this.allowedOAuthScopes = new ArrayList(collection);
        }
    }

    public CreateUserPoolClientRequest withAllowedOAuthScopes(String... strArr) {
        if (getAllowedOAuthScopes() == null) {
            this.allowedOAuthScopes = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.allowedOAuthScopes.add(add);
        }
        return this;
    }

    public CreateUserPoolClientRequest withAllowedOAuthScopes(Collection<String> collection) {
        setAllowedOAuthScopes(collection);
        return this;
    }

    public Boolean isAllowedOAuthFlowsUserPoolClient() {
        return this.allowedOAuthFlowsUserPoolClient;
    }

    public Boolean getAllowedOAuthFlowsUserPoolClient() {
        return this.allowedOAuthFlowsUserPoolClient;
    }

    public void setAllowedOAuthFlowsUserPoolClient(Boolean bool) {
        this.allowedOAuthFlowsUserPoolClient = bool;
    }

    public CreateUserPoolClientRequest withAllowedOAuthFlowsUserPoolClient(Boolean bool) {
        this.allowedOAuthFlowsUserPoolClient = bool;
        return this;
    }

    public AnalyticsConfigurationType getAnalyticsConfiguration() {
        return this.analyticsConfiguration;
    }

    public void setAnalyticsConfiguration(AnalyticsConfigurationType analyticsConfigurationType) {
        this.analyticsConfiguration = analyticsConfigurationType;
    }

    public CreateUserPoolClientRequest withAnalyticsConfiguration(AnalyticsConfigurationType analyticsConfigurationType) {
        this.analyticsConfiguration = analyticsConfigurationType;
        return this;
    }

    public String getPreventUserExistenceErrors() {
        return this.preventUserExistenceErrors;
    }

    public void setPreventUserExistenceErrors(String str) {
        this.preventUserExistenceErrors = str;
    }

    public CreateUserPoolClientRequest withPreventUserExistenceErrors(String str) {
        this.preventUserExistenceErrors = str;
        return this;
    }

    public void setPreventUserExistenceErrors(PreventUserExistenceErrorTypes preventUserExistenceErrorTypes) {
        this.preventUserExistenceErrors = preventUserExistenceErrorTypes.toString();
    }

    public CreateUserPoolClientRequest withPreventUserExistenceErrors(PreventUserExistenceErrorTypes preventUserExistenceErrorTypes) {
        this.preventUserExistenceErrors = preventUserExistenceErrorTypes.toString();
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
        if (getClientName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ClientName: ");
            stringBuilder2.append(getClientName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getGenerateSecret() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("GenerateSecret: ");
            stringBuilder2.append(getGenerateSecret());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getRefreshTokenValidity() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RefreshTokenValidity: ");
            stringBuilder2.append(getRefreshTokenValidity());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getReadAttributes() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ReadAttributes: ");
            stringBuilder2.append(getReadAttributes());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getWriteAttributes() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("WriteAttributes: ");
            stringBuilder2.append(getWriteAttributes());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getExplicitAuthFlows() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ExplicitAuthFlows: ");
            stringBuilder2.append(getExplicitAuthFlows());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSupportedIdentityProviders() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SupportedIdentityProviders: ");
            stringBuilder2.append(getSupportedIdentityProviders());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCallbackURLs() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CallbackURLs: ");
            stringBuilder2.append(getCallbackURLs());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getLogoutURLs() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("LogoutURLs: ");
            stringBuilder2.append(getLogoutURLs());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDefaultRedirectURI() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DefaultRedirectURI: ");
            stringBuilder2.append(getDefaultRedirectURI());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAllowedOAuthFlows() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AllowedOAuthFlows: ");
            stringBuilder2.append(getAllowedOAuthFlows());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAllowedOAuthScopes() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AllowedOAuthScopes: ");
            stringBuilder2.append(getAllowedOAuthScopes());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAllowedOAuthFlowsUserPoolClient() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AllowedOAuthFlowsUserPoolClient: ");
            stringBuilder2.append(getAllowedOAuthFlowsUserPoolClient());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAnalyticsConfiguration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AnalyticsConfiguration: ");
            stringBuilder2.append(getAnalyticsConfiguration());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getPreventUserExistenceErrors() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PreventUserExistenceErrors: ");
            stringBuilder2.append(getPreventUserExistenceErrors());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        int hashCode = ((((((((((((((getUserPoolId() == null ? 0 : getUserPoolId().hashCode()) + 31) * 31) + (getClientName() == null ? 0 : getClientName().hashCode())) * 31) + (getGenerateSecret() == null ? 0 : getGenerateSecret().hashCode())) * 31) + (getRefreshTokenValidity() == null ? 0 : getRefreshTokenValidity().hashCode())) * 31) + (getReadAttributes() == null ? 0 : getReadAttributes().hashCode())) * 31) + (getWriteAttributes() == null ? 0 : getWriteAttributes().hashCode())) * 31) + (getExplicitAuthFlows() == null ? 0 : getExplicitAuthFlows().hashCode())) * 31;
        if (getSupportedIdentityProviders() == null) {
            i = 0;
        } else {
            i = getSupportedIdentityProviders().hashCode();
        }
        hashCode = (((((((((((hashCode + i) * 31) + (getCallbackURLs() == null ? 0 : getCallbackURLs().hashCode())) * 31) + (getLogoutURLs() == null ? 0 : getLogoutURLs().hashCode())) * 31) + (getDefaultRedirectURI() == null ? 0 : getDefaultRedirectURI().hashCode())) * 31) + (getAllowedOAuthFlows() == null ? 0 : getAllowedOAuthFlows().hashCode())) * 31) + (getAllowedOAuthScopes() == null ? 0 : getAllowedOAuthScopes().hashCode())) * 31;
        if (getAllowedOAuthFlowsUserPoolClient() == null) {
            i = 0;
        } else {
            i = getAllowedOAuthFlowsUserPoolClient().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getAnalyticsConfiguration() == null) {
            i = 0;
        } else {
            i = getAnalyticsConfiguration().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getPreventUserExistenceErrors() != null) {
            i2 = getPreventUserExistenceErrors().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CreateUserPoolClientRequest)) {
            return false;
        }
        CreateUserPoolClientRequest createUserPoolClientRequest = (CreateUserPoolClientRequest) obj;
        if (((createUserPoolClientRequest.getUserPoolId() == null ? 1 : 0) ^ (getUserPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getUserPoolId() != null && !createUserPoolClientRequest.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if (((createUserPoolClientRequest.getClientName() == null ? 1 : 0) ^ (getClientName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getClientName() != null && !createUserPoolClientRequest.getClientName().equals(getClientName())) {
            return false;
        }
        if (((createUserPoolClientRequest.getGenerateSecret() == null ? 1 : 0) ^ (getGenerateSecret() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getGenerateSecret() != null && !createUserPoolClientRequest.getGenerateSecret().equals(getGenerateSecret())) {
            return false;
        }
        if (((createUserPoolClientRequest.getRefreshTokenValidity() == null ? 1 : 0) ^ (getRefreshTokenValidity() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getRefreshTokenValidity() != null && !createUserPoolClientRequest.getRefreshTokenValidity().equals(getRefreshTokenValidity())) {
            return false;
        }
        if (((createUserPoolClientRequest.getReadAttributes() == null ? 1 : 0) ^ (getReadAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getReadAttributes() != null && !createUserPoolClientRequest.getReadAttributes().equals(getReadAttributes())) {
            return false;
        }
        if (((createUserPoolClientRequest.getWriteAttributes() == null ? 1 : 0) ^ (getWriteAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getWriteAttributes() != null && !createUserPoolClientRequest.getWriteAttributes().equals(getWriteAttributes())) {
            return false;
        }
        if (((createUserPoolClientRequest.getExplicitAuthFlows() == null ? 1 : 0) ^ (getExplicitAuthFlows() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getExplicitAuthFlows() != null && !createUserPoolClientRequest.getExplicitAuthFlows().equals(getExplicitAuthFlows())) {
            return false;
        }
        if (((createUserPoolClientRequest.getSupportedIdentityProviders() == null ? 1 : 0) ^ (getSupportedIdentityProviders() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getSupportedIdentityProviders() != null && !createUserPoolClientRequest.getSupportedIdentityProviders().equals(getSupportedIdentityProviders())) {
            return false;
        }
        if (((createUserPoolClientRequest.getCallbackURLs() == null ? 1 : 0) ^ (getCallbackURLs() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getCallbackURLs() != null && !createUserPoolClientRequest.getCallbackURLs().equals(getCallbackURLs())) {
            return false;
        }
        if (((createUserPoolClientRequest.getLogoutURLs() == null ? 1 : 0) ^ (getLogoutURLs() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getLogoutURLs() != null && !createUserPoolClientRequest.getLogoutURLs().equals(getLogoutURLs())) {
            return false;
        }
        if (((createUserPoolClientRequest.getDefaultRedirectURI() == null ? 1 : 0) ^ (getDefaultRedirectURI() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getDefaultRedirectURI() != null && !createUserPoolClientRequest.getDefaultRedirectURI().equals(getDefaultRedirectURI())) {
            return false;
        }
        if (((createUserPoolClientRequest.getAllowedOAuthFlows() == null ? 1 : 0) ^ (getAllowedOAuthFlows() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getAllowedOAuthFlows() != null && !createUserPoolClientRequest.getAllowedOAuthFlows().equals(getAllowedOAuthFlows())) {
            return false;
        }
        if (((createUserPoolClientRequest.getAllowedOAuthScopes() == null ? 1 : 0) ^ (getAllowedOAuthScopes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getAllowedOAuthScopes() != null && !createUserPoolClientRequest.getAllowedOAuthScopes().equals(getAllowedOAuthScopes())) {
            return false;
        }
        if (((createUserPoolClientRequest.getAllowedOAuthFlowsUserPoolClient() == null ? 1 : 0) ^ (getAllowedOAuthFlowsUserPoolClient() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getAllowedOAuthFlowsUserPoolClient() != null && !createUserPoolClientRequest.getAllowedOAuthFlowsUserPoolClient().equals(getAllowedOAuthFlowsUserPoolClient())) {
            return false;
        }
        if (((createUserPoolClientRequest.getAnalyticsConfiguration() == null ? 1 : 0) ^ (getAnalyticsConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (createUserPoolClientRequest.getAnalyticsConfiguration() != null && !createUserPoolClientRequest.getAnalyticsConfiguration().equals(getAnalyticsConfiguration())) {
            return false;
        }
        if (((createUserPoolClientRequest.getPreventUserExistenceErrors() == null ? 1 : 0) ^ (getPreventUserExistenceErrors() == null ? 1 : 0)) != 0) {
            return false;
        }
        return createUserPoolClientRequest.getPreventUserExistenceErrors() == null || createUserPoolClientRequest.getPreventUserExistenceErrors().equals(getPreventUserExistenceErrors()) != null;
    }
}
