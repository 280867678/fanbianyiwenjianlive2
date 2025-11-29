package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListUserImportJobsRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer maxResults;
    private String paginationToken;
    private String userPoolId;

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public ListUserImportJobsRequest withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }

    public Integer getMaxResults() {
        return this.maxResults;
    }

    public void setMaxResults(Integer num) {
        this.maxResults = num;
    }

    public ListUserImportJobsRequest withMaxResults(Integer num) {
        this.maxResults = num;
        return this;
    }

    public String getPaginationToken() {
        return this.paginationToken;
    }

    public void setPaginationToken(String str) {
        this.paginationToken = str;
    }

    public ListUserImportJobsRequest withPaginationToken(String str) {
        this.paginationToken = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getUserPoolId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserPoolId: ");
            stringBuilder2.append(getUserPoolId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getMaxResults() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MaxResults: ");
            stringBuilder2.append(getMaxResults());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getPaginationToken() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PaginationToken: ");
            stringBuilder2.append(getPaginationToken());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((getUserPoolId() == null ? 0 : getUserPoolId().hashCode()) + 31) * 31) + (getMaxResults() == null ? 0 : getMaxResults().hashCode())) * 31;
        if (getPaginationToken() != null) {
            i = getPaginationToken().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListUserImportJobsRequest)) {
            return false;
        }
        ListUserImportJobsRequest listUserImportJobsRequest = (ListUserImportJobsRequest) obj;
        if (((listUserImportJobsRequest.getUserPoolId() == null ? 1 : 0) ^ (getUserPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (listUserImportJobsRequest.getUserPoolId() != null && !listUserImportJobsRequest.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if (((listUserImportJobsRequest.getMaxResults() == null ? 1 : 0) ^ (getMaxResults() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (listUserImportJobsRequest.getMaxResults() != null && !listUserImportJobsRequest.getMaxResults().equals(getMaxResults())) {
            return false;
        }
        if (((listUserImportJobsRequest.getPaginationToken() == null ? 1 : 0) ^ (getPaginationToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        return listUserImportJobsRequest.getPaginationToken() == null || listUserImportJobsRequest.getPaginationToken().equals(getPaginationToken()) != null;
    }
}
