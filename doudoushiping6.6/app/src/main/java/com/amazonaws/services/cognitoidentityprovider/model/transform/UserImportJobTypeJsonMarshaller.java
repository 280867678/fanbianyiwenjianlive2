package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UserImportJobType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

/* loaded from: classes2.dex */
class UserImportJobTypeJsonMarshaller {

    /* renamed from: a */
    private static UserImportJobTypeJsonMarshaller f8103a;

    UserImportJobTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63852a(UserImportJobType userImportJobType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (userImportJobType.getJobName() != null) {
            String jobName = userImportJobType.getJobName();
            awsJsonWriter.mo61786a("JobName");
            awsJsonWriter.mo61781b(jobName);
        }
        if (userImportJobType.getJobId() != null) {
            String jobId = userImportJobType.getJobId();
            awsJsonWriter.mo61786a("JobId");
            awsJsonWriter.mo61781b(jobId);
        }
        if (userImportJobType.getUserPoolId() != null) {
            String userPoolId = userImportJobType.getUserPoolId();
            awsJsonWriter.mo61786a("UserPoolId");
            awsJsonWriter.mo61781b(userPoolId);
        }
        if (userImportJobType.getPreSignedUrl() != null) {
            String preSignedUrl = userImportJobType.getPreSignedUrl();
            awsJsonWriter.mo61786a("PreSignedUrl");
            awsJsonWriter.mo61781b(preSignedUrl);
        }
        if (userImportJobType.getCreationDate() != null) {
            Date creationDate = userImportJobType.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        if (userImportJobType.getStartDate() != null) {
            Date startDate = userImportJobType.getStartDate();
            awsJsonWriter.mo61786a("StartDate");
            awsJsonWriter.mo61784a(startDate);
        }
        if (userImportJobType.getCompletionDate() != null) {
            Date completionDate = userImportJobType.getCompletionDate();
            awsJsonWriter.mo61786a("CompletionDate");
            awsJsonWriter.mo61784a(completionDate);
        }
        if (userImportJobType.getStatus() != null) {
            String status = userImportJobType.getStatus();
            awsJsonWriter.mo61786a("Status");
            awsJsonWriter.mo61781b(status);
        }
        if (userImportJobType.getCloudWatchLogsRoleArn() != null) {
            String cloudWatchLogsRoleArn = userImportJobType.getCloudWatchLogsRoleArn();
            awsJsonWriter.mo61786a("CloudWatchLogsRoleArn");
            awsJsonWriter.mo61781b(cloudWatchLogsRoleArn);
        }
        if (userImportJobType.getImportedUsers() != null) {
            Long importedUsers = userImportJobType.getImportedUsers();
            awsJsonWriter.mo61786a("ImportedUsers");
            awsJsonWriter.mo61787a(importedUsers);
        }
        if (userImportJobType.getSkippedUsers() != null) {
            Long skippedUsers = userImportJobType.getSkippedUsers();
            awsJsonWriter.mo61786a("SkippedUsers");
            awsJsonWriter.mo61787a(skippedUsers);
        }
        if (userImportJobType.getFailedUsers() != null) {
            Long failedUsers = userImportJobType.getFailedUsers();
            awsJsonWriter.mo61786a("FailedUsers");
            awsJsonWriter.mo61787a(failedUsers);
        }
        if (userImportJobType.getCompletionMessage() != null) {
            String completionMessage = userImportJobType.getCompletionMessage();
            awsJsonWriter.mo61786a("CompletionMessage");
            awsJsonWriter.mo61781b(completionMessage);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UserImportJobTypeJsonMarshaller m63853a() {
        if (f8103a == null) {
            f8103a = new UserImportJobTypeJsonMarshaller();
        }
        return f8103a;
    }
}
