package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.ListIdentitiesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class ListIdentitiesRequestMarshaller implements Marshaller<Request<ListIdentitiesRequest>, ListIdentitiesRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<ListIdentitiesRequest> mo62079a(ListIdentitiesRequest listIdentitiesRequest) {
        if (listIdentitiesRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(listIdentitiesRequest, "AmazonCognitoIdentity");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityService.ListIdentities");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (listIdentitiesRequest.getIdentityPoolId() != null) {
                    String identityPoolId = listIdentitiesRequest.getIdentityPoolId();
                    a.mo61786a("IdentityPoolId");
                    a.mo61781b(identityPoolId);
                }
                if (listIdentitiesRequest.getMaxResults() != null) {
                    Integer maxResults = listIdentitiesRequest.getMaxResults();
                    a.mo61786a("MaxResults");
                    a.mo61787a(maxResults);
                }
                if (listIdentitiesRequest.getNextToken() != null) {
                    String nextToken = listIdentitiesRequest.getNextToken();
                    a.mo61786a("NextToken");
                    a.mo61781b(nextToken);
                }
                if (listIdentitiesRequest.getHideDisabled() != null) {
                    Boolean hideDisabled = listIdentitiesRequest.getHideDisabled();
                    a.mo61786a("HideDisabled");
                    a.mo61783a(hideDisabled.booleanValue());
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
            throw new AmazonClientException("Invalid argument passed to marshall(ListIdentitiesRequest)");
        }
    }
}
