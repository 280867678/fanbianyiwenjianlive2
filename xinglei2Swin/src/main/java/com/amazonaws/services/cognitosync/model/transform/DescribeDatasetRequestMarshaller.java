package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitosync.model.DescribeDatasetRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;

public class DescribeDatasetRequestMarshaller implements Marshaller<Request<DescribeDatasetRequest>, DescribeDatasetRequest> {
    public Request<DescribeDatasetRequest> marshall(DescribeDatasetRequest describeDatasetRequest) {
        if (describeDatasetRequest != null) {
            Request<DescribeDatasetRequest> defaultRequest = new DefaultRequest(describeDatasetRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.DescribeDataset");
            defaultRequest.setHttpMethod(HttpMethodName.GET);
            CharSequence charSequence = "";
            String replace = "/identitypools/{IdentityPoolId}/identities/{IdentityId}/datasets/{DatasetName}".replace("{IdentityPoolId}", describeDatasetRequest.getIdentityPoolId() == null ? charSequence : StringUtils.fromString(describeDatasetRequest.getIdentityPoolId())).replace("{IdentityId}", describeDatasetRequest.getIdentityId() == null ? charSequence : StringUtils.fromString(describeDatasetRequest.getIdentityId()));
            if (describeDatasetRequest.getDatasetName() != null) {
                charSequence = StringUtils.fromString(describeDatasetRequest.getDatasetName());
            }
            describeDatasetRequest = replace.replace("{DatasetName}", charSequence).replaceAll("//", "/");
            replace = "?";
            if (describeDatasetRequest.contains(replace)) {
                String substring = describeDatasetRequest.substring(describeDatasetRequest.indexOf(replace) + 1);
                describeDatasetRequest = describeDatasetRequest.substring(0, describeDatasetRequest.indexOf(replace));
                for (String split : substring.split("[;&]")) {
                    String[] split2 = split.split("=");
                    if (split2.length == 2 && !split2[1].isEmpty()) {
                        defaultRequest.addParameter(split2[0], split2[1]);
                    }
                }
            }
            defaultRequest.setResourcePath(describeDatasetRequest);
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
