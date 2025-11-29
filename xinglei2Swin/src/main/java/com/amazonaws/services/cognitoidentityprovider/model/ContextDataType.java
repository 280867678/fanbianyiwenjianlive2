package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ContextDataType implements Serializable {
    private String encodedData;
    private List<HttpHeader> httpHeaders;
    private String ipAddress;
    private String serverName;
    private String serverPath;

    public String getIpAddress() {
        return this.ipAddress;
    }

    public void setIpAddress(String str) {
        this.ipAddress = str;
    }

    public ContextDataType withIpAddress(String str) {
        this.ipAddress = str;
        return this;
    }

    public String getServerName() {
        return this.serverName;
    }

    public void setServerName(String str) {
        this.serverName = str;
    }

    public ContextDataType withServerName(String str) {
        this.serverName = str;
        return this;
    }

    public String getServerPath() {
        return this.serverPath;
    }

    public void setServerPath(String str) {
        this.serverPath = str;
    }

    public ContextDataType withServerPath(String str) {
        this.serverPath = str;
        return this;
    }

    public List<HttpHeader> getHttpHeaders() {
        return this.httpHeaders;
    }

    public void setHttpHeaders(Collection<HttpHeader> collection) {
        if (collection == null) {
            this.httpHeaders = null;
        } else {
            this.httpHeaders = new ArrayList(collection);
        }
    }

    public ContextDataType withHttpHeaders(HttpHeader... httpHeaderArr) {
        if (getHttpHeaders() == null) {
            this.httpHeaders = new ArrayList(httpHeaderArr.length);
        }
        for (Object add : httpHeaderArr) {
            this.httpHeaders.add(add);
        }
        return this;
    }

    public ContextDataType withHttpHeaders(Collection<HttpHeader> collection) {
        setHttpHeaders(collection);
        return this;
    }

    public String getEncodedData() {
        return this.encodedData;
    }

    public void setEncodedData(String str) {
        this.encodedData = str;
    }

    public ContextDataType withEncodedData(String str) {
        this.encodedData = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getIpAddress() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IpAddress: ");
            stringBuilder2.append(getIpAddress());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getServerName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ServerName: ");
            stringBuilder2.append(getServerName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getServerPath() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ServerPath: ");
            stringBuilder2.append(getServerPath());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getHttpHeaders() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("HttpHeaders: ");
            stringBuilder2.append(getHttpHeaders());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEncodedData() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EncodedData: ");
            stringBuilder2.append(getEncodedData());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((getIpAddress() == null ? 0 : getIpAddress().hashCode()) + 31) * 31) + (getServerName() == null ? 0 : getServerName().hashCode())) * 31) + (getServerPath() == null ? 0 : getServerPath().hashCode())) * 31) + (getHttpHeaders() == null ? 0 : getHttpHeaders().hashCode())) * 31;
        if (getEncodedData() != null) {
            i = getEncodedData().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ContextDataType)) {
            return false;
        }
        ContextDataType contextDataType = (ContextDataType) obj;
        if (((contextDataType.getIpAddress() == null ? 1 : 0) ^ (getIpAddress() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (contextDataType.getIpAddress() != null && !contextDataType.getIpAddress().equals(getIpAddress())) {
            return false;
        }
        if (((contextDataType.getServerName() == null ? 1 : 0) ^ (getServerName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (contextDataType.getServerName() != null && !contextDataType.getServerName().equals(getServerName())) {
            return false;
        }
        if (((contextDataType.getServerPath() == null ? 1 : 0) ^ (getServerPath() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (contextDataType.getServerPath() != null && !contextDataType.getServerPath().equals(getServerPath())) {
            return false;
        }
        if (((contextDataType.getHttpHeaders() == null ? 1 : 0) ^ (getHttpHeaders() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (contextDataType.getHttpHeaders() != null && !contextDataType.getHttpHeaders().equals(getHttpHeaders())) {
            return false;
        }
        if (((contextDataType.getEncodedData() == null ? 1 : 0) ^ (getEncodedData() == null ? 1 : 0)) != 0) {
            return false;
        }
        return contextDataType.getEncodedData() == null || contextDataType.getEncodedData().equals(getEncodedData()) != null;
    }
}
