package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class MessageTemplateType implements Serializable {
    private String emailMessage;
    private String emailSubject;
    private String sMSMessage;

    public String getSMSMessage() {
        return this.sMSMessage;
    }

    public void setSMSMessage(String str) {
        this.sMSMessage = str;
    }

    public MessageTemplateType withSMSMessage(String str) {
        this.sMSMessage = str;
        return this;
    }

    public String getEmailMessage() {
        return this.emailMessage;
    }

    public void setEmailMessage(String str) {
        this.emailMessage = str;
    }

    public MessageTemplateType withEmailMessage(String str) {
        this.emailMessage = str;
        return this;
    }

    public String getEmailSubject() {
        return this.emailSubject;
    }

    public void setEmailSubject(String str) {
        this.emailSubject = str;
    }

    public MessageTemplateType withEmailSubject(String str) {
        this.emailSubject = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getSMSMessage() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SMSMessage: ");
            stringBuilder2.append(getSMSMessage());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEmailMessage() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EmailMessage: ");
            stringBuilder2.append(getEmailMessage());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEmailSubject() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EmailSubject: ");
            stringBuilder2.append(getEmailSubject());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((getSMSMessage() == null ? 0 : getSMSMessage().hashCode()) + 31) * 31) + (getEmailMessage() == null ? 0 : getEmailMessage().hashCode())) * 31;
        if (getEmailSubject() != null) {
            i = getEmailSubject().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof MessageTemplateType)) {
            return false;
        }
        MessageTemplateType messageTemplateType = (MessageTemplateType) obj;
        if (((messageTemplateType.getSMSMessage() == null ? 1 : 0) ^ (getSMSMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (messageTemplateType.getSMSMessage() != null && !messageTemplateType.getSMSMessage().equals(getSMSMessage())) {
            return false;
        }
        if (((messageTemplateType.getEmailMessage() == null ? 1 : 0) ^ (getEmailMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (messageTemplateType.getEmailMessage() != null && !messageTemplateType.getEmailMessage().equals(getEmailMessage())) {
            return false;
        }
        if (((messageTemplateType.getEmailSubject() == null ? 1 : 0) ^ (getEmailSubject() == null ? 1 : 0)) != 0) {
            return false;
        }
        return messageTemplateType.getEmailSubject() == null || messageTemplateType.getEmailSubject().equals(getEmailSubject()) != null;
    }
}
