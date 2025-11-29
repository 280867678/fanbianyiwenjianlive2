package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AddCustomAttributesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SchemaAttributeType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AddCustomAttributesRequestMarshaller implements Marshaller<Request<AddCustomAttributesRequest>, AddCustomAttributesRequest> {
    public Request<AddCustomAttributesRequest> marshall(AddCustomAttributesRequest addCustomAttributesRequest) {
        if (addCustomAttributesRequest != null) {
            Request<AddCustomAttributesRequest> defaultRequest = new DefaultRequest(addCustomAttributesRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AddCustomAttributes");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (addCustomAttributesRequest.getUserPoolId() != null) {
                    String userPoolId = addCustomAttributesRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (addCustomAttributesRequest.getCustomAttributes() != null) {
                    AddCustomAttributesRequest<SchemaAttributeType> customAttributes = addCustomAttributesRequest.getCustomAttributes();
                    jsonWriter.name("CustomAttributes");
                    jsonWriter.beginArray();
                    for (SchemaAttributeType schemaAttributeType : customAttributes) {
                        if (schemaAttributeType != null) {
                            SchemaAttributeTypeJsonMarshaller.getInstance().marshall(schemaAttributeType, jsonWriter);
                        }
                    }
                    jsonWriter.endArray();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                addCustomAttributesRequest = stringWriter.toString();
                byte[] bytes = addCustomAttributesRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(addCustomAttributesRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AddCustomAttributesRequest addCustomAttributesRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(addCustomAttributesRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), addCustomAttributesRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AddCustomAttributesRequest)");
        }
    }
}
