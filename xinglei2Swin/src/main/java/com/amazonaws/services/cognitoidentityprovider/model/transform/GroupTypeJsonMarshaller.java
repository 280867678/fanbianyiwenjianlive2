package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.GroupType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

class GroupTypeJsonMarshaller {
    private static GroupTypeJsonMarshaller instance;

    GroupTypeJsonMarshaller() {
    }

    public void marshall(GroupType groupType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (groupType.getGroupName() != null) {
            String groupName = groupType.getGroupName();
            awsJsonWriter.name("GroupName");
            awsJsonWriter.value(groupName);
        }
        if (groupType.getUserPoolId() != null) {
            groupName = groupType.getUserPoolId();
            awsJsonWriter.name("UserPoolId");
            awsJsonWriter.value(groupName);
        }
        if (groupType.getDescription() != null) {
            groupName = groupType.getDescription();
            awsJsonWriter.name("Description");
            awsJsonWriter.value(groupName);
        }
        if (groupType.getRoleArn() != null) {
            groupName = groupType.getRoleArn();
            awsJsonWriter.name("RoleArn");
            awsJsonWriter.value(groupName);
        }
        if (groupType.getPrecedence() != null) {
            Number precedence = groupType.getPrecedence();
            awsJsonWriter.name("Precedence");
            awsJsonWriter.value(precedence);
        }
        if (groupType.getLastModifiedDate() != null) {
            Date lastModifiedDate = groupType.getLastModifiedDate();
            awsJsonWriter.name("LastModifiedDate");
            awsJsonWriter.value(lastModifiedDate);
        }
        if (groupType.getCreationDate() != null) {
            groupType = groupType.getCreationDate();
            awsJsonWriter.name("CreationDate");
            awsJsonWriter.value(groupType);
        }
        awsJsonWriter.endObject();
    }

    public static GroupTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new GroupTypeJsonMarshaller();
        }
        return instance;
    }
}
