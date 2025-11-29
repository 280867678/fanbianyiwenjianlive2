package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.CreateKeyRequest;
import com.amazonaws.services.kms.model.Tag;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;

/* loaded from: classes2.dex */
public class CreateKeyRequestMarshaller implements Marshaller<Request<CreateKeyRequest>, CreateKeyRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<CreateKeyRequest> mo62079a(CreateKeyRequest createKeyRequest) {
        if (createKeyRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(createKeyRequest, "AWSKMS");
            defaultRequest.mo66330a("X-Amz-Target", "TrentService.CreateKey");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (createKeyRequest.getPolicy() != null) {
                    String policy = createKeyRequest.getPolicy();
                    a.mo61786a("Policy");
                    a.mo61781b(policy);
                }
                if (createKeyRequest.getDescription() != null) {
                    String description = createKeyRequest.getDescription();
                    a.mo61786a("Description");
                    a.mo61781b(description);
                }
                if (createKeyRequest.getKeyUsage() != null) {
                    String keyUsage = createKeyRequest.getKeyUsage();
                    a.mo61786a("KeyUsage");
                    a.mo61781b(keyUsage);
                }
                if (createKeyRequest.getCustomerMasterKeySpec() != null) {
                    String customerMasterKeySpec = createKeyRequest.getCustomerMasterKeySpec();
                    a.mo61786a("CustomerMasterKeySpec");
                    a.mo61781b(customerMasterKeySpec);
                }
                if (createKeyRequest.getOrigin() != null) {
                    String origin = createKeyRequest.getOrigin();
                    a.mo61786a("Origin");
                    a.mo61781b(origin);
                }
                if (createKeyRequest.getCustomKeyStoreId() != null) {
                    String customKeyStoreId = createKeyRequest.getCustomKeyStoreId();
                    a.mo61786a("CustomKeyStoreId");
                    a.mo61781b(customKeyStoreId);
                }
                if (createKeyRequest.getBypassPolicyLockoutSafetyCheck() != null) {
                    Boolean bypassPolicyLockoutSafetyCheck = createKeyRequest.getBypassPolicyLockoutSafetyCheck();
                    a.mo61786a("BypassPolicyLockoutSafetyCheck");
                    a.mo61783a(bypassPolicyLockoutSafetyCheck.booleanValue());
                }
                if (createKeyRequest.getTags() != null) {
                    List<Tag> tags = createKeyRequest.getTags();
                    a.mo61786a("Tags");
                    a.mo61790a();
                    for (Tag tag : tags) {
                        if (tag != null) {
                            TagJsonMarshaller.m63625a().m63624a(tag, a);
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
            throw new AmazonClientException("Invalid argument passed to marshall(CreateKeyRequest)");
        }
    }
}
