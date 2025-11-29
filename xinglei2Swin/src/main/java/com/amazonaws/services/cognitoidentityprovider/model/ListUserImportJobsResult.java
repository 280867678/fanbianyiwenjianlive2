package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ListUserImportJobsResult implements Serializable {
    private String paginationToken;
    private List<UserImportJobType> userImportJobs;

    public List<UserImportJobType> getUserImportJobs() {
        return this.userImportJobs;
    }

    public void setUserImportJobs(Collection<UserImportJobType> collection) {
        if (collection == null) {
            this.userImportJobs = null;
        } else {
            this.userImportJobs = new ArrayList(collection);
        }
    }

    public ListUserImportJobsResult withUserImportJobs(UserImportJobType... userImportJobTypeArr) {
        if (getUserImportJobs() == null) {
            this.userImportJobs = new ArrayList(userImportJobTypeArr.length);
        }
        for (Object add : userImportJobTypeArr) {
            this.userImportJobs.add(add);
        }
        return this;
    }

    public ListUserImportJobsResult withUserImportJobs(Collection<UserImportJobType> collection) {
        setUserImportJobs(collection);
        return this;
    }

    public String getPaginationToken() {
        return this.paginationToken;
    }

    public void setPaginationToken(String str) {
        this.paginationToken = str;
    }

    public ListUserImportJobsResult withPaginationToken(String str) {
        this.paginationToken = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getUserImportJobs() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserImportJobs: ");
            stringBuilder2.append(getUserImportJobs());
            stringBuilder2.append(",");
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
        int hashCode = ((getUserImportJobs() == null ? 0 : getUserImportJobs().hashCode()) + 31) * 31;
        if (getPaginationToken() != null) {
            i = getPaginationToken().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListUserImportJobsResult)) {
            return false;
        }
        ListUserImportJobsResult listUserImportJobsResult = (ListUserImportJobsResult) obj;
        if (((listUserImportJobsResult.getUserImportJobs() == null ? 1 : 0) ^ (getUserImportJobs() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (listUserImportJobsResult.getUserImportJobs() != null && !listUserImportJobsResult.getUserImportJobs().equals(getUserImportJobs())) {
            return false;
        }
        if (((listUserImportJobsResult.getPaginationToken() == null ? 1 : 0) ^ (getPaginationToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        return listUserImportJobsResult.getPaginationToken() == null || listUserImportJobsResult.getPaginationToken().equals(getPaginationToken()) != null;
    }
}
