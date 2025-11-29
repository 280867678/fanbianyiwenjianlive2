package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.GetSigningCertificateRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class GetSigningCertificateRequestMarshaller implements Marshaller<Request<GetSigningCertificateRequest>, GetSigningCertificateRequest> {
    public Request<GetSigningCertificateRequest> marshall(GetSigningCertificateRequest getSigningCertificateRequest) {
        if (getSigningCertificateRequest != null) {
            Request<GetSigningCertificateRequest> defaultRequest = new DefaultRequest(getSigningCertificateRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.GetSigningCertificate");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (getSigningCertificateRequest.getUserPoolId() != null) {
                    getSigningCertificateRequest = getSigningCertificateRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(getSigningCertificateRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                getSigningCertificateRequest = stringWriter.toString();
                byte[] bytes = getSigningCertificateRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(getSigningCertificateRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (GetSigningCertificateRequest getSigningCertificateRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(getSigningCertificateRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), getSigningCertificateRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(GetSigningCertificateRequest)");
        }
    }
}
