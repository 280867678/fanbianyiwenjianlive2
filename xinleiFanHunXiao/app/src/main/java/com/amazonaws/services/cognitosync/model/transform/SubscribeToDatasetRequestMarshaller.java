package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitosync.model.SubscribeToDatasetRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;

/* loaded from: classes.dex */
public class SubscribeToDatasetRequestMarshaller implements Marshaller<Request<SubscribeToDatasetRequest>, SubscribeToDatasetRequest> {
    public Request<SubscribeToDatasetRequest> marshall(SubscribeToDatasetRequest subscribeToDatasetRequest) {
        if (subscribeToDatasetRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(subscribeToDatasetRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.SubscribeToDataset");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            String str = "";
            String replace = "/identitypools/{IdentityPoolId}/identities/{IdentityId}/datasets/{DatasetName}/subscriptions/{DeviceId}".replace("{IdentityPoolId}", subscribeToDatasetRequest.getIdentityPoolId() == null ? str : StringUtils.fromString(subscribeToDatasetRequest.getIdentityPoolId())).replace("{IdentityId}", subscribeToDatasetRequest.getIdentityId() == null ? str : StringUtils.fromString(subscribeToDatasetRequest.getIdentityId())).replace("{DatasetName}", subscribeToDatasetRequest.getDatasetName() == null ? str : StringUtils.fromString(subscribeToDatasetRequest.getDatasetName()));
            if (subscribeToDatasetRequest.getDeviceId() != null) {
                str = StringUtils.fromString(subscribeToDatasetRequest.getDeviceId());
            }
            String replaceAll = replace.replace("{DeviceId}", str).replaceAll("//", "/");
            if (replaceAll.contains("?")) {
                String substring = replaceAll.substring(replaceAll.indexOf("?") + 1);
                replaceAll = replaceAll.substring(0, replaceAll.indexOf("?"));
                for (String str2 : substring.split("[;&]")) {
                    String[] split = str2.split("=");
                    if (split.length == 2 && !split[1].isEmpty()) {
                        defaultRequest.addParameter(split[0], split[1]);
                    }
                }
            }
            defaultRequest.setResourcePath(replaceAll);
            defaultRequest.addHeader("Content-Length", "0");
            defaultRequest.setContent(new ByteArrayInputStream(new byte[0]));
            if (!defaultRequest.getHeaders().containsKey("Content-Type")) {
                defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
            }
            return defaultRequest;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(...)");
    }
}
