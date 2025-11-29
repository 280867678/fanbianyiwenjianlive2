package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.ReEncryptRequest;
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
public class ReEncryptRequestMarshaller implements Marshaller<Request<ReEncryptRequest>, ReEncryptRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<ReEncryptRequest> mo62079a(ReEncryptRequest reEncryptRequest) {
        if (reEncryptRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(reEncryptRequest, "AWSKMS");
            defaultRequest.mo66330a("X-Amz-Target", "TrentService.ReEncrypt");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (reEncryptRequest.getCiphertextBlob() != null) {
                    ByteBuffer ciphertextBlob = reEncryptRequest.getCiphertextBlob();
                    a.mo61786a("CiphertextBlob");
                    a.mo61785a(ciphertextBlob);
                }
                if (reEncryptRequest.getSourceEncryptionContext() != null) {
                    Map<String, String> sourceEncryptionContext = reEncryptRequest.getSourceEncryptionContext();
                    a.mo61786a("SourceEncryptionContext");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry : sourceEncryptionContext.entrySet()) {
                        String value = entry.getValue();
                        if (value != null) {
                            a.mo61786a(entry.getKey());
                            a.mo61781b(value);
                        }
                    }
                    a.mo61779d();
                }
                if (reEncryptRequest.getSourceKeyId() != null) {
                    String sourceKeyId = reEncryptRequest.getSourceKeyId();
                    a.mo61786a("SourceKeyId");
                    a.mo61781b(sourceKeyId);
                }
                if (reEncryptRequest.getDestinationKeyId() != null) {
                    String destinationKeyId = reEncryptRequest.getDestinationKeyId();
                    a.mo61786a("DestinationKeyId");
                    a.mo61781b(destinationKeyId);
                }
                if (reEncryptRequest.getDestinationEncryptionContext() != null) {
                    Map<String, String> destinationEncryptionContext = reEncryptRequest.getDestinationEncryptionContext();
                    a.mo61786a("DestinationEncryptionContext");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry2 : destinationEncryptionContext.entrySet()) {
                        String value2 = entry2.getValue();
                        if (value2 != null) {
                            a.mo61786a(entry2.getKey());
                            a.mo61781b(value2);
                        }
                    }
                    a.mo61779d();
                }
                if (reEncryptRequest.getSourceEncryptionAlgorithm() != null) {
                    String sourceEncryptionAlgorithm = reEncryptRequest.getSourceEncryptionAlgorithm();
                    a.mo61786a("SourceEncryptionAlgorithm");
                    a.mo61781b(sourceEncryptionAlgorithm);
                }
                if (reEncryptRequest.getDestinationEncryptionAlgorithm() != null) {
                    String destinationEncryptionAlgorithm = reEncryptRequest.getDestinationEncryptionAlgorithm();
                    a.mo61786a("DestinationEncryptionAlgorithm");
                    a.mo61781b(destinationEncryptionAlgorithm);
                }
                if (reEncryptRequest.getGrantTokens() != null) {
                    List<String> grantTokens = reEncryptRequest.getGrantTokens();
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
            throw new AmazonClientException("Invalid argument passed to marshall(ReEncryptRequest)");
        }
    }
}
