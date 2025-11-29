package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.GroupType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

/* loaded from: classes2.dex */
class GroupTypeJsonMarshaller {

    /* renamed from: a */
    private static GroupTypeJsonMarshaller f8017a;

    GroupTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64056a(GroupType groupType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (groupType.getGroupName() != null) {
            String groupName = groupType.getGroupName();
            awsJsonWriter.mo61786a("GroupName");
            awsJsonWriter.mo61781b(groupName);
        }
        if (groupType.getUserPoolId() != null) {
            String userPoolId = groupType.getUserPoolId();
            awsJsonWriter.mo61786a("UserPoolId");
            awsJsonWriter.mo61781b(userPoolId);
        }
        if (groupType.getDescription() != null) {
            String description = groupType.getDescription();
            awsJsonWriter.mo61786a("Description");
            awsJsonWriter.mo61781b(description);
        }
        if (groupType.getRoleArn() != null) {
            String roleArn = groupType.getRoleArn();
            awsJsonWriter.mo61786a("RoleArn");
            awsJsonWriter.mo61781b(roleArn);
        }
        if (groupType.getPrecedence() != null) {
            Integer precedence = groupType.getPrecedence();
            awsJsonWriter.mo61786a("Precedence");
            awsJsonWriter.mo61787a(precedence);
        }
        if (groupType.getLastModifiedDate() != null) {
            Date lastModifiedDate = groupType.getLastModifiedDate();
            awsJsonWriter.mo61786a("LastModifiedDate");
            awsJsonWriter.mo61784a(lastModifiedDate);
        }
        if (groupType.getCreationDate() != null) {
            Date creationDate = groupType.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static GroupTypeJsonMarshaller m64057a() {
        if (f8017a == null) {
            f8017a = new GroupTypeJsonMarshaller();
        }
        return f8017a;
    }
}
