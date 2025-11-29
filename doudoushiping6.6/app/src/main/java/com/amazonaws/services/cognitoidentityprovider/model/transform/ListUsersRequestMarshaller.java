package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ListUsersRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;

/* loaded from: classes2.dex */
public class ListUsersRequestMarshaller implements Marshaller<Request<ListUsersRequest>, ListUsersRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<ListUsersRequest> mo62079a(ListUsersRequest listUsersRequest) {
        if (listUsersRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(listUsersRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.ListUsers");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (listUsersRequest.getUserPoolId() != null) {
                    String userPoolId = listUsersRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (listUsersRequest.getAttributesToGet() != null) {
                    List<String> attributesToGet = listUsersRequest.getAttributesToGet();
                    a.mo61786a("AttributesToGet");
                    a.mo61790a();
                    for (String str : attributesToGet) {
                        if (str != null) {
                            a.mo61781b(str);
                        }
                    }
                    a.mo61782b();
                }
                if (listUsersRequest.getLimit() != null) {
                    Integer limit = listUsersRequest.getLimit();
                    a.mo61786a("Limit");
                    a.mo61787a(limit);
                }
                if (listUsersRequest.getPaginationToken() != null) {
                    String paginationToken = listUsersRequest.getPaginationToken();
                    a.mo61786a("PaginationToken");
                    a.mo61781b(paginationToken);
                }
                if (listUsersRequest.getFilter() != null) {
                    String filter = listUsersRequest.getFilter();
                    a.mo61786a("Filter");
                    a.mo61781b(filter);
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
            throw new AmazonClientException("Invalid argument passed to marshall(ListUsersRequest)");
        }
    }
}
