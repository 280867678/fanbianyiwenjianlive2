package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitosync.model.SubscribeToDatasetRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;

public class SubscribeToDatasetRequestMarshaller implements Marshaller<Request<SubscribeToDatasetRequest>, SubscribeToDatasetRequest> {
    public Request<SubscribeToDatasetRequest> marshall(SubscribeToDatasetRequest subscribeToDatasetRequest) {
        if (subscribeToDatasetRequest != null) {
            Request<SubscribeToDatasetRequest> defaultRequest = new DefaultRequest(subscribeToDatasetRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.SubscribeToDataset");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            CharSequence charSequence = "";
            String replace = "/identitypools/{IdentityPoolId}/identities/{IdentityId}/datasets/{DatasetName}/subscriptions/{DeviceId}".replace("{IdentityPoolId}", subscribeToDatasetRequest.getIdentityPoolId() == null ? charSequence : StringUtils.fromString(subscribeToDatasetRequest.getIdentityPoolId())).replace("{IdentityId}", subscribeToDatasetRequest.getIdentityId() == null ? charSequence : StringUtils.fromString(subscribeToDatasetRequest.getIdentityId())).replace("{DatasetName}", subscribeToDatasetRequest.getDatasetName() == null ? charSequence : StringUtils.fromString(subscribeToDatasetRequest.getDatasetName()));
            if (subscribeToDatasetRequest.getDeviceId() != null) {
                charSequence = StringUtils.fromString(subscribeToDatasetRequest.getDeviceId());
            }
            subscribeToDatasetRequest = replace.replace("{DeviceId}", charSequence).replaceAll("//", "/");
            replace = "?";
            if (subscribeToDatasetRequest.contains(replace)) {
                String substring = subscribeToDatasetRequest.substring(subscribeToDatasetRequest.indexOf(replace) + 1);
                subscribeToDatasetRequest = subscribeToDatasetRequest.substring(0, subscribeToDatasetRequest.indexOf(replace));
                for (String split : substring.split("[;&]")) {
                    String[] split2 = split.split("=");
                    if (split2.length == 2 && !split2[1].isEmpty()) {
                        defaultRequest.addParameter(split2[0], split2[1]);
                    }
                }
            }
            defaultRequest.setResourcePath(subscribeToDatasetRequest);
            defaultRequest.addHeader("Content-Length", "0");
            defaultRequest.setContent(new ByteArrayInputStream(new byte[0]));
            replace = "Content-Type";
            if (defaultRequest.getHeaders().containsKey(replace) == null) {
                defaultRequest.addHeader(replace, "application/x-amz-json-1.0");
            }
            return defaultRequest;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(...)");
    }
}
