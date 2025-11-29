package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.DescribeCustomKeyStoresRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class DescribeCustomKeyStoresRequestMarshaller implements Marshaller<Request<DescribeCustomKeyStoresRequest>, DescribeCustomKeyStoresRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<DescribeCustomKeyStoresRequest> mo62079a(DescribeCustomKeyStoresRequest describeCustomKeyStoresRequest) {
        if (describeCustomKeyStoresRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(describeCustomKeyStoresRequest, "AWSKMS");
            defaultRequest.mo66330a("X-Amz-Target", "TrentService.DescribeCustomKeyStores");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (describeCustomKeyStoresRequest.getCustomKeyStoreId() != null) {
                    String customKeyStoreId = describeCustomKeyStoresRequest.getCustomKeyStoreId();
                    a.mo61786a("CustomKeyStoreId");
                    a.mo61781b(customKeyStoreId);
                }
                if (describeCustomKeyStoresRequest.getCustomKeyStoreName() != null) {
                    String customKeyStoreName = describeCustomKeyStoresRequest.getCustomKeyStoreName();
                    a.mo61786a("CustomKeyStoreName");
                    a.mo61781b(customKeyStoreName);
                }
                if (describeCustomKeyStoresRequest.getLimit() != null) {
                    Integer limit = describeCustomKeyStoresRequest.getLimit();
                    a.mo61786a("Limit");
                    a.mo61787a(limit);
                }
                if (describeCustomKeyStoresRequest.getMarker() != null) {
                    String marker = describeCustomKeyStoresRequest.getMarker();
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
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeCustomKeyStoresRequest)");
        }
    }
}
