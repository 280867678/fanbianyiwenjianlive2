package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class DescribeUserPoolClientResult implements Serializable {
    private UserPoolClientType userPoolClient;

    public UserPoolClientType getUserPoolClient() {
        return this.userPoolClient;
    }

    public void setUserPoolClient(UserPoolClientType userPoolClientType) {
        this.userPoolClient = userPoolClientType;
    }

    public DescribeUserPoolClientResult withUserPoolClient(UserPoolClientType userPoolClientType) {
        this.userPoolClient = userPoolClientType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getUserPoolClient() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserPoolClient: ");
            stringBuilder2.append(getUserPoolClient());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getUserPoolClient() == null ? 0 : getUserPoolClient().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeUserPoolClientResult)) {
            return false;
        }
        DescribeUserPoolClientResult describeUserPoolClientResult = (DescribeUserPoolClientResult) obj;
        if (((describeUserPoolClientResult.getUserPoolClient() == null ? 1 : 0) ^ (getUserPoolClient() == null ? 1 : 0)) != 0) {
            return false;
        }
        return describeUserPoolClientResult.getUserPoolClient() == null || describeUserPoolClientResult.getUserPoolClient().equals(getUserPoolClient()) != null;
    }
}
