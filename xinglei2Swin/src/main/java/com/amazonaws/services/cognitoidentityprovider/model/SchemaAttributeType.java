package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class SchemaAttributeType implements Serializable {
    private String attributeDataType;
    private Boolean developerOnlyAttribute;
    private Boolean mutable;
    private String name;
    private NumberAttributeConstraintsType numberAttributeConstraints;
    private Boolean required;
    private StringAttributeConstraintsType stringAttributeConstraints;

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public SchemaAttributeType withName(String str) {
        this.name = str;
        return this;
    }

    public String getAttributeDataType() {
        return this.attributeDataType;
    }

    public void setAttributeDataType(String str) {
        this.attributeDataType = str;
    }

    public SchemaAttributeType withAttributeDataType(String str) {
        this.attributeDataType = str;
        return this;
    }

    public void setAttributeDataType(AttributeDataType attributeDataType) {
        this.attributeDataType = attributeDataType.toString();
    }

    public SchemaAttributeType withAttributeDataType(AttributeDataType attributeDataType) {
        this.attributeDataType = attributeDataType.toString();
        return this;
    }

    public Boolean isDeveloperOnlyAttribute() {
        return this.developerOnlyAttribute;
    }

    public Boolean getDeveloperOnlyAttribute() {
        return this.developerOnlyAttribute;
    }

    public void setDeveloperOnlyAttribute(Boolean bool) {
        this.developerOnlyAttribute = bool;
    }

    public SchemaAttributeType withDeveloperOnlyAttribute(Boolean bool) {
        this.developerOnlyAttribute = bool;
        return this;
    }

    public Boolean isMutable() {
        return this.mutable;
    }

    public Boolean getMutable() {
        return this.mutable;
    }

    public void setMutable(Boolean bool) {
        this.mutable = bool;
    }

    public SchemaAttributeType withMutable(Boolean bool) {
        this.mutable = bool;
        return this;
    }

    public Boolean isRequired() {
        return this.required;
    }

    public Boolean getRequired() {
        return this.required;
    }

    public void setRequired(Boolean bool) {
        this.required = bool;
    }

    public SchemaAttributeType withRequired(Boolean bool) {
        this.required = bool;
        return this;
    }

    public NumberAttributeConstraintsType getNumberAttributeConstraints() {
        return this.numberAttributeConstraints;
    }

    public void setNumberAttributeConstraints(NumberAttributeConstraintsType numberAttributeConstraintsType) {
        this.numberAttributeConstraints = numberAttributeConstraintsType;
    }

    public SchemaAttributeType withNumberAttributeConstraints(NumberAttributeConstraintsType numberAttributeConstraintsType) {
        this.numberAttributeConstraints = numberAttributeConstraintsType;
        return this;
    }

    public StringAttributeConstraintsType getStringAttributeConstraints() {
        return this.stringAttributeConstraints;
    }

    public void setStringAttributeConstraints(StringAttributeConstraintsType stringAttributeConstraintsType) {
        this.stringAttributeConstraints = stringAttributeConstraintsType;
    }

    public SchemaAttributeType withStringAttributeConstraints(StringAttributeConstraintsType stringAttributeConstraintsType) {
        this.stringAttributeConstraints = stringAttributeConstraintsType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getName() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Name: ");
            stringBuilder2.append(getName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAttributeDataType() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AttributeDataType: ");
            stringBuilder2.append(getAttributeDataType());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeveloperOnlyAttribute() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeveloperOnlyAttribute: ");
            stringBuilder2.append(getDeveloperOnlyAttribute());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getMutable() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Mutable: ");
            stringBuilder2.append(getMutable());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getRequired() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Required: ");
            stringBuilder2.append(getRequired());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getNumberAttributeConstraints() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("NumberAttributeConstraints: ");
            stringBuilder2.append(getNumberAttributeConstraints());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getStringAttributeConstraints() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("StringAttributeConstraints: ");
            stringBuilder2.append(getStringAttributeConstraints());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        int hashCode = ((((getName() == null ? 0 : getName().hashCode()) + 31) * 31) + (getAttributeDataType() == null ? 0 : getAttributeDataType().hashCode())) * 31;
        if (getDeveloperOnlyAttribute() == null) {
            i = 0;
        } else {
            i = getDeveloperOnlyAttribute().hashCode();
        }
        hashCode = (((((hashCode + i) * 31) + (getMutable() == null ? 0 : getMutable().hashCode())) * 31) + (getRequired() == null ? 0 : getRequired().hashCode())) * 31;
        if (getNumberAttributeConstraints() == null) {
            i = 0;
        } else {
            i = getNumberAttributeConstraints().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getStringAttributeConstraints() != null) {
            i2 = getStringAttributeConstraints().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SchemaAttributeType)) {
            return false;
        }
        SchemaAttributeType schemaAttributeType = (SchemaAttributeType) obj;
        if (((schemaAttributeType.getName() == null ? 1 : 0) ^ (getName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (schemaAttributeType.getName() != null && !schemaAttributeType.getName().equals(getName())) {
            return false;
        }
        if (((schemaAttributeType.getAttributeDataType() == null ? 1 : 0) ^ (getAttributeDataType() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (schemaAttributeType.getAttributeDataType() != null && !schemaAttributeType.getAttributeDataType().equals(getAttributeDataType())) {
            return false;
        }
        if (((schemaAttributeType.getDeveloperOnlyAttribute() == null ? 1 : 0) ^ (getDeveloperOnlyAttribute() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (schemaAttributeType.getDeveloperOnlyAttribute() != null && !schemaAttributeType.getDeveloperOnlyAttribute().equals(getDeveloperOnlyAttribute())) {
            return false;
        }
        if (((schemaAttributeType.getMutable() == null ? 1 : 0) ^ (getMutable() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (schemaAttributeType.getMutable() != null && !schemaAttributeType.getMutable().equals(getMutable())) {
            return false;
        }
        if (((schemaAttributeType.getRequired() == null ? 1 : 0) ^ (getRequired() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (schemaAttributeType.getRequired() != null && !schemaAttributeType.getRequired().equals(getRequired())) {
            return false;
        }
        if (((schemaAttributeType.getNumberAttributeConstraints() == null ? 1 : 0) ^ (getNumberAttributeConstraints() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (schemaAttributeType.getNumberAttributeConstraints() != null && !schemaAttributeType.getNumberAttributeConstraints().equals(getNumberAttributeConstraints())) {
            return false;
        }
        if (((schemaAttributeType.getStringAttributeConstraints() == null ? 1 : 0) ^ (getStringAttributeConstraints() == null ? 1 : 0)) != 0) {
            return false;
        }
        return schemaAttributeType.getStringAttributeConstraints() == null || schemaAttributeType.getStringAttributeConstraints().equals(getStringAttributeConstraints()) != null;
    }
}
