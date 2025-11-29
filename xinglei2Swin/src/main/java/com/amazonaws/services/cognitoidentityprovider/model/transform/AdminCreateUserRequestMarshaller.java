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
import java.io.Writer;
import java.util.List;
import java.util.Map.Entry;

public class AdminCreateUserRequestMarshaller implements Marshaller<Request<AdminCreateUserRequest>, AdminCreateUserRequest> {
    public Request<AdminCreateUserRequest> marshall(AdminCreateUserRequest adminCreateUserRequest) {
        if (adminCreateUserRequest != null) {
            Request<AdminCreateUserRequest> defaultRequest = new DefaultRequest(adminCreateUserRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminCreateUser");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                List<AttributeType> userAttributes;
                String str;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminCreateUserRequest.getUserPoolId() != null) {
                    userPoolId = adminCreateUserRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminCreateUserRequest.getUsername() != null) {
                    userPoolId = adminCreateUserRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminCreateUserRequest.getUserAttributes() != null) {
                    userAttributes = adminCreateUserRequest.getUserAttributes();
                    jsonWriter.name("UserAttributes");
                    jsonWriter.beginArray();
                    for (AttributeType attributeType : userAttributes) {
                        if (attributeType != null) {
                            AttributeTypeJsonMarshaller.getInstance().marshall(attributeType, jsonWriter);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (adminCreateUserRequest.getValidationData() != null) {
                    userAttributes = adminCreateUserRequest.getValidationData();
                    jsonWriter.name("ValidationData");
                    jsonWriter.beginArray();
                    for (AttributeType attributeType2 : userAttributes) {
                        if (attributeType2 != null) {
                            AttributeTypeJsonMarshaller.getInstance().marshall(attributeType2, jsonWriter);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (adminCreateUserRequest.getTemporaryPassword() != null) {
                    userPoolId = adminCreateUserRequest.getTemporaryPassword();
                    jsonWriter.name("TemporaryPassword");
                    jsonWriter.value(userPoolId);
                }
                if (adminCreateUserRequest.getForceAliasCreation() != null) {
                    Boolean forceAliasCreation = adminCreateUserRequest.getForceAliasCreation();
                    jsonWriter.name("ForceAliasCreation");
                    jsonWriter.value(forceAliasCreation.booleanValue());
                }
                if (adminCreateUserRequest.getMessageAction() != null) {
                    userPoolId = adminCreateUserRequest.getMessageAction();
                    jsonWriter.name("MessageAction");
                    jsonWriter.value(userPoolId);
                }
                if (adminCreateUserRequest.getDesiredDeliveryMediums() != null) {
                    List<String> desiredDeliveryMediums = adminCreateUserRequest.getDesiredDeliveryMediums();
                    jsonWriter.name("DesiredDeliveryMediums");
                    jsonWriter.beginArray();
                    for (String str2 : desiredDeliveryMediums) {
                        if (str2 != null) {
                            jsonWriter.value(str2);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (adminCreateUserRequest.getClientMetadata() != null) {
                    adminCreateUserRequest = adminCreateUserRequest.getClientMetadata();
                    jsonWriter.name("ClientMetadata");
                    jsonWriter.beginObject();
                    for (Entry entry : adminCreateUserRequest.entrySet()) {
                        str2 = (String) entry.getValue();
                        if (str2 != null) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value(str2);
                        }
                    }
                    jsonWriter.endObject();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminCreateUserRequest = stringWriter.toString();
                byte[] bytes = adminCreateUserRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminCreateUserRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str3 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str3) == null) {
                    defaultRequest.addHeader(str3, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminCreateUserRequest adminCreateUserRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminCreateUserRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminCreateUserRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminCreateUserRequest)");
        }
    }
}
