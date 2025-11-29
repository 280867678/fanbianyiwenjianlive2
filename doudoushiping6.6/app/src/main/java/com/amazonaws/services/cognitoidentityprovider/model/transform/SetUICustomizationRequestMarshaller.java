package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.SetUICustomizationRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class SetUICustomizationRequestMarshaller implements Marshaller<Request<SetUICustomizationRequest>, SetUICustomizationRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<SetUICustomizationRequest> mo62079a(SetUICustomizationRequest setUICustomizationRequest) {
        if (setUICustomizationRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(setUICustomizationRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.SetUICustomization");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (setUICustomizationRequest.getUserPoolId() != null) {
                    String userPoolId = setUICustomizationRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (setUICustomizationRequest.getClientId() != null) {
                    String clientId = setUICustomizationRequest.getClientId();
                    a.mo61786a("ClientId");
                    a.mo61781b(clientId);
                }
                if (setUICustomizationRequest.getCSS() != null) {
                    String css = setUICustomizationRequest.getCSS();
                    a.mo61786a("CSS");
                    a.mo61781b(css);
                }
                if (setUICustomizationRequest.getImageFile() != null) {
                    ByteBuffer imageFile = setUICustomizationRequest.getImageFile();
                    a.mo61786a("ImageFile");
                    a.mo61785a(imageFile);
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
            throw new AmazonClientException("Invalid argument passed to marshall(SetUICustomizationRequest)");
        }
    }
}
