package com.slzhibo.library.model;

public class HJProductKeyEntity {
    public String accessKey;
    public String endPoint;
    public String expiration;
    public String secretKey;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HJProductKeyEntity{accessKey='");
        stringBuilder.append(this.accessKey);
        stringBuilder.append('\'');
        stringBuilder.append(", secretKey='");
        stringBuilder.append(this.secretKey);
        stringBuilder.append('\'');
        stringBuilder.append(", endPoint='");
        stringBuilder.append(this.endPoint);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
