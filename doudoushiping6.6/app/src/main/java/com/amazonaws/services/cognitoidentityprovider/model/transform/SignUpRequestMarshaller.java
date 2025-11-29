package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import com.amazonaws.services.cognitoidentityprovider.model.SignUpRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class SignUpRequestMarshaller implements Marshaller<Request<SignUpRequest>, SignUpRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<SignUpRequest> mo62079a(SignUpRequest signUpRequest) {
        if (signUpRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(signUpRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.SignUp");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (signUpRequest.getClientId() != null) {
                    String clientId = signUpRequest.getClientId();
                    a.mo61786a("ClientId");
                    a.mo61781b(clientId);
                }
                if (signUpRequest.getSecretHash() != null) {
                    String secretHash = signUpRequest.getSecretHash();
                    a.mo61786a("SecretHash");
                    a.mo61781b(secretHash);
                }
                if (signUpRequest.getUsername() != null) {
                    String username = signUpRequest.getUsername();
                    a.mo61786a("Username");
                    a.mo61781b(username);
                }
                if (signUpRequest.getPassword() != null) {
                    String password = signUpRequest.getPassword();
                    a.mo61786a("Password");
                    a.mo61781b(password);
                }
                if (signUpRequest.getUserAttributes() != null) {
                    List<AttributeType> userAttributes = signUpRequest.getUserAttributes();
                    a.mo61786a("UserAttributes");
                    a.mo61790a();
                    for (AttributeType attributeType : userAttributes) {
                        if (attributeType != null) {
                            AttributeTypeJsonMarshaller.m64225a().m64224a(attributeType, a);
                        }
                    }
                    a.mo61782b();
                }
                if (signUpRequest.getValidationData() != null) {
                    List<AttributeType> validationData = signUpRequest.getValidationData();
                    a.mo61786a("ValidationData");
                    a.mo61790a();
                    for (AttributeType attributeType2 : validationData) {
                        if (attributeType2 != null) {
                            AttributeTypeJsonMarshaller.m64225a().m64224a(attributeType2, a);
                        }
                    }
                    a.mo61782b();
                }
                if (signUpRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = signUpRequest.getAnalyticsMetadata();
                    a.mo61786a("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.m64232a().m64231a(analyticsMetadata, a);
                }
                if (signUpRequest.getUserContextData() != null) {
                    UserContextDataType userContextData = signUpRequest.getUserContextData();
                    a.mo61786a("UserContextData");
                    UserContextDataTypeJsonMarshaller.m63857a().m63856a(userContextData, a);
                }
                if (signUpRequest.getClientMetadata() != null) {
                    Map<String, String> clientMetadata = signUpRequest.getClientMetadata();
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
            throw new AmazonClientException("Invalid argument passed to marshall(SignUpRequest)");
        }
    }
}
