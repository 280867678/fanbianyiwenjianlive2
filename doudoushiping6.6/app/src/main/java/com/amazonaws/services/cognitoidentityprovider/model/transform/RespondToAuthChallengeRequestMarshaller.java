package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map;

/* loaded from: classes2.dex */
public class RespondToAuthChallengeRequestMarshaller implements Marshaller<Request<RespondToAuthChallengeRequest>, RespondToAuthChallengeRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<RespondToAuthChallengeRequest> mo62079a(RespondToAuthChallengeRequest respondToAuthChallengeRequest) {
        if (respondToAuthChallengeRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(respondToAuthChallengeRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.RespondToAuthChallenge");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (respondToAuthChallengeRequest.getClientId() != null) {
                    String clientId = respondToAuthChallengeRequest.getClientId();
                    a.mo61786a("ClientId");
                    a.mo61781b(clientId);
                }
                if (respondToAuthChallengeRequest.getChallengeName() != null) {
                    String challengeName = respondToAuthChallengeRequest.getChallengeName();
                    a.mo61786a("ChallengeName");
                    a.mo61781b(challengeName);
                }
                if (respondToAuthChallengeRequest.getSession() != null) {
                    String session = respondToAuthChallengeRequest.getSession();
                    a.mo61786a("Session");
                    a.mo61781b(session);
                }
                if (respondToAuthChallengeRequest.getChallengeResponses() != null) {
                    Map<String, String> challengeResponses = respondToAuthChallengeRequest.getChallengeResponses();
                    a.mo61786a("ChallengeResponses");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry : challengeResponses.entrySet()) {
                        String value = entry.getValue();
                        if (value != null) {
                            a.mo61786a(entry.getKey());
                            a.mo61781b(value);
                        }
                    }
                    a.mo61779d();
                }
                if (respondToAuthChallengeRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = respondToAuthChallengeRequest.getAnalyticsMetadata();
                    a.mo61786a("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.m64232a().m64231a(analyticsMetadata, a);
                }
                if (respondToAuthChallengeRequest.getUserContextData() != null) {
                    UserContextDataType userContextData = respondToAuthChallengeRequest.getUserContextData();
                    a.mo61786a("UserContextData");
                    UserContextDataTypeJsonMarshaller.m63857a().m63856a(userContextData, a);
                }
                if (respondToAuthChallengeRequest.getClientMetadata() != null) {
                    Map<String, String> clientMetadata = respondToAuthChallengeRequest.getClientMetadata();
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
            throw new AmazonClientException("Invalid argument passed to marshall(RespondToAuthChallengeRequest)");
        }
    }
}
