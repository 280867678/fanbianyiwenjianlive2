package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class NotifyEmailType implements Serializable {
    private String htmlBody;
    private String subject;
    private String textBody;

    public String getSubject() {
        return this.subject;
    }

    public void setSubject(String str) {
        this.subject = str;
    }

    public NotifyEmailType withSubject(String str) {
        this.subject = str;
        return this;
    }

    public String getHtmlBody() {
        return this.htmlBody;
    }

    public void setHtmlBody(String str) {
        this.htmlBody = str;
    }

    public NotifyEmailType withHtmlBody(String str) {
        this.htmlBody = str;
        return this;
    }

    public String getTextBody() {
        return this.textBody;
    }

    public void setTextBody(String str) {
        this.textBody = str;
    }

    public NotifyEmailType withTextBody(String str) {
        this.textBody = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getSubject() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Subject: ");
            stringBuilder2.append(getSubject());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getHtmlBody() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("HtmlBody: ");
            stringBuilder2.append(getHtmlBody());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getTextBody() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TextBody: ");
            stringBuilder2.append(getTextBody());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((getSubject() == null ? 0 : getSubject().hashCode()) + 31) * 31) + (getHtmlBody() == null ? 0 : getHtmlBody().hashCode())) * 31;
        if (getTextBody() != null) {
            i = getTextBody().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NotifyEmailType)) {
            return false;
        }
        NotifyEmailType notifyEmailType = (NotifyEmailType) obj;
        if (((notifyEmailType.getSubject() == null ? 1 : 0) ^ (getSubject() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (notifyEmailType.getSubject() != null && !notifyEmailType.getSubject().equals(getSubject())) {
            return false;
        }
        if (((notifyEmailType.getHtmlBody() == null ? 1 : 0) ^ (getHtmlBody() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (notifyEmailType.getHtmlBody() != null && !notifyEmailType.getHtmlBody().equals(getHtmlBody())) {
            return false;
        }
        if (((notifyEmailType.getTextBody() == null ? 1 : 0) ^ (getTextBody() == null ? 1 : 0)) != 0) {
            return false;
        }
        return notifyEmailType.getTextBody() == null || notifyEmailType.getTextBody().equals(getTextBody()) != null;
    }
}
