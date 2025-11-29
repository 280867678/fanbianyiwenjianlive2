package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ListIdentityProvidersRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class ListIdentityProvidersRequestMarshaller implements Marshaller<Request<ListIdentityProvidersRequest>, ListIdentityProvidersRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<ListIdentityProvidersRequest> mo62079a(ListIdentityProvidersRequest listIdentityProvidersRequest) {
        if (listIdentityProvidersRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(listIdentityProvidersRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.ListIdentityProviders");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (listIdentityProvidersRequest.getUserPoolId() != null) {
                    String userPoolId = listIdentityProvidersRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (listIdentityProvidersRequest.getMaxResults() != null) {
                    Integer maxResults = listIdentityProvidersRequest.getMaxResults();
                    a.mo61786a("MaxResults");
                    a.mo61787a(maxResults);
                }
                if (listIdentityProvidersRequest.getNextToken() != null) {
                    String nextToken = listIdentityProvidersRequest.getNextToken();
                    a.mo61786a("NextToken");
                    a.mo61781b(nextToken);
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
            throw new AmazonClientException("Invalid argument passed to marshall(ListIdentityProvidersRequest)");
        }
    }
}
