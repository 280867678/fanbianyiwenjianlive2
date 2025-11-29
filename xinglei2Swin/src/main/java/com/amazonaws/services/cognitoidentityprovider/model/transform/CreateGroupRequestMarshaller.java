package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.CreateGroupRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class CreateGroupRequestMarshaller implements Marshaller<Request<CreateGroupRequest>, CreateGroupRequest> {
    public Request<CreateGroupRequest> marshall(CreateGroupRequest createGroupRequest) {
        if (createGroupRequest != null) {
            Request<CreateGroupRequest> defaultRequest = new DefaultRequest(createGroupRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.CreateGroup");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String groupName;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (createGroupRequest.getGroupName() != null) {
                    groupName = createGroupRequest.getGroupName();
                    jsonWriter.name("GroupName");
                    jsonWriter.value(groupName);
                }
                if (createGroupRequest.getUserPoolId() != null) {
                    groupName = createGroupRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(groupName);
                }
                if (createGroupRequest.getDescription() != null) {
                    groupName = createGroupRequest.getDescription();
                    jsonWriter.name("Description");
                    jsonWriter.value(groupName);
                }
                if (createGroupRequest.getRoleArn() != null) {
                    groupName = createGroupRequest.getRoleArn();
                    jsonWriter.name("RoleArn");
                    jsonWriter.value(groupName);
                }
                if (createGroupRequest.getPrecedence() != null) {
                    createGroupRequest = createGroupRequest.getPrecedence();
                    jsonWriter.name("Precedence");
                    jsonWriter.value(createGroupRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                createGroupRequest = stringWriter.toString();
                byte[] bytes = createGroupRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(createGroupRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (CreateGroupRequest createGroupRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(createGroupRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), createGroupRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(CreateGroupRequest)");
        }
    }
}
