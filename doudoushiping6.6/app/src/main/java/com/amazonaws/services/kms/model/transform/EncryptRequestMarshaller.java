package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.EncryptRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class EncryptRequestMarshaller implements Marshaller<Request<EncryptRequest>, EncryptRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<EncryptRequest> mo62079a(EncryptRequest encryptRequest) {
        if (encryptRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(encryptRequest, "AWSKMS");
            defaultRequest.mo66330a("X-Amz-Target", "TrentService.Encrypt");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (encryptRequest.getKeyId() != null) {
                    String keyId = encryptRequest.getKeyId();
                    a.mo61786a("KeyId");
                    a.mo61781b(keyId);
                }
                if (encryptRequest.getPlaintext() != null) {
                    ByteBuffer plaintext = encryptRequest.getPlaintext();
                    a.mo61786a("Plaintext");
                    a.mo61785a(plaintext);
                }
                if (encryptRequest.getEncryptionContext() != null) {
                    Map<String, String> encryptionContext = encryptRequest.getEncryptionContext();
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
                if (encryptRequest.getGrantTokens() != null) {
                    List<String> grantTokens = encryptRequest.getGrantTokens();
                    a.mo61786a("GrantTokens");
                    a.mo61790a();
                    for (String str : grantTokens) {
                        if (str != null) {
                            a.mo61781b(str);
                        }
                    }
                    a.mo61782b();
                }
                if (encryptRequest.getEncryptionAlgorithm() != null) {
                    String encryptionAlgorithm = encryptRequest.getEncryptionAlgorithm();
                    a.mo61786a("EncryptionAlgorithm");
                    a.mo61781b(encryptionAlgorithm);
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
            throw new AmazonClientException("Invalid argument passed to marshall(EncryptRequest)");
        }
    }
}
