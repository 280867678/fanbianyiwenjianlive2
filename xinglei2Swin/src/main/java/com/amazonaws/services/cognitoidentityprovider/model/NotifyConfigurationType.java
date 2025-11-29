package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class NotifyConfigurationType implements Serializable {
    private NotifyEmailType blockEmail;
    private String from;
    private NotifyEmailType mfaEmail;
    private NotifyEmailType noActionEmail;
    private String replyTo;
    private String sourceArn;

    public String getFrom() {
        return this.from;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public NotifyConfigurationType withFrom(String str) {
        this.from = str;
        return this;
    }

    public String getReplyTo() {
        return this.replyTo;
    }

    public void setReplyTo(String str) {
        this.replyTo = str;
    }

    public NotifyConfigurationType withReplyTo(String str) {
        this.replyTo = str;
        return this;
    }

    public String getSourceArn() {
        return this.sourceArn;
    }

    public void setSourceArn(String str) {
        this.sourceArn = str;
    }

    public NotifyConfigurationType withSourceArn(String str) {
        this.sourceArn = str;
        return this;
    }

    public NotifyEmailType getBlockEmail() {
        return this.blockEmail;
    }

    public void setBlockEmail(NotifyEmailType notifyEmailType) {
        this.blockEmail = notifyEmailType;
    }

    public NotifyConfigurationType withBlockEmail(NotifyEmailType notifyEmailType) {
        this.blockEmail = notifyEmailType;
        return this;
    }

    public NotifyEmailType getNoActionEmail() {
        return this.noActionEmail;
    }

    public void setNoActionEmail(NotifyEmailType notifyEmailType) {
        this.noActionEmail = notifyEmailType;
    }

    public NotifyConfigurationType withNoActionEmail(NotifyEmailType notifyEmailType) {
        this.noActionEmail = notifyEmailType;
        return this;
    }

    public NotifyEmailType getMfaEmail() {
        return this.mfaEmail;
    }

    public void setMfaEmail(NotifyEmailType notifyEmailType) {
        this.mfaEmail = notifyEmailType;
    }

    public NotifyConfigurationType withMfaEmail(NotifyEmailType notifyEmailType) {
        this.mfaEmail = notifyEmailType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getFrom() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("From: ");
            stringBuilder2.append(getFrom());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getReplyTo() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ReplyTo: ");
            stringBuilder2.append(getReplyTo());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSourceArn() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SourceArn: ");
            stringBuilder2.append(getSourceArn());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getBlockEmail() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("BlockEmail: ");
            stringBuilder2.append(getBlockEmail());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getNoActionEmail() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("NoActionEmail: ");
            stringBuilder2.append(getNoActionEmail());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getMfaEmail() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MfaEmail: ");
            stringBuilder2.append(getMfaEmail());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((getFrom() == null ? 0 : getFrom().hashCode()) + 31) * 31) + (getReplyTo() == null ? 0 : getReplyTo().hashCode())) * 31) + (getSourceArn() == null ? 0 : getSourceArn().hashCode())) * 31) + (getBlockEmail() == null ? 0 : getBlockEmail().hashCode())) * 31) + (getNoActionEmail() == null ? 0 : getNoActionEmail().hashCode())) * 31;
        if (getMfaEmail() != null) {
            i = getMfaEmail().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NotifyConfigurationType)) {
            return false;
        }
        NotifyConfigurationType notifyConfigurationType = (NotifyConfigurationType) obj;
        if (((notifyConfigurationType.getFrom() == null ? 1 : 0) ^ (getFrom() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (notifyConfigurationType.getFrom() != null && !notifyConfigurationType.getFrom().equals(getFrom())) {
            return false;
        }
        if (((notifyConfigurationType.getReplyTo() == null ? 1 : 0) ^ (getReplyTo() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (notifyConfigurationType.getReplyTo() != null && !notifyConfigurationType.getReplyTo().equals(getReplyTo())) {
            return false;
        }
        if (((notifyConfigurationType.getSourceArn() == null ? 1 : 0) ^ (getSourceArn() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (notifyConfigurationType.getSourceArn() != null && !notifyConfigurationType.getSourceArn().equals(getSourceArn())) {
            return false;
        }
        if (((notifyConfigurationType.getBlockEmail() == null ? 1 : 0) ^ (getBlockEmail() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (notifyConfigurationType.getBlockEmail() != null && !notifyConfigurationType.getBlockEmail().equals(getBlockEmail())) {
            return false;
        }
        if (((notifyConfigurationType.getNoActionEmail() == null ? 1 : 0) ^ (getNoActionEmail() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (notifyConfigurationType.getNoActionEmail() != null && !notifyConfigurationType.getNoActionEmail().equals(getNoActionEmail())) {
            return false;
        }
        if (((notifyConfigurationType.getMfaEmail() == null ? 1 : 0) ^ (getMfaEmail() == null ? 1 : 0)) != 0) {
            return false;
        }
        return notifyConfigurationType.getMfaEmail() == null || notifyConfigurationType.getMfaEmail().equals(getMfaEmail()) != null;
    }
}
