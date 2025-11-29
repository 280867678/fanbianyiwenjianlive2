package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitosync.model.UnsubscribeFromDatasetRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;

public class UnsubscribeFromDatasetRequestMarshaller implements Marshaller<Request<UnsubscribeFromDatasetRequest>, UnsubscribeFromDatasetRequest> {
    public Request<UnsubscribeFromDatasetRequest> marshall(UnsubscribeFromDatasetRequest unsubscribeFromDatasetRequest) {
        if (unsubscribeFromDatasetRequest != null) {
            Request<UnsubscribeFromDatasetRequest> defaultRequest = new DefaultRequest(unsubscribeFromDatasetRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.UnsubscribeFromDataset");
            defaultRequest.setHttpMethod(HttpMethodName.DELETE);
            CharSequence charSequence = "";
            String replace = "/identitypools/{IdentityPoolId}/identities/{IdentityId}/datasets/{DatasetName}/subscriptions/{DeviceId}".replace("{IdentityPoolId}", unsubscribeFromDatasetRequest.getIdentityPoolId() == null ? charSequence : StringUtils.fromString(unsubscribeFromDatasetRequest.getIdentityPoolId())).replace("{IdentityId}", unsubscribeFromDatasetRequest.getIdentityId() == null ? charSequence : StringUtils.fromString(unsubscribeFromDatasetRequest.getIdentityId())).replace("{DatasetName}", unsubscribeFromDatasetRequest.getDatasetName() == null ? charSequence : StringUtils.fromString(unsubscribeFromDatasetRequest.getDatasetName()));
            if (unsubscribeFromDatasetRequest.getDeviceId() != null) {
                charSequence = StringUtils.fromString(unsubscribeFromDatasetRequest.getDeviceId());
            }
            unsubscribeFromDatasetRequest = replace.replace("{DeviceId}", charSequence).replaceAll("//", "/");
            replace = "?";
            if (unsubscribeFromDatasetRequest.contains(replace)) {
                String substring = unsubscribeFromDatasetRequest.substring(unsubscribeFromDatasetRequest.indexOf(replace) + 1);
                unsubscribeFromDatasetRequest = unsubscribeFromDatasetRequest.substring(0, unsubscribeFromDatasetRequest.indexOf(replace));
                for (String split : substring.split("[;&]")) {
                    String[] split2 = split.split("=");
                    if (split2.length == 2 && !split2[1].isEmpty()) {
                        defaultRequest.addParameter(split2[0], split2[1]);
                    }
                }
            }
            defaultRequest.setResourcePath(unsubscribeFromDatasetRequest);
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
