package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserAttributesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class UpdateUserAttributesRequestMarshaller implements Marshaller<Request<UpdateUserAttributesRequest>, UpdateUserAttributesRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<UpdateUserAttributesRequest> mo62079a(UpdateUserAttributesRequest updateUserAttributesRequest) {
        if (updateUserAttributesRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(updateUserAttributesRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateUserAttributes");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (updateUserAttributesRequest.getUserAttributes() != null) {
                    List<AttributeType> userAttributes = updateUserAttributesRequest.getUserAttributes();
                    a.mo61786a("UserAttributes");
                    a.mo61790a();
                    for (AttributeType attributeType : userAttributes) {
                        if (attributeType != null) {
                            AttributeTypeJsonMarshaller.m64225a().m64224a(attributeType, a);
                        }
                    }
                    a.mo61782b();
                }
                if (updateUserAttributesRequest.getAccessToken() != null) {
                    String accessToken = updateUserAttributesRequest.getAccessToken();
                    a.mo61786a("AccessToken");
                    a.mo61781b(accessToken);
                }
                if (updateUserAttributesRequest.getClientMetadata() != null) {
                    Map<String, String> clientMetadata = updateUserAttributesRequest.getClientMetadata();
                    a.mo61786a("ClientMetadata");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry : clientMetadata.entrySet()) {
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
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateUserAttributesRequest)");
        }
    }
}
