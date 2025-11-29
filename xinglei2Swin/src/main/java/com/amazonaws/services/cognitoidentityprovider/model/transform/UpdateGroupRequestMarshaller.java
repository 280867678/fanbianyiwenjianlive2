package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateGroupRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class UpdateGroupRequestMarshaller implements Marshaller<Request<UpdateGroupRequest>, UpdateGroupRequest> {
    public Request<UpdateGroupRequest> marshall(UpdateGroupRequest updateGroupRequest) {
        if (updateGroupRequest != null) {
            Request<UpdateGroupRequest> defaultRequest = new DefaultRequest(updateGroupRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateGroup");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String groupName;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (updateGroupRequest.getGroupName() != null) {
                    groupName = updateGroupRequest.getGroupName();
                    jsonWriter.name("GroupName");
                    jsonWriter.value(groupName);
                }
                if (updateGroupRequest.getUserPoolId() != null) {
                    groupName = updateGroupRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(groupName);
                }
                if (updateGroupRequest.getDescription() != null) {
                    groupName = updateGroupRequest.getDescription();
                    jsonWriter.name("Description");
                    jsonWriter.value(groupName);
                }
                if (updateGroupRequest.getRoleArn() != null) {
                    groupName = updateGroupRequest.getRoleArn();
                    jsonWriter.name("RoleArn");
                    jsonWriter.value(groupName);
                }
                if (updateGroupRequest.getPrecedence() != null) {
                    updateGroupRequest = updateGroupRequest.getPrecedence();
                    jsonWriter.name("Precedence");
                    jsonWriter.value(updateGroupRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                updateGroupRequest = stringWriter.toString();
                byte[] bytes = updateGroupRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(updateGroupRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (UpdateGroupRequest updateGroupRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(updateGroupRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), updateGroupRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateGroupRequest)");
        }
    }
}
