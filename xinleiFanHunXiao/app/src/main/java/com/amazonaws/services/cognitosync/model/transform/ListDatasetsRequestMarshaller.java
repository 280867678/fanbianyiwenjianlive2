package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitosync.model.ListDatasetsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;

/* loaded from: classes.dex */
public class ListDatasetsRequestMarshaller implements Marshaller<Request<ListDatasetsRequest>, ListDatasetsRequest> {
    public Request<ListDatasetsRequest> marshall(ListDatasetsRequest listDatasetsRequest) {
        if (listDatasetsRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(listDatasetsRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.ListDatasets");
            defaultRequest.setHttpMethod(HttpMethodName.GET);
            String str = "";
            String replace = "/identitypools/{IdentityPoolId}/identities/{IdentityId}/datasets?maxResults={MaxResults};nextToken={NextToken}".replace("{IdentityPoolId}", listDatasetsRequest.getIdentityPoolId() == null ? str : StringUtils.fromString(listDatasetsRequest.getIdentityPoolId())).replace("{IdentityId}", listDatasetsRequest.getIdentityId() == null ? str : StringUtils.fromString(listDatasetsRequest.getIdentityId())).replace("{NextToken}", listDatasetsRequest.getNextToken() == null ? str : StringUtils.fromString(listDatasetsRequest.getNextToken()));
            if (listDatasetsRequest.getMaxResults() != null) {
                str = StringUtils.fromString(listDatasetsRequest.getMaxResults());
            }
            String replaceAll = replace.replace("{MaxResults}", str).replaceAll("//", "/");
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
