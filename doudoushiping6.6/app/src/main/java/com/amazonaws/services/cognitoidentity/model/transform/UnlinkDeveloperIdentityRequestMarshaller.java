package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.UnlinkDeveloperIdentityRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class UnlinkDeveloperIdentityRequestMarshaller implements Marshaller<Request<UnlinkDeveloperIdentityRequest>, UnlinkDeveloperIdentityRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<UnlinkDeveloperIdentityRequest> mo62079a(UnlinkDeveloperIdentityRequest unlinkDeveloperIdentityRequest) {
        if (unlinkDeveloperIdentityRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(unlinkDeveloperIdentityRequest, "AmazonCognitoIdentity");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityService.UnlinkDeveloperIdentity");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (unlinkDeveloperIdentityRequest.getIdentityId() != null) {
                    String identityId = unlinkDeveloperIdentityRequest.getIdentityId();
                    a.mo61786a("IdentityId");
                    a.mo61781b(identityId);
                }
                if (unlinkDeveloperIdentityRequest.getIdentityPoolId() != null) {
                    String identityPoolId = unlinkDeveloperIdentityRequest.getIdentityPoolId();
                    a.mo61786a("IdentityPoolId");
                    a.mo61781b(identityPoolId);
                }
                if (unlinkDeveloperIdentityRequest.getDeveloperProviderName() != null) {
                    String developerProviderName = unlinkDeveloperIdentityRequest.getDeveloperProviderName();
                    a.mo61786a("DeveloperProviderName");
                    a.mo61781b(developerProviderName);
                }
                if (unlinkDeveloperIdentityRequest.getDeveloperUserIdentifier() != null) {
                    String developerUserIdentifier = unlinkDeveloperIdentityRequest.getDeveloperUserIdentifier();
                    a.mo61786a("DeveloperUserIdentifier");
                    a.mo61781b(developerUserIdentifier);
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
            throw new AmazonClientException("Invalid argument passed to marshall(UnlinkDeveloperIdentityRequest)");
        }
    }
}
