package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.ConnectCustomKeyStoreRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class ConnectCustomKeyStoreRequestMarshaller implements Marshaller<Request<ConnectCustomKeyStoreRequest>, ConnectCustomKeyStoreRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<ConnectCustomKeyStoreRequest> mo62079a(ConnectCustomKeyStoreRequest connectCustomKeyStoreRequest) {
        if (connectCustomKeyStoreRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(connectCustomKeyStoreRequest, "AWSKMS");
            defaultRequest.mo66330a("X-Amz-Target", "TrentService.ConnectCustomKeyStore");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (connectCustomKeyStoreRequest.getCustomKeyStoreId() != null) {
                    String customKeyStoreId = connectCustomKeyStoreRequest.getCustomKeyStoreId();
                    a.mo61786a("CustomKeyStoreId");
                    a.mo61781b(customKeyStoreId);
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
            throw new AmazonClientException("Invalid argument passed to marshall(ConnectCustomKeyStoreRequest)");
        }
    }
}
