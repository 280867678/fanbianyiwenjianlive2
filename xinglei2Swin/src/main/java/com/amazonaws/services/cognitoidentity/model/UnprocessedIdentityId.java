package com.amazonaws.services.cognitoidentity.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class UnprocessedIdentityId implements Serializable {
    private String errorCode;
    private String identityId;

    public String getIdentityId() {
        return this.identityId;
    }

    public void setIdentityId(String str) {
        this.identityId = str;
    }

    public UnprocessedIdentityId withIdentityId(String str) {
        this.identityId = str;
        return this;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public UnprocessedIdentityId withErrorCode(String str) {
        this.errorCode = str;
        return this;
    }

    public void setErrorCode(ErrorCode errorCode) {
        this.errorCode = errorCode.toString();
    }

    public UnprocessedIdentityId withErrorCode(ErrorCode errorCode) {
        this.errorCode = errorCode.toString();
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getIdentityId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdentityId: ");
            stringBuilder2.append(getIdentityId());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getErrorCode() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ErrorCode: ");
            stringBuilder2.append(getErrorCode());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getIdentityId() == null ? 0 : getIdentityId().hashCode()) + 31) * 31;
        if (getErrorCode() != null) {
            i = getErrorCode().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UnprocessedIdentityId)) {
            return false;
        }
        UnprocessedIdentityId unprocessedIdentityId = (UnprocessedIdentityId) obj;
        if (((unprocessedIdentityId.getIdentityId() == null ? 1 : 0) ^ (getIdentityId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (unprocessedIdentityId.getIdentityId() != null && !unprocessedIdentityId.getIdentityId().equals(getIdentityId())) {
            return false;
        }
        if (((unprocessedIdentityId.getErrorCode() == null ? 1 : 0) ^ (getErrorCode() == null ? 1 : 0)) != 0) {
            return false;
        }
        return unprocessedIdentityId.getErrorCode() == null || unprocessedIdentityId.getErrorCode().equals(getErrorCode()) != null;
    }
}
