package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

public class UserType implements Serializable {
    private List<AttributeType> attributes;
    private Boolean enabled;
    private List<MFAOptionType> mFAOptions;
    private Date userCreateDate;
    private Date userLastModifiedDate;
    private String userStatus;
    private String username;

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public UserType withUsername(String str) {
        this.username = str;
        return this;
    }

    public List<AttributeType> getAttributes() {
        return this.attributes;
    }

    public void setAttributes(Collection<AttributeType> collection) {
        if (collection == null) {
            this.attributes = null;
        } else {
            this.attributes = new ArrayList(collection);
        }
    }

    public UserType withAttributes(AttributeType... attributeTypeArr) {
        if (getAttributes() == null) {
            this.attributes = new ArrayList(attributeTypeArr.length);
        }
        for (Object add : attributeTypeArr) {
            this.attributes.add(add);
        }
        return this;
    }

    public UserType withAttributes(Collection<AttributeType> collection) {
        setAttributes(collection);
        return this;
    }

    public Date getUserCreateDate() {
        return this.userCreateDate;
    }

    public void setUserCreateDate(Date date) {
        this.userCreateDate = date;
    }

    public UserType withUserCreateDate(Date date) {
        this.userCreateDate = date;
        return this;
    }

    public Date getUserLastModifiedDate() {
        return this.userLastModifiedDate;
    }

    public void setUserLastModifiedDate(Date date) {
        this.userLastModifiedDate = date;
    }

    public UserType withUserLastModifiedDate(Date date) {
        this.userLastModifiedDate = date;
        return this;
    }

    public Boolean isEnabled() {
        return this.enabled;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public UserType withEnabled(Boolean bool) {
        this.enabled = bool;
        return this;
    }

    public String getUserStatus() {
        return this.userStatus;
    }

    public void setUserStatus(String str) {
        this.userStatus = str;
    }

    public UserType withUserStatus(String str) {
        this.userStatus = str;
        return this;
    }

    public void setUserStatus(UserStatusType userStatusType) {
        this.userStatus = userStatusType.toString();
    }

    public UserType withUserStatus(UserStatusType userStatusType) {
        this.userStatus = userStatusType.toString();
        return this;
    }

    public List<MFAOptionType> getMFAOptions() {
        return this.mFAOptions;
    }

    public void setMFAOptions(Collection<MFAOptionType> collection) {
        if (collection == null) {
            this.mFAOptions = null;
        } else {
            this.mFAOptions = new ArrayList(collection);
        }
    }

    public UserType withMFAOptions(MFAOptionType... mFAOptionTypeArr) {
        if (getMFAOptions() == null) {
            this.mFAOptions = new ArrayList(mFAOptionTypeArr.length);
        }
        for (Object add : mFAOptionTypeArr) {
            this.mFAOptions.add(add);
        }
        return this;
    }

    public UserType withMFAOptions(Collection<MFAOptionType> collection) {
        setMFAOptions(collection);
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getUsername() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Username: ");
            stringBuilder2.append(getUsername());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAttributes() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Attributes: ");
            stringBuilder2.append(getAttributes());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUserCreateDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserCreateDate: ");
            stringBuilder2.append(getUserCreateDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUserLastModifiedDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserLastModifiedDate: ");
            stringBuilder2.append(getUserLastModifiedDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEnabled() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Enabled: ");
            stringBuilder2.append(getEnabled());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUserStatus() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserStatus: ");
            stringBuilder2.append(getUserStatus());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getMFAOptions() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MFAOptions: ");
            stringBuilder2.append(getMFAOptions());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((((getUsername() == null ? 0 : getUsername().hashCode()) + 31) * 31) + (getAttributes() == null ? 0 : getAttributes().hashCode())) * 31) + (getUserCreateDate() == null ? 0 : getUserCreateDate().hashCode())) * 31) + (getUserLastModifiedDate() == null ? 0 : getUserLastModifiedDate().hashCode())) * 31) + (getEnabled() == null ? 0 : getEnabled().hashCode())) * 31) + (getUserStatus() == null ? 0 : getUserStatus().hashCode())) * 31;
        if (getMFAOptions() != null) {
            i = getMFAOptions().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UserType)) {
            return false;
        }
        UserType userType = (UserType) obj;
        if (((userType.getUsername() == null ? 1 : 0) ^ (getUsername() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userType.getUsername() != null && !userType.getUsername().equals(getUsername())) {
            return false;
        }
        if (((userType.getAttributes() == null ? 1 : 0) ^ (getAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userType.getAttributes() != null && !userType.getAttributes().equals(getAttributes())) {
            return false;
        }
        if (((userType.getUserCreateDate() == null ? 1 : 0) ^ (getUserCreateDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userType.getUserCreateDate() != null && !userType.getUserCreateDate().equals(getUserCreateDate())) {
            return false;
        }
        if (((userType.getUserLastModifiedDate() == null ? 1 : 0) ^ (getUserLastModifiedDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userType.getUserLastModifiedDate() != null && !userType.getUserLastModifiedDate().equals(getUserLastModifiedDate())) {
            return false;
        }
        if (((userType.getEnabled() == null ? 1 : 0) ^ (getEnabled() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userType.getEnabled() != null && !userType.getEnabled().equals(getEnabled())) {
            return false;
        }
        if (((userType.getUserStatus() == null ? 1 : 0) ^ (getUserStatus() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userType.getUserStatus() != null && !userType.getUserStatus().equals(getUserStatus())) {
            return false;
        }
        if (((userType.getMFAOptions() == null ? 1 : 0) ^ (getMFAOptions() == null ? 1 : 0)) != 0) {
            return false;
        }
        return userType.getMFAOptions() == null || userType.getMFAOptions().equals(getMFAOptions()) != null;
    }
}
