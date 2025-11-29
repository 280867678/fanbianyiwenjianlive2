package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.KeyMetadata;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
class KeyMetadataJsonMarshaller {

    /* renamed from: a */
    private static KeyMetadataJsonMarshaller f8190a;

    KeyMetadataJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63658a(KeyMetadata keyMetadata, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (keyMetadata.getAWSAccountId() != null) {
            String aWSAccountId = keyMetadata.getAWSAccountId();
            awsJsonWriter.mo61786a("AWSAccountId");
            awsJsonWriter.mo61781b(aWSAccountId);
        }
        if (keyMetadata.getKeyId() != null) {
            String keyId = keyMetadata.getKeyId();
            awsJsonWriter.mo61786a("KeyId");
            awsJsonWriter.mo61781b(keyId);
        }
        if (keyMetadata.getArn() != null) {
            String arn = keyMetadata.getArn();
            awsJsonWriter.mo61786a("Arn");
            awsJsonWriter.mo61781b(arn);
        }
        if (keyMetadata.getCreationDate() != null) {
            Date creationDate = keyMetadata.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        if (keyMetadata.getEnabled() != null) {
            Boolean enabled = keyMetadata.getEnabled();
            awsJsonWriter.mo61786a("Enabled");
            awsJsonWriter.mo61783a(enabled.booleanValue());
        }
        if (keyMetadata.getDescription() != null) {
            String description = keyMetadata.getDescription();
            awsJsonWriter.mo61786a("Description");
            awsJsonWriter.mo61781b(description);
        }
        if (keyMetadata.getKeyUsage() != null) {
            String keyUsage = keyMetadata.getKeyUsage();
            awsJsonWriter.mo61786a("KeyUsage");
            awsJsonWriter.mo61781b(keyUsage);
        }
        if (keyMetadata.getKeyState() != null) {
            String keyState = keyMetadata.getKeyState();
            awsJsonWriter.mo61786a("KeyState");
            awsJsonWriter.mo61781b(keyState);
        }
        if (keyMetadata.getDeletionDate() != null) {
            Date deletionDate = keyMetadata.getDeletionDate();
            awsJsonWriter.mo61786a("DeletionDate");
            awsJsonWriter.mo61784a(deletionDate);
        }
        if (keyMetadata.getValidTo() != null) {
            Date validTo = keyMetadata.getValidTo();
            awsJsonWriter.mo61786a("ValidTo");
            awsJsonWriter.mo61784a(validTo);
        }
        if (keyMetadata.getOrigin() != null) {
            String origin = keyMetadata.getOrigin();
            awsJsonWriter.mo61786a("Origin");
            awsJsonWriter.mo61781b(origin);
        }
        if (keyMetadata.getCustomKeyStoreId() != null) {
            String customKeyStoreId = keyMetadata.getCustomKeyStoreId();
            awsJsonWriter.mo61786a("CustomKeyStoreId");
            awsJsonWriter.mo61781b(customKeyStoreId);
        }
        if (keyMetadata.getCloudHsmClusterId() != null) {
            String cloudHsmClusterId = keyMetadata.getCloudHsmClusterId();
            awsJsonWriter.mo61786a("CloudHsmClusterId");
            awsJsonWriter.mo61781b(cloudHsmClusterId);
        }
        if (keyMetadata.getExpirationModel() != null) {
            String expirationModel = keyMetadata.getExpirationModel();
            awsJsonWriter.mo61786a("ExpirationModel");
            awsJsonWriter.mo61781b(expirationModel);
        }
        if (keyMetadata.getKeyManager() != null) {
            String keyManager = keyMetadata.getKeyManager();
            awsJsonWriter.mo61786a("KeyManager");
            awsJsonWriter.mo61781b(keyManager);
        }
        if (keyMetadata.getCustomerMasterKeySpec() != null) {
            String customerMasterKeySpec = keyMetadata.getCustomerMasterKeySpec();
            awsJsonWriter.mo61786a("CustomerMasterKeySpec");
            awsJsonWriter.mo61781b(customerMasterKeySpec);
        }
        if (keyMetadata.getEncryptionAlgorithms() != null) {
            List<String> encryptionAlgorithms = keyMetadata.getEncryptionAlgorithms();
            awsJsonWriter.mo61786a("EncryptionAlgorithms");
            awsJsonWriter.mo61790a();
            for (String str : encryptionAlgorithms) {
                if (str != null) {
                    awsJsonWriter.mo61781b(str);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (keyMetadata.getSigningAlgorithms() != null) {
            List<String> signingAlgorithms = keyMetadata.getSigningAlgorithms();
            awsJsonWriter.mo61786a("SigningAlgorithms");
            awsJsonWriter.mo61790a();
            for (String str2 : signingAlgorithms) {
                if (str2 != null) {
                    awsJsonWriter.mo61781b(str2);
                }
            }
            awsJsonWriter.mo61782b();
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static KeyMetadataJsonMarshaller m63659a() {
        if (f8190a == null) {
            f8190a = new KeyMetadataJsonMarshaller();
        }
        return f8190a;
    }
}
