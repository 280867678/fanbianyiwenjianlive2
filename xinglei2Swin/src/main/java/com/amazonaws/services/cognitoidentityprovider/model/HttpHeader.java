package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class HttpHeader implements Serializable {
    private String headerName;
    private String headerValue;

    public String getHeaderName() {
        return this.headerName;
    }

    public void setHeaderName(String str) {
        this.headerName = str;
    }

    public HttpHeader withHeaderName(String str) {
        this.headerName = str;
        return this;
    }

    public String getHeaderValue() {
        return this.headerValue;
    }

    public void setHeaderValue(String str) {
        this.headerValue = str;
    }

    public HttpHeader withHeaderValue(String str) {
        this.headerValue = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getHeaderName() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("headerName: ");
            stringBuilder2.append(getHeaderName());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getHeaderValue() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("headerValue: ");
            stringBuilder2.append(getHeaderValue());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getHeaderName() == null ? 0 : getHeaderName().hashCode()) + 31) * 31;
        if (getHeaderValue() != null) {
            i = getHeaderValue().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof HttpHeader)) {
            return false;
        }
        HttpHeader httpHeader = (HttpHeader) obj;
        if (((httpHeader.getHeaderName() == null ? 1 : 0) ^ (getHeaderName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (httpHeader.getHeaderName() != null && !httpHeader.getHeaderName().equals(getHeaderName())) {
            return false;
        }
        if (((httpHeader.getHeaderValue() == null ? 1 : 0) ^ (getHeaderValue() == null ? 1 : 0)) != 0) {
            return false;
        }
        return httpHeader.getHeaderValue() == null || httpHeader.getHeaderValue().equals(getHeaderValue()) != null;
    }
}
