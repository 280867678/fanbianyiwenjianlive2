package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminCreateUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class AdminCreateUserRequestMarshaller implements Marshaller<Request<AdminCreateUserRequest>, AdminCreateUserRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<AdminCreateUserRequest> mo62079a(AdminCreateUserRequest adminCreateUserRequest) {
        if (adminCreateUserRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(adminCreateUserRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminCreateUser");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (adminCreateUserRequest.getUserPoolId() != null) {
                    String userPoolId = adminCreateUserRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (adminCreateUserRequest.getUsername() != null) {
                    String username = adminCreateUserRequest.getUsername();
                    a.mo61786a("Username");
                    a.mo61781b(username);
                }
                if (adminCreateUserRequest.getUserAttributes() != null) {
                    List<AttributeType> userAttributes = adminCreateUserRequest.getUserAttributes();
                    a.mo61786a("UserAttributes");
                    a.mo61790a();
                    for (AttributeType attributeType : userAttributes) {
                        if (attributeType != null) {
                            AttributeTypeJsonMarshaller.m64225a().m64224a(attributeType, a);
                        }
                    }
                    a.mo61782b();
                }
                if (adminCreateUserRequest.getValidationData() != null) {
                    List<AttributeType> validationData = adminCreateUserRequest.getValidationData();
                    a.mo61786a("ValidationData");
                    a.mo61790a();
                    for (AttributeType attributeType2 : validationData) {
                        if (attributeType2 != null) {
                            AttributeTypeJsonMarshaller.m64225a().m64224a(attributeType2, a);
                        }
                    }
                    a.mo61782b();
                }
                if (adminCreateUserRequest.getTemporaryPassword() != null) {
                    String temporaryPassword = adminCreateUserRequest.getTemporaryPassword();
                    a.mo61786a("TemporaryPassword");
                    a.mo61781b(temporaryPassword);
                }
                if (adminCreateUserRequest.getForceAliasCreation() != null) {
                    Boolean forceAliasCreation = adminCreateUserRequest.getForceAliasCreation();
                    a.mo61786a("ForceAliasCreation");
                    a.mo61783a(forceAliasCreation.booleanValue());
                }
                if (adminCreateUserRequest.getMessageAction() != null) {
                    String messageAction = adminCreateUserRequest.getMessageAction();
                    a.mo61786a("MessageAction");
                    a.mo61781b(messageAction);
                }
                if (adminCreateUserRequest.getDesiredDeliveryMediums() != null) {
                    List<String> desiredDeliveryMediums = adminCreateUserRequest.getDesiredDeliveryMediums();
                    a.mo61786a("DesiredDeliveryMediums");
                    a.mo61790a();
                    for (String str : desiredDeliveryMediums) {
                        if (str != null) {
                            a.mo61781b(str);
                        }
                    }
                    a.mo61782b();
                }
                if (adminCreateUserRequest.getClientMetadata() != null) {
                    Map<String, String> clientMetadata = adminCreateUserRequest.getClientMetadata();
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
            throw new AmazonClientException("Invalid argument passed to marshall(AdminCreateUserRequest)");
        }
    }
}
