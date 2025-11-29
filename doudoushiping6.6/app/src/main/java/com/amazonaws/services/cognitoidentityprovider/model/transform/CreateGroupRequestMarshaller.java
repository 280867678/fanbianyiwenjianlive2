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

/* loaded from: classes2.dex */
public class CreateGroupRequestMarshaller implements Marshaller<Request<CreateGroupRequest>, CreateGroupRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<CreateGroupRequest> mo62079a(CreateGroupRequest createGroupRequest) {
        if (createGroupRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(createGroupRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.CreateGroup");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (createGroupRequest.getGroupName() != null) {
                    String groupName = createGroupRequest.getGroupName();
                    a.mo61786a("GroupName");
                    a.mo61781b(groupName);
                }
                if (createGroupRequest.getUserPoolId() != null) {
                    String userPoolId = createGroupRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (createGroupRequest.getDescription() != null) {
                    String description = createGroupRequest.getDescription();
                    a.mo61786a("Description");
                    a.mo61781b(description);
                }
                if (createGroupRequest.getRoleArn() != null) {
                    String roleArn = createGroupRequest.getRoleArn();
                    a.mo61786a("RoleArn");
                    a.mo61781b(roleArn);
                }
                if (createGroupRequest.getPrecedence() != null) {
                    Integer precedence = createGroupRequest.getPrecedence();
                    a.mo61786a("Precedence");
                    a.mo61787a(precedence);
                }
                a.mo61779d();
                a.mo61776g();
                String stringWriter2 = stringWriter.toString();
                byte[] bytes = stringWriter2.getBytes(StringUtils.f9201a);
                defaultRequest.mo66332a(new StringInputStream(stringWriter2));
                defaultRequest.mo66330a("Content-Length", Integer.toString(bytes.length));
                if (!defaultRequest.mo66326b().containsKey("Content-Type")) {
                    defaultRequest.mo66330a("Content-Type", "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (Throwable th) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + th.getMessage(), th);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(CreateGroupRequest)");
        }
    }
}
