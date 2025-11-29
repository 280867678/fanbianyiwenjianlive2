package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.ListAliasesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class ListAliasesRequestMarshaller implements Marshaller<Request<ListAliasesRequest>, ListAliasesRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<ListAliasesRequest> mo62079a(ListAliasesRequest listAliasesRequest) {
        if (listAliasesRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(listAliasesRequest, "AWSKMS");
            defaultRequest.mo66330a("X-Amz-Target", "TrentService.ListAliases");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (listAliasesRequest.getKeyId() != null) {
                    String keyId = listAliasesRequest.getKeyId();
                    a.mo61786a("KeyId");
                    a.mo61781b(keyId);
                }
                if (listAliasesRequest.getLimit() != null) {
                    Integer limit = listAliasesRequest.getLimit();
                    a.mo61786a("Limit");
                    a.mo61787a(limit);
                }
                if (listAliasesRequest.getMarker() != null) {
                    String marker = listAliasesRequest.getMarker();
                    a.mo61786a("Marker");
                    a.mo61781b(marker);
                }
                a.mo61779d();
                a.mo61776g();
                String stringWriter2 = stringWriter.toString();
                byte[] bytes = stringWriter2.getBytes(StringUtils.f9201a);
                defaultRequest.mo66332a(new StringInputStream(stringWriter2));
                defaultRequest.mo66330a("Content-Length", Integer.toString(bytes.length));
                if (!defaultRequest.mo66326b().containsKey("Content-Type")) {
                    defaultRequest.mo66330a("Content-Type", "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (Throwable th) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + th.getMessage(), th);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ListAliasesRequest)");
        }
    }
}
