package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitosync.model.ListDatasetsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;

public class ListDatasetsRequestMarshaller implements Marshaller<Request<ListDatasetsRequest>, ListDatasetsRequest> {
    public Request<ListDatasetsRequest> marshall(ListDatasetsRequest listDatasetsRequest) {
        if (listDatasetsRequest != null) {
            Request<ListDatasetsRequest> defaultRequest = new DefaultRequest(listDatasetsRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.ListDatasets");
            defaultRequest.setHttpMethod(HttpMethodName.GET);
            CharSequence charSequence = "";
            String replace = "/identitypools/{IdentityPoolId}/identities/{IdentityId}/datasets?maxResults={MaxResults};nextToken={NextToken}".replace("{IdentityPoolId}", listDatasetsRequest.getIdentityPoolId() == null ? charSequence : StringUtils.fromString(listDatasetsRequest.getIdentityPoolId())).replace("{IdentityId}", listDatasetsRequest.getIdentityId() == null ? charSequence : StringUtils.fromString(listDatasetsRequest.getIdentityId())).replace("{NextToken}", listDatasetsRequest.getNextToken() == null ? charSequence : StringUtils.fromString(listDatasetsRequest.getNextToken()));
            if (listDatasetsRequest.getMaxResults() != null) {
                charSequence = StringUtils.fromString(listDatasetsRequest.getMaxResults());
            }
            listDatasetsRequest = replace.replace("{MaxResults}", charSequence).replaceAll("//", "/");
            replace = "?";
            if (listDatasetsRequest.contains(replace)) {
                String substring = listDatasetsRequest.substring(listDatasetsRequest.indexOf(replace) + 1);
                listDatasetsRequest = listDatasetsRequest.substring(0, listDatasetsRequest.indexOf(replace));
                for (String split : substring.split("[;&]")) {
                    String[] split2 = split.split("=");
                    if (split2.length == 2 && !split2[1].isEmpty()) {
                        defaultRequest.addParameter(split2[0], split2[1]);
                    }
                }
            }
            defaultRequest.setResourcePath(listDatasetsRequest);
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
