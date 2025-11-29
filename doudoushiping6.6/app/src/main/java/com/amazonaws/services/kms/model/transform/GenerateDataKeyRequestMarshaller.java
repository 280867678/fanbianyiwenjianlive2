package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.GenerateDataKeyRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class GenerateDataKeyRequestMarshaller implements Marshaller<Request<GenerateDataKeyRequest>, GenerateDataKeyRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<GenerateDataKeyRequest> mo62079a(GenerateDataKeyRequest generateDataKeyRequest) {
        if (generateDataKeyRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(generateDataKeyRequest, "AWSKMS");
            defaultRequest.mo66330a("X-Amz-Target", "TrentService.GenerateDataKey");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (generateDataKeyRequest.getKeyId() != null) {
                    String keyId = generateDataKeyRequest.getKeyId();
                    a.mo61786a("KeyId");
                    a.mo61781b(keyId);
                }
                if (generateDataKeyRequest.getEncryptionContext() != null) {
                    Map<String, String> encryptionContext = generateDataKeyRequest.getEncryptionContext();
                    a.mo61786a("EncryptionContext");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry : encryptionContext.entrySet()) {
                        String value = entry.getValue();
                        if (value != null) {
                            a.mo61786a(entry.getKey());
                            a.mo61781b(value);
                        }
                    }
                    a.mo61779d();
                }
                if (generateDataKeyRequest.getNumberOfBytes() != null) {
                    Integer numberOfBytes = generateDataKeyRequest.getNumberOfBytes();
                    a.mo61786a("NumberOfBytes");
                    a.mo61787a(numberOfBytes);
                }
                if (generateDataKeyRequest.getKeySpec() != null) {
                    String keySpec = generateDataKeyRequest.getKeySpec();
                    a.mo61786a("KeySpec");
                    a.mo61781b(keySpec);
                }
                if (generateDataKeyRequest.getGrantTokens() != null) {
                    List<String> grantTokens = generateDataKeyRequest.getGrantTokens();
                    a.mo61786a("GrantTokens");
                    a.mo61790a();
                    for (String str : grantTokens) {
                        if (str != null) {
                            a.mo61781b(str);
                        }
                    }
                    a.mo61782b();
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
            throw new AmazonClientException("Invalid argument passed to marshall(GenerateDataKeyRequest)");
        }
    }
}
