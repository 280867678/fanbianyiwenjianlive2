package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class DescribeUserImportJobResult implements Serializable {
    private UserImportJobType userImportJob;

    public UserImportJobType getUserImportJob() {
        return this.userImportJob;
    }

    public void setUserImportJob(UserImportJobType userImportJobType) {
        this.userImportJob = userImportJobType;
    }

    public DescribeUserImportJobResult withUserImportJob(UserImportJobType userImportJobType) {
        this.userImportJob = userImportJobType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getUserImportJob() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserImportJob: ");
            stringBuilder2.append(getUserImportJob());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getUserImportJob() == null ? 0 : getUserImportJob().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeUserImportJobResult)) {
            return false;
        }
        DescribeUserImportJobResult describeUserImportJobResult = (DescribeUserImportJobResult) obj;
        if (((describeUserImportJobResult.getUserImportJob() == null ? 1 : 0) ^ (getUserImportJob() == null ? 1 : 0)) != 0) {
            return false;
        }
        return describeUserImportJobResult.getUserImportJob() == null || describeUserImportJobResult.getUserImportJob().equals(getUserImportJob()) != null;
    }
}
