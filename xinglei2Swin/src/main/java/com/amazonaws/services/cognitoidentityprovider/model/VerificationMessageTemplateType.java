package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class VerificationMessageTemplateType implements Serializable {
    private String defaultEmailOption;
    private String emailMessage;
    private String emailMessageByLink;
    private String emailSubject;
    private String emailSubjectByLink;
    private String smsMessage;

    public String getSmsMessage() {
        return this.smsMessage;
    }

    public void setSmsMessage(String str) {
        this.smsMessage = str;
    }

    public VerificationMessageTemplateType withSmsMessage(String str) {
        this.smsMessage = str;
        return this;
    }

    public String getEmailMessage() {
        return this.emailMessage;
    }

    public void setEmailMessage(String str) {
        this.emailMessage = str;
    }

    public VerificationMessageTemplateType withEmailMessage(String str) {
        this.emailMessage = str;
        return this;
    }

    public String getEmailSubject() {
        return this.emailSubject;
    }

    public void setEmailSubject(String str) {
        this.emailSubject = str;
    }

    public VerificationMessageTemplateType withEmailSubject(String str) {
        this.emailSubject = str;
        return this;
    }

    public String getEmailMessageByLink() {
        return this.emailMessageByLink;
    }

    public void setEmailMessageByLink(String str) {
        this.emailMessageByLink = str;
    }

    public VerificationMessageTemplateType withEmailMessageByLink(String str) {
        this.emailMessageByLink = str;
        return this;
    }

    public String getEmailSubjectByLink() {
        return this.emailSubjectByLink;
    }

    public void setEmailSubjectByLink(String str) {
        this.emailSubjectByLink = str;
    }

    public VerificationMessageTemplateType withEmailSubjectByLink(String str) {
        this.emailSubjectByLink = str;
        return this;
    }

    public String getDefaultEmailOption() {
        return this.defaultEmailOption;
    }

    public void setDefaultEmailOption(String str) {
        this.defaultEmailOption = str;
    }

    public VerificationMessageTemplateType withDefaultEmailOption(String str) {
        this.defaultEmailOption = str;
        return this;
    }

    public void setDefaultEmailOption(DefaultEmailOptionType defaultEmailOptionType) {
        this.defaultEmailOption = defaultEmailOptionType.toString();
    }

    public VerificationMessageTemplateType withDefaultEmailOption(DefaultEmailOptionType defaultEmailOptionType) {
        this.defaultEmailOption = defaultEmailOptionType.toString();
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getSmsMessage() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SmsMessage: ");
            stringBuilder2.append(getSmsMessage());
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
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEmailMessageByLink() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EmailMessageByLink: ");
            stringBuilder2.append(getEmailMessageByLink());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEmailSubjectByLink() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EmailSubjectByLink: ");
            stringBuilder2.append(getEmailSubjectByLink());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDefaultEmailOption() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DefaultEmailOption: ");
            stringBuilder2.append(getDefaultEmailOption());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((getSmsMessage() == null ? 0 : getSmsMessage().hashCode()) + 31) * 31) + (getEmailMessage() == null ? 0 : getEmailMessage().hashCode())) * 31) + (getEmailSubject() == null ? 0 : getEmailSubject().hashCode())) * 31) + (getEmailMessageByLink() == null ? 0 : getEmailMessageByLink().hashCode())) * 31) + (getEmailSubjectByLink() == null ? 0 : getEmailSubjectByLink().hashCode())) * 31;
        if (getDefaultEmailOption() != null) {
            i = getDefaultEmailOption().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VerificationMessageTemplateType)) {
            return false;
        }
        VerificationMessageTemplateType verificationMessageTemplateType = (VerificationMessageTemplateType) obj;
        if (((verificationMessageTemplateType.getSmsMessage() == null ? 1 : 0) ^ (getSmsMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (verificationMessageTemplateType.getSmsMessage() != null && !verificationMessageTemplateType.getSmsMessage().equals(getSmsMessage())) {
            return false;
        }
        if (((verificationMessageTemplateType.getEmailMessage() == null ? 1 : 0) ^ (getEmailMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (verificationMessageTemplateType.getEmailMessage() != null && !verificationMessageTemplateType.getEmailMessage().equals(getEmailMessage())) {
            return false;
        }
        if (((verificationMessageTemplateType.getEmailSubject() == null ? 1 : 0) ^ (getEmailSubject() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (verificationMessageTemplateType.getEmailSubject() != null && !verificationMessageTemplateType.getEmailSubject().equals(getEmailSubject())) {
            return false;
        }
        if (((verificationMessageTemplateType.getEmailMessageByLink() == null ? 1 : 0) ^ (getEmailMessageByLink() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (verificationMessageTemplateType.getEmailMessageByLink() != null && !verificationMessageTemplateType.getEmailMessageByLink().equals(getEmailMessageByLink())) {
            return false;
        }
        if (((verificationMessageTemplateType.getEmailSubjectByLink() == null ? 1 : 0) ^ (getEmailSubjectByLink() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (verificationMessageTemplateType.getEmailSubjectByLink() != null && !verificationMessageTemplateType.getEmailSubjectByLink().equals(getEmailSubjectByLink())) {
            return false;
        }
        if (((verificationMessageTemplateType.getDefaultEmailOption() == null ? 1 : 0) ^ (getDefaultEmailOption() == null ? 1 : 0)) != 0) {
            return false;
        }
        return verificationMessageTemplateType.getDefaultEmailOption() == null || verificationMessageTemplateType.getDefaultEmailOption().equals(getDefaultEmailOption()) != null;
    }
}
