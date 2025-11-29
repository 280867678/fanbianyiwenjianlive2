package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ListDevicesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class ListDevicesRequestMarshaller implements Marshaller<Request<ListDevicesRequest>, ListDevicesRequest> {
    public Request<ListDevicesRequest> marshall(ListDevicesRequest listDevicesRequest) {
        if (listDevicesRequest != null) {
            Request<ListDevicesRequest> defaultRequest = new DefaultRequest(listDevicesRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ListDevices");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (listDevicesRequest.getAccessToken() != null) {
                    String accessToken = listDevicesRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(accessToken);
                }
                if (listDevicesRequest.getLimit() != null) {
                    Number limit = listDevicesRequest.getLimit();
                    jsonWriter.name("Limit");
                    jsonWriter.value(limit);
                }
                if (listDevicesRequest.getPaginationToken() != null) {
                    listDevicesRequest = listDevicesRequest.getPaginationToken();
                    jsonWriter.name("PaginationToken");
                    jsonWriter.value(listDevicesRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                listDevicesRequest = stringWriter.toString();
                byte[] bytes = listDevicesRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(listDevicesRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ListDevicesRequest listDevicesRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(listDevicesRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), listDevicesRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ListDevicesRequest)");
        }
    }
}
