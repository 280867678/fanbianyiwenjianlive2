package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.GetIdRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map;

/* loaded from: classes2.dex */
public class GetIdRequestMarshaller implements Marshaller<Request<GetIdRequest>, GetIdRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<GetIdRequest> mo62079a(GetIdRequest getIdRequest) {
        if (getIdRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(getIdRequest, "AmazonCognitoIdentity");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityService.GetId");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (getIdRequest.getAccountId() != null) {
                    String accountId = getIdRequest.getAccountId();
                    a.mo61786a("AccountId");
                    a.mo61781b(accountId);
                }
                if (getIdRequest.getIdentityPoolId() != null) {
                    String identityPoolId = getIdRequest.getIdentityPoolId();
                    a.mo61786a("IdentityPoolId");
                    a.mo61781b(identityPoolId);
                }
                if (getIdRequest.getLogins() != null) {
                    Map<String, String> logins = getIdRequest.getLogins();
                    a.mo61786a("Logins");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry : logins.entrySet()) {
                        String value = entry.getValue();
                        if (value != null) {
                            a.mo61786a(entry.getKey());
                            a.mo61781b(value);
                        }
                    }
                    a.mo61779d();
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
            throw new AmazonClientException("Invalid argument passed to marshall(GetIdRequest)");
        }
    }
}
