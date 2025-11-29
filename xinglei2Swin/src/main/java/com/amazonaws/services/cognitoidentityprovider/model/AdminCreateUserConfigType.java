package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class AdminCreateUserConfigType implements Serializable {
    private Boolean allowAdminCreateUserOnly;
    private MessageTemplateType inviteMessageTemplate;
    private Integer unusedAccountValidityDays;

    public Boolean isAllowAdminCreateUserOnly() {
        return this.allowAdminCreateUserOnly;
    }

    public Boolean getAllowAdminCreateUserOnly() {
        return this.allowAdminCreateUserOnly;
    }

    public void setAllowAdminCreateUserOnly(Boolean bool) {
        this.allowAdminCreateUserOnly = bool;
    }

    public AdminCreateUserConfigType withAllowAdminCreateUserOnly(Boolean bool) {
        this.allowAdminCreateUserOnly = bool;
        return this;
    }

    public Integer getUnusedAccountValidityDays() {
        return this.unusedAccountValidityDays;
    }

    public void setUnusedAccountValidityDays(Integer num) {
        this.unusedAccountValidityDays = num;
    }

    public AdminCreateUserConfigType withUnusedAccountValidityDays(Integer num) {
        this.unusedAccountValidityDays = num;
        return this;
    }

    public MessageTemplateType getInviteMessageTemplate() {
        return this.inviteMessageTemplate;
    }

    public void setInviteMessageTemplate(MessageTemplateType messageTemplateType) {
        this.inviteMessageTemplate = messageTemplateType;
    }

    public AdminCreateUserConfigType withInviteMessageTemplate(MessageTemplateType messageTemplateType) {
        this.inviteMessageTemplate = messageTemplateType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getAllowAdminCreateUserOnly() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AllowAdminCreateUserOnly: ");
            stringBuilder2.append(getAllowAdminCreateUserOnly());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUnusedAccountValidityDays() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UnusedAccountValidityDays: ");
            stringBuilder2.append(getUnusedAccountValidityDays());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getInviteMessageTemplate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("InviteMessageTemplate: ");
            stringBuilder2.append(getInviteMessageTemplate());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        if (getAllowAdminCreateUserOnly() == null) {
            i = 0;
        } else {
            i = getAllowAdminCreateUserOnly().hashCode();
        }
        i = (i + 31) * 31;
        if (getUnusedAccountValidityDays() == null) {
            i2 = 0;
        } else {
            i2 = getUnusedAccountValidityDays().hashCode();
        }
        i = (i + i2) * 31;
        if (getInviteMessageTemplate() != null) {
            i3 = getInviteMessageTemplate().hashCode();
        }
        return i + i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AdminCreateUserConfigType)) {
            return false;
        }
        AdminCreateUserConfigType adminCreateUserConfigType = (AdminCreateUserConfigType) obj;
        if (((adminCreateUserConfigType.getAllowAdminCreateUserOnly() == null ? 1 : 0) ^ (getAllowAdminCreateUserOnly() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (adminCreateUserConfigType.getAllowAdminCreateUserOnly() != null && !adminCreateUserConfigType.getAllowAdminCreateUserOnly().equals(getAllowAdminCreateUserOnly())) {
            return false;
        }
        if (((adminCreateUserConfigType.getUnusedAccountValidityDays() == null ? 1 : 0) ^ (getUnusedAccountValidityDays() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (adminCreateUserConfigType.getUnusedAccountValidityDays() != null && !adminCreateUserConfigType.getUnusedAccountValidityDays().equals(getUnusedAccountValidityDays())) {
            return false;
        }
        if (((adminCreateUserConfigType.getInviteMessageTemplate() == null ? 1 : 0) ^ (getInviteMessageTemplate() == null ? 1 : 0)) != 0) {
            return false;
        }
        return adminCreateUserConfigType.getInviteMessageTemplate() == null || adminCreateUserConfigType.getInviteMessageTemplate().equals(getInviteMessageTemplate()) != null;
    }
}
