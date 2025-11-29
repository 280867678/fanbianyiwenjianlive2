package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.GenerateRandomRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class GenerateRandomRequestMarshaller implements Marshaller<Request<GenerateRandomRequest>, GenerateRandomRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<GenerateRandomRequest> mo62079a(GenerateRandomRequest generateRandomRequest) {
        if (generateRandomRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(generateRandomRequest, "AWSKMS");
            defaultRequest.mo66330a("X-Amz-Target", "TrentService.GenerateRandom");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (generateRandomRequest.getNumberOfBytes() != null) {
                    Integer numberOfBytes = generateRandomRequest.getNumberOfBytes();
                    a.mo61786a("NumberOfBytes");
                    a.mo61787a(numberOfBytes);
                }
                if (generateRandomRequest.getCustomKeyStoreId() != null) {
                    String customKeyStoreId = generateRandomRequest.getCustomKeyStoreId();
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
            throw new AmazonClientException("Invalid argument passed to marshall(GenerateRandomRequest)");
        }
    }
}
