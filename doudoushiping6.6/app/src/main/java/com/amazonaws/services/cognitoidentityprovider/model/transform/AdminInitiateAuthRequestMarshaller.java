package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminInitiateAuthRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.ContextDataType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map;

/* loaded from: classes2.dex */
public class AdminInitiateAuthRequestMarshaller implements Marshaller<Request<AdminInitiateAuthRequest>, AdminInitiateAuthRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<AdminInitiateAuthRequest> mo62079a(AdminInitiateAuthRequest adminInitiateAuthRequest) {
        if (adminInitiateAuthRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(adminInitiateAuthRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminInitiateAuth");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (adminInitiateAuthRequest.getUserPoolId() != null) {
                    String userPoolId = adminInitiateAuthRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (adminInitiateAuthRequest.getClientId() != null) {
                    String clientId = adminInitiateAuthRequest.getClientId();
                    a.mo61786a("ClientId");
                    a.mo61781b(clientId);
                }
                if (adminInitiateAuthRequest.getAuthFlow() != null) {
                    String authFlow = adminInitiateAuthRequest.getAuthFlow();
                    a.mo61786a("AuthFlow");
                    a.mo61781b(authFlow);
                }
                if (adminInitiateAuthRequest.getAuthParameters() != null) {
                    Map<String, String> authParameters = adminInitiateAuthRequest.getAuthParameters();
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
                if (adminInitiateAuthRequest.getClientMetadata() != null) {
                    Map<String, String> clientMetadata = adminInitiateAuthRequest.getClientMetadata();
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
                if (adminInitiateAuthRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = adminInitiateAuthRequest.getAnalyticsMetadata();
                    a.mo61786a("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.m64232a().m64231a(analyticsMetadata, a);
                }
                if (adminInitiateAuthRequest.getContextData() != null) {
                    ContextDataType contextData = adminInitiateAuthRequest.getContextData();
                    a.mo61786a("ContextData");
                    ContextDataTypeJsonMarshaller.m64185a().m64184a(contextData, a);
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
            throw new AmazonClientException("Invalid argument passed to marshall(AdminInitiateAuthRequest)");
        }
    }
}
