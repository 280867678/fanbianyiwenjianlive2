package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.InitiateAuthRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map;

/* loaded from: classes2.dex */
public class InitiateAuthRequestMarshaller implements Marshaller<Request<InitiateAuthRequest>, InitiateAuthRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<InitiateAuthRequest> mo62079a(InitiateAuthRequest initiateAuthRequest) {
        if (initiateAuthRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(initiateAuthRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.InitiateAuth");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (initiateAuthRequest.getAuthFlow() != null) {
                    String authFlow = initiateAuthRequest.getAuthFlow();
                    a.mo61786a("AuthFlow");
                    a.mo61781b(authFlow);
                }
                if (initiateAuthRequest.getAuthParameters() != null) {
                    Map<String, String> authParameters = initiateAuthRequest.getAuthParameters();
                    a.mo61786a("AuthParameters");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry : authParameters.entrySet()) {
                        String value = entry.getValue();
                        if (value != null) {
                            a.mo61786a(entry.getKey());
                            a.mo61781b(value);
                        }
                    }
                    a.mo61779d();
                }
                if (initiateAuthRequest.getClientMetadata() != null) {
                    Map<String, String> clientMetadata = initiateAuthRequest.getClientMetadata();
                    a.mo61786a("ClientMetadata");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry2 : clientMetadata.entrySet()) {
                        String value2 = entry2.getValue();
                        if (value2 != null) {
                            a.mo61786a(entry2.getKey());
                            a.mo61781b(value2);
                        }
                    }
                    a.mo61779d();
                }
                if (initiateAuthRequest.getClientId() != null) {
                    String clientId = initiateAuthRequest.getClientId();
                    a.mo61786a("ClientId");
                    a.mo61781b(clientId);
                }
                if (initiateAuthRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = initiateAuthRequest.getAnalyticsMetadata();
                    a.mo61786a("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.m64232a().m64231a(analyticsMetadata, a);
                }
                if (initiateAuthRequest.getUserContextData() != null) {
                    UserContextDataType userContextData = initiateAuthRequest.getUserContextData();
                    a.mo61786a("UserContextData");
                    UserContextDataTypeJsonMarshaller.m63857a().m63856a(userContextData, a);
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
            throw new AmazonClientException("Invalid argument passed to marshall(InitiateAuthRequest)");
        }
    }
}
