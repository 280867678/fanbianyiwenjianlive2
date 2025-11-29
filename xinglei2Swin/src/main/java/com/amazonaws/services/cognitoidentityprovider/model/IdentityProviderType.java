package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IdentityProviderType implements Serializable {
    private Map<String, String> attributeMapping;
    private Date creationDate;
    private List<String> idpIdentifiers;
    private Date lastModifiedDate;
    private Map<String, String> providerDetails;
    private String providerName;
    private String providerType;
    private String userPoolId;

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public IdentityProviderType withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }

    public String getProviderName() {
        return this.providerName;
    }

    public void setProviderName(String str) {
        this.providerName = str;
    }

    public IdentityProviderType withProviderName(String str) {
        this.providerName = str;
        return this;
    }

    public String getProviderType() {
        return this.providerType;
    }

    public void setProviderType(String str) {
        this.providerType = str;
    }

    public IdentityProviderType withProviderType(String str) {
        this.providerType = str;
        return this;
    }

    public void setProviderType(IdentityProviderTypeType identityProviderTypeType) {
        this.providerType = identityProviderTypeType.toString();
    }

    public IdentityProviderType withProviderType(IdentityProviderTypeType identityProviderTypeType) {
        this.providerType = identityProviderTypeType.toString();
        return this;
    }

    public Map<String, String> getProviderDetails() {
        return this.providerDetails;
    }

    public void setProviderDetails(Map<String, String> map) {
        this.providerDetails = map;
    }

    public IdentityProviderType withProviderDetails(Map<String, String> map) {
        this.providerDetails = map;
        return this;
    }

    public IdentityProviderType addProviderDetailsEntry(String str, String str2) {
        if (this.providerDetails == null) {
            this.providerDetails = new HashMap();
        }
        if (this.providerDetails.containsKey(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Duplicated keys (");
            stringBuilder.append(str.toString());
            stringBuilder.append(") are provided.");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.providerDetails.put(str, str2);
        return this;
    }

    public IdentityProviderType clearProviderDetailsEntries() {
        this.providerDetails = null;
        return this;
    }

    public Map<String, String> getAttributeMapping() {
        return this.attributeMapping;
    }

    public void setAttributeMapping(Map<String, String> map) {
        this.attributeMapping = map;
    }

    public IdentityProviderType withAttributeMapping(Map<String, String> map) {
        this.attributeMapping = map;
        return this;
    }

    public IdentityProviderType addAttributeMappingEntry(String str, String str2) {
        if (this.attributeMapping == null) {
            this.attributeMapping = new HashMap();
        }
        if (this.attributeMapping.containsKey(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Duplicated keys (");
            stringBuilder.append(str.toString());
            stringBuilder.append(") are provided.");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.attributeMapping.put(str, str2);
        return this;
    }

    public IdentityProviderType clearAttributeMappingEntries() {
        this.attributeMapping = null;
        return this;
    }

    public List<String> getIdpIdentifiers() {
        return this.idpIdentifiers;
    }

    public void setIdpIdentifiers(Collection<String> collection) {
        if (collection == null) {
            this.idpIdentifiers = null;
        } else {
            this.idpIdentifiers = new ArrayList(collection);
        }
    }

    public IdentityProviderType withIdpIdentifiers(String... strArr) {
        if (getIdpIdentifiers() == null) {
            this.idpIdentifiers = new ArrayList(strArr.length);
        }
        for (Object add : strArr) {
            this.idpIdentifiers.add(add);
        }
        return this;
    }

    public IdentityProviderType withIdpIdentifiers(Collection<String> collection) {
        setIdpIdentifiers(collection);
        return this;
    }

    public Date getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public void setLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
    }

    public IdentityProviderType withLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
        return this;
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    public void setCreationDate(Date date) {
        this.creationDate = date;
    }

    public IdentityProviderType withCreationDate(Date date) {
        this.creationDate = date;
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
        if (getProviderName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ProviderName: ");
            stringBuilder2.append(getProviderName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getProviderType() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ProviderType: ");
            stringBuilder2.append(getProviderType());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getProviderDetails() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ProviderDetails: ");
            stringBuilder2.append(getProviderDetails());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAttributeMapping() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AttributeMapping: ");
            stringBuilder2.append(getAttributeMapping());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getIdpIdentifiers() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdpIdentifiers: ");
            stringBuilder2.append(getIdpIdentifiers());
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
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((((((getUserPoolId() == null ? 0 : getUserPoolId().hashCode()) + 31) * 31) + (getProviderName() == null ? 0 : getProviderName().hashCode())) * 31) + (getProviderType() == null ? 0 : getProviderType().hashCode())) * 31) + (getProviderDetails() == null ? 0 : getProviderDetails().hashCode())) * 31) + (getAttributeMapping() == null ? 0 : getAttributeMapping().hashCode())) * 31) + (getIdpIdentifiers() == null ? 0 : getIdpIdentifiers().hashCode())) * 31) + (getLastModifiedDate() == null ? 0 : getLastModifiedDate().hashCode())) * 31;
        if (getCreationDate() != null) {
            i = getCreationDate().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof IdentityProviderType)) {
            return false;
        }
        IdentityProviderType identityProviderType = (IdentityProviderType) obj;
        if (((identityProviderType.getUserPoolId() == null ? 1 : 0) ^ (getUserPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (identityProviderType.getUserPoolId() != null && !identityProviderType.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if (((identityProviderType.getProviderName() == null ? 1 : 0) ^ (getProviderName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (identityProviderType.getProviderName() != null && !identityProviderType.getProviderName().equals(getProviderName())) {
            return false;
        }
        if (((identityProviderType.getProviderType() == null ? 1 : 0) ^ (getProviderType() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (identityProviderType.getProviderType() != null && !identityProviderType.getProviderType().equals(getProviderType())) {
            return false;
        }
        if (((identityProviderType.getProviderDetails() == null ? 1 : 0) ^ (getProviderDetails() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (identityProviderType.getProviderDetails() != null && !identityProviderType.getProviderDetails().equals(getProviderDetails())) {
            return false;
        }
        if (((identityProviderType.getAttributeMapping() == null ? 1 : 0) ^ (getAttributeMapping() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (identityProviderType.getAttributeMapping() != null && !identityProviderType.getAttributeMapping().equals(getAttributeMapping())) {
            return false;
        }
        if (((identityProviderType.getIdpIdentifiers() == null ? 1 : 0) ^ (getIdpIdentifiers() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (identityProviderType.getIdpIdentifiers() != null && !identityProviderType.getIdpIdentifiers().equals(getIdpIdentifiers())) {
            return false;
        }
        if (((identityProviderType.getLastModifiedDate() == null ? 1 : 0) ^ (getLastModifiedDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (identityProviderType.getLastModifiedDate() != null && !identityProviderType.getLastModifiedDate().equals(getLastModifiedDate())) {
            return false;
        }
        if (((identityProviderType.getCreationDate() == null ? 1 : 0) ^ (getCreationDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        return identityProviderType.getCreationDate() == null || identityProviderType.getCreationDate().equals(getCreationDate()) != null;
    }
}
