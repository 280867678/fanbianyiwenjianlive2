package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitosync.model.DeleteDatasetRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;

/* loaded from: classes.dex */
public class DeleteDatasetRequestMarshaller implements Marshaller<Request<DeleteDatasetRequest>, DeleteDatasetRequest> {
    public Request<DeleteDatasetRequest> marshall(DeleteDatasetRequest deleteDatasetRequest) {
        if (deleteDatasetRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(deleteDatasetRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.DeleteDataset");
            defaultRequest.setHttpMethod(HttpMethodName.DELETE);
            String str = "";
            String replace = "/identitypools/{IdentityPoolId}/identities/{IdentityId}/datasets/{DatasetName}".replace("{IdentityPoolId}", deleteDatasetRequest.getIdentityPoolId() == null ? str : StringUtils.fromString(deleteDatasetRequest.getIdentityPoolId())).replace("{IdentityId}", deleteDatasetRequest.getIdentityId() == null ? str : StringUtils.fromString(deleteDatasetRequest.getIdentityId()));
            if (deleteDatasetRequest.getDatasetName() != null) {
                str = StringUtils.fromString(deleteDatasetRequest.getDatasetName());
            }
            String replaceAll = replace.replace("{DatasetName}", str).replaceAll("//", "/");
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
