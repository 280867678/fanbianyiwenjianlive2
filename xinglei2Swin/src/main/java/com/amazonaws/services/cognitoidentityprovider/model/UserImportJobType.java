package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.Date;

public class UserImportJobType implements Serializable {
    private String cloudWatchLogsRoleArn;
    private Date completionDate;
    private String completionMessage;
    private Date creationDate;
    private Long failedUsers;
    private Long importedUsers;
    private String jobId;
    private String jobName;
    private String preSignedUrl;
    private Long skippedUsers;
    private Date startDate;
    private String status;
    private String userPoolId;

    public String getJobName() {
        return this.jobName;
    }

    public void setJobName(String str) {
        this.jobName = str;
    }

    public UserImportJobType withJobName(String str) {
        this.jobName = str;
        return this;
    }

    public String getJobId() {
        return this.jobId;
    }

    public void setJobId(String str) {
        this.jobId = str;
    }

    public UserImportJobType withJobId(String str) {
        this.jobId = str;
        return this;
    }

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public UserImportJobType withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }

    public String getPreSignedUrl() {
        return this.preSignedUrl;
    }

    public void setPreSignedUrl(String str) {
        this.preSignedUrl = str;
    }

    public UserImportJobType withPreSignedUrl(String str) {
        this.preSignedUrl = str;
        return this;
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    public void setCreationDate(Date date) {
        this.creationDate = date;
    }

    public UserImportJobType withCreationDate(Date date) {
        this.creationDate = date;
        return this;
    }

    public Date getStartDate() {
        return this.startDate;
    }

    public void setStartDate(Date date) {
        this.startDate = date;
    }

    public UserImportJobType withStartDate(Date date) {
        this.startDate = date;
        return this;
    }

    public Date getCompletionDate() {
        return this.completionDate;
    }

    public void setCompletionDate(Date date) {
        this.completionDate = date;
    }

    public UserImportJobType withCompletionDate(Date date) {
        this.completionDate = date;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public UserImportJobType withStatus(String str) {
        this.status = str;
        return this;
    }

    public void setStatus(UserImportJobStatusType userImportJobStatusType) {
        this.status = userImportJobStatusType.toString();
    }

    public UserImportJobType withStatus(UserImportJobStatusType userImportJobStatusType) {
        this.status = userImportJobStatusType.toString();
        return this;
    }

    public String getCloudWatchLogsRoleArn() {
        return this.cloudWatchLogsRoleArn;
    }

    public void setCloudWatchLogsRoleArn(String str) {
        this.cloudWatchLogsRoleArn = str;
    }

    public UserImportJobType withCloudWatchLogsRoleArn(String str) {
        this.cloudWatchLogsRoleArn = str;
        return this;
    }

    public Long getImportedUsers() {
        return this.importedUsers;
    }

    public void setImportedUsers(Long l) {
        this.importedUsers = l;
    }

    public UserImportJobType withImportedUsers(Long l) {
        this.importedUsers = l;
        return this;
    }

    public Long getSkippedUsers() {
        return this.skippedUsers;
    }

    public void setSkippedUsers(Long l) {
        this.skippedUsers = l;
    }

    public UserImportJobType withSkippedUsers(Long l) {
        this.skippedUsers = l;
        return this;
    }

    public Long getFailedUsers() {
        return this.failedUsers;
    }

    public void setFailedUsers(Long l) {
        this.failedUsers = l;
    }

    public UserImportJobType withFailedUsers(Long l) {
        this.failedUsers = l;
        return this;
    }

    public String getCompletionMessage() {
        return this.completionMessage;
    }

    public void setCompletionMessage(String str) {
        this.completionMessage = str;
    }

    public UserImportJobType withCompletionMessage(String str) {
        this.completionMessage = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getJobName() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("JobName: ");
            stringBuilder2.append(getJobName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getJobId() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("JobId: ");
            stringBuilder2.append(getJobId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUserPoolId() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserPoolId: ");
            stringBuilder2.append(getUserPoolId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getPreSignedUrl() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PreSignedUrl: ");
            stringBuilder2.append(getPreSignedUrl());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCreationDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CreationDate: ");
            stringBuilder2.append(getCreationDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getStartDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("StartDate: ");
            stringBuilder2.append(getStartDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCompletionDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CompletionDate: ");
            stringBuilder2.append(getCompletionDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getStatus() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Status: ");
            stringBuilder2.append(getStatus());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCloudWatchLogsRoleArn() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CloudWatchLogsRoleArn: ");
            stringBuilder2.append(getCloudWatchLogsRoleArn());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getImportedUsers() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ImportedUsers: ");
            stringBuilder2.append(getImportedUsers());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSkippedUsers() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SkippedUsers: ");
            stringBuilder2.append(getSkippedUsers());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getFailedUsers() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("FailedUsers: ");
            stringBuilder2.append(getFailedUsers());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCompletionMessage() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CompletionMessage: ");
            stringBuilder2.append(getCompletionMessage());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((((((((((((((((getJobName() == null ? 0 : getJobName().hashCode()) + 31) * 31) + (getJobId() == null ? 0 : getJobId().hashCode())) * 31) + (getUserPoolId() == null ? 0 : getUserPoolId().hashCode())) * 31) + (getPreSignedUrl() == null ? 0 : getPreSignedUrl().hashCode())) * 31) + (getCreationDate() == null ? 0 : getCreationDate().hashCode())) * 31) + (getStartDate() == null ? 0 : getStartDate().hashCode())) * 31) + (getCompletionDate() == null ? 0 : getCompletionDate().hashCode())) * 31) + (getStatus() == null ? 0 : getStatus().hashCode())) * 31) + (getCloudWatchLogsRoleArn() == null ? 0 : getCloudWatchLogsRoleArn().hashCode())) * 31) + (getImportedUsers() == null ? 0 : getImportedUsers().hashCode())) * 31) + (getSkippedUsers() == null ? 0 : getSkippedUsers().hashCode())) * 31) + (getFailedUsers() == null ? 0 : getFailedUsers().hashCode())) * 31;
        if (getCompletionMessage() != null) {
            i = getCompletionMessage().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UserImportJobType)) {
            return false;
        }
        UserImportJobType userImportJobType = (UserImportJobType) obj;
        if (((userImportJobType.getJobName() == null ? 1 : 0) ^ (getJobName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getJobName() != null && !userImportJobType.getJobName().equals(getJobName())) {
            return false;
        }
        if (((userImportJobType.getJobId() == null ? 1 : 0) ^ (getJobId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getJobId() != null && !userImportJobType.getJobId().equals(getJobId())) {
            return false;
        }
        if (((userImportJobType.getUserPoolId() == null ? 1 : 0) ^ (getUserPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getUserPoolId() != null && !userImportJobType.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if (((userImportJobType.getPreSignedUrl() == null ? 1 : 0) ^ (getPreSignedUrl() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getPreSignedUrl() != null && !userImportJobType.getPreSignedUrl().equals(getPreSignedUrl())) {
            return false;
        }
        if (((userImportJobType.getCreationDate() == null ? 1 : 0) ^ (getCreationDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getCreationDate() != null && !userImportJobType.getCreationDate().equals(getCreationDate())) {
            return false;
        }
        if (((userImportJobType.getStartDate() == null ? 1 : 0) ^ (getStartDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getStartDate() != null && !userImportJobType.getStartDate().equals(getStartDate())) {
            return false;
        }
        if (((userImportJobType.getCompletionDate() == null ? 1 : 0) ^ (getCompletionDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getCompletionDate() != null && !userImportJobType.getCompletionDate().equals(getCompletionDate())) {
            return false;
        }
        if (((userImportJobType.getStatus() == null ? 1 : 0) ^ (getStatus() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getStatus() != null && !userImportJobType.getStatus().equals(getStatus())) {
            return false;
        }
        if (((userImportJobType.getCloudWatchLogsRoleArn() == null ? 1 : 0) ^ (getCloudWatchLogsRoleArn() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getCloudWatchLogsRoleArn() != null && !userImportJobType.getCloudWatchLogsRoleArn().equals(getCloudWatchLogsRoleArn())) {
            return false;
        }
        if (((userImportJobType.getImportedUsers() == null ? 1 : 0) ^ (getImportedUsers() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getImportedUsers() != null && !userImportJobType.getImportedUsers().equals(getImportedUsers())) {
            return false;
        }
        if (((userImportJobType.getSkippedUsers() == null ? 1 : 0) ^ (getSkippedUsers() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getSkippedUsers() != null && !userImportJobType.getSkippedUsers().equals(getSkippedUsers())) {
            return false;
        }
        if (((userImportJobType.getFailedUsers() == null ? 1 : 0) ^ (getFailedUsers() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (userImportJobType.getFailedUsers() != null && !userImportJobType.getFailedUsers().equals(getFailedUsers())) {
            return false;
        }
        if (((userImportJobType.getCompletionMessage() == null ? 1 : 0) ^ (getCompletionMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        return userImportJobType.getCompletionMessage() == null || userImportJobType.getCompletionMessage().equals(getCompletionMessage()) != null;
    }
}
