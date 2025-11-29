package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitosync.model.ListRecordsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;

public class ListRecordsRequestMarshaller implements Marshaller<Request<ListRecordsRequest>, ListRecordsRequest> {
    public Request<ListRecordsRequest> marshall(ListRecordsRequest listRecordsRequest) {
        if (listRecordsRequest != null) {
            Request<ListRecordsRequest> defaultRequest = new DefaultRequest(listRecordsRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.ListRecords");
            defaultRequest.setHttpMethod(HttpMethodName.GET);
            CharSequence charSequence = "";
            String replace = "/identitypools/{IdentityPoolId}/identities/{IdentityId}/datasets/{DatasetName}/records?lastSyncCount={LastSyncCount};maxResults={MaxResults};nextToken={NextToken};syncSessionToken={SyncSessionToken}".replace("{IdentityPoolId}", listRecordsRequest.getIdentityPoolId() == null ? charSequence : StringUtils.fromString(listRecordsRequest.getIdentityPoolId())).replace("{IdentityId}", listRecordsRequest.getIdentityId() == null ? charSequence : StringUtils.fromString(listRecordsRequest.getIdentityId())).replace("{DatasetName}", listRecordsRequest.getDatasetName() == null ? charSequence : StringUtils.fromString(listRecordsRequest.getDatasetName())).replace("{LastSyncCount}", listRecordsRequest.getLastSyncCount() == null ? charSequence : StringUtils.fromString(listRecordsRequest.getLastSyncCount())).replace("{NextToken}", listRecordsRequest.getNextToken() == null ? charSequence : StringUtils.fromString(listRecordsRequest.getNextToken())).replace("{MaxResults}", listRecordsRequest.getMaxResults() == null ? charSequence : StringUtils.fromString(listRecordsRequest.getMaxResults()));
            if (listRecordsRequest.getSyncSessionToken() != null) {
                charSequence = StringUtils.fromString(listRecordsRequest.getSyncSessionToken());
            }
            listRecordsRequest = replace.replace("{SyncSessionToken}", charSequence).replaceAll("//", "/");
            replace = "?";
            if (listRecordsRequest.contains(replace)) {
                String substring = listRecordsRequest.substring(listRecordsRequest.indexOf(replace) + 1);
                listRecordsRequest = listRecordsRequest.substring(0, listRecordsRequest.indexOf(replace));
                for (String split : substring.split("[;&]")) {
                    String[] split2 = split.split("=");
                    if (split2.length == 2 && !split2[1].isEmpty()) {
                        defaultRequest.addParameter(split2[0], split2[1]);
                    }
                }
            }
            defaultRequest.setResourcePath(listRecordsRequest);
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
