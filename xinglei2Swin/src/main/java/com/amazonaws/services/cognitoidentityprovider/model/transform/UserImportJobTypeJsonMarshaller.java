package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UserImportJobType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

class UserImportJobTypeJsonMarshaller {
    private static UserImportJobTypeJsonMarshaller instance;

    UserImportJobTypeJsonMarshaller() {
    }

    public void marshall(UserImportJobType userImportJobType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (userImportJobType.getJobName() != null) {
            String jobName = userImportJobType.getJobName();
            awsJsonWriter.name("JobName");
            awsJsonWriter.value(jobName);
        }
        if (userImportJobType.getJobId() != null) {
            jobName = userImportJobType.getJobId();
            awsJsonWriter.name("JobId");
            awsJsonWriter.value(jobName);
        }
        if (userImportJobType.getUserPoolId() != null) {
            jobName = userImportJobType.getUserPoolId();
            awsJsonWriter.name("UserPoolId");
            awsJsonWriter.value(jobName);
        }
        if (userImportJobType.getPreSignedUrl() != null) {
            jobName = userImportJobType.getPreSignedUrl();
            awsJsonWriter.name("PreSignedUrl");
            awsJsonWriter.value(jobName);
        }
        if (userImportJobType.getCreationDate() != null) {
            Date creationDate = userImportJobType.getCreationDate();
            awsJsonWriter.name("CreationDate");
            awsJsonWriter.value(creationDate);
        }
        if (userImportJobType.getStartDate() != null) {
            creationDate = userImportJobType.getStartDate();
            awsJsonWriter.name("StartDate");
            awsJsonWriter.value(creationDate);
        }
        if (userImportJobType.getCompletionDate() != null) {
            creationDate = userImportJobType.getCompletionDate();
            awsJsonWriter.name("CompletionDate");
            awsJsonWriter.value(creationDate);
        }
        if (userImportJobType.getStatus() != null) {
            jobName = userImportJobType.getStatus();
            awsJsonWriter.name("Status");
            awsJsonWriter.value(jobName);
        }
        if (userImportJobType.getCloudWatchLogsRoleArn() != null) {
            jobName = userImportJobType.getCloudWatchLogsRoleArn();
            awsJsonWriter.name("CloudWatchLogsRoleArn");
            awsJsonWriter.value(jobName);
        }
        if (userImportJobType.getImportedUsers() != null) {
            Number importedUsers = userImportJobType.getImportedUsers();
            awsJsonWriter.name("ImportedUsers");
            awsJsonWriter.value(importedUsers);
        }
        if (userImportJobType.getSkippedUsers() != null) {
            importedUsers = userImportJobType.getSkippedUsers();
            awsJsonWriter.name("SkippedUsers");
            awsJsonWriter.value(importedUsers);
        }
        if (userImportJobType.getFailedUsers() != null) {
            importedUsers = userImportJobType.getFailedUsers();
            awsJsonWriter.name("FailedUsers");
            awsJsonWriter.value(importedUsers);
        }
        if (userImportJobType.getCompletionMessage() != null) {
            userImportJobType = userImportJobType.getCompletionMessage();
            awsJsonWriter.name("CompletionMessage");
            awsJsonWriter.value(userImportJobType);
        }
        awsJsonWriter.endObject();
    }

    public static UserImportJobTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new UserImportJobTypeJsonMarshaller();
        }
        return instance;
    }
}
