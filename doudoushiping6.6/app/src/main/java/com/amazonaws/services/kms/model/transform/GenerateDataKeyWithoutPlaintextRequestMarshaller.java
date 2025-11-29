package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.GenerateDataKeyWithoutPlaintextRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class GenerateDataKeyWithoutPlaintextRequestMarshaller implements Marshaller<Request<GenerateDataKeyWithoutPlaintextRequest>, GenerateDataKeyWithoutPlaintextRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<GenerateDataKeyWithoutPlaintextRequest> mo62079a(GenerateDataKeyWithoutPlaintextRequest generateDataKeyWithoutPlaintextRequest) {
        if (generateDataKeyWithoutPlaintextRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(generateDataKeyWithoutPlaintextRequest, "AWSKMS");
            defaultRequest.mo66330a("X-Amz-Target", "TrentService.GenerateDataKeyWithoutPlaintext");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (generateDataKeyWithoutPlaintextRequest.getKeyId() != null) {
                    String keyId = generateDataKeyWithoutPlaintextRequest.getKeyId();
                    a.mo61786a("KeyId");
                    a.mo61781b(keyId);
                }
                if (generateDataKeyWithoutPlaintextRequest.getEncryptionContext() != null) {
                    Map<String, String> encryptionContext = generateDataKeyWithoutPlaintextRequest.getEncryptionContext();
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
                if (generateDataKeyWithoutPlaintextRequest.getKeySpec() != null) {
                    String keySpec = generateDataKeyWithoutPlaintextRequest.getKeySpec();
                    a.mo61786a("KeySpec");
                    a.mo61781b(keySpec);
                }
                if (generateDataKeyWithoutPlaintextRequest.getNumberOfBytes() != null) {
                    Integer numberOfBytes = generateDataKeyWithoutPlaintextRequest.getNumberOfBytes();
                    a.mo61786a("NumberOfBytes");
                    a.mo61787a(numberOfBytes);
                }
                if (generateDataKeyWithoutPlaintextRequest.getGrantTokens() != null) {
                    List<String> grantTokens = generateDataKeyWithoutPlaintextRequest.getGrantTokens();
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
            throw new AmazonClientException("Invalid argument passed to marshall(GenerateDataKeyWithoutPlaintextRequest)");
        }
    }
}
