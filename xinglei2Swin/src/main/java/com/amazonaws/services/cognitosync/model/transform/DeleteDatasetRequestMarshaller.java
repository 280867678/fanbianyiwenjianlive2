package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitosync.model.DeleteDatasetRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;

public class DeleteDatasetRequestMarshaller implements Marshaller<Request<DeleteDatasetRequest>, DeleteDatasetRequest> {
    public Request<DeleteDatasetRequest> marshall(DeleteDatasetRequest deleteDatasetRequest) {
        if (deleteDatasetRequest != null) {
            Request<DeleteDatasetRequest> defaultRequest = new DefaultRequest(deleteDatasetRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.DeleteDataset");
            defaultRequest.setHttpMethod(HttpMethodName.DELETE);
            CharSequence charSequence = "";
            String replace = "/identitypools/{IdentityPoolId}/identities/{IdentityId}/datasets/{DatasetName}".replace("{IdentityPoolId}", deleteDatasetRequest.getIdentityPoolId() == null ? charSequence : StringUtils.fromString(deleteDatasetRequest.getIdentityPoolId())).replace("{IdentityId}", deleteDatasetRequest.getIdentityId() == null ? charSequence : StringUtils.fromString(deleteDatasetRequest.getIdentityId()));
            if (deleteDatasetRequest.getDatasetName() != null) {
                charSequence = StringUtils.fromString(deleteDatasetRequest.getDatasetName());
            }
            deleteDatasetRequest = replace.replace("{DatasetName}", charSequence).replaceAll("//", "/");
            replace = "?";
            if (deleteDatasetRequest.contains(replace)) {
                String substring = deleteDatasetRequest.substring(deleteDatasetRequest.indexOf(replace) + 1);
                deleteDatasetRequest = deleteDatasetRequest.substring(0, deleteDatasetRequest.indexOf(replace));
                for (String split : substring.split("[;&]")) {
                    String[] split2 = split.split("=");
                    if (split2.length == 2 && !split2[1].isEmpty()) {
                        defaultRequest.addParameter(split2[0], split2[1]);
                    }
                }
            }
            defaultRequest.setResourcePath(deleteDatasetRequest);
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
