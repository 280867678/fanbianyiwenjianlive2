package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.s3.internal.S3Direct;
import com.amazonaws.services.s3.model.CryptoConfiguration;
import com.amazonaws.services.s3.model.CryptoMode;
import com.amazonaws.services.s3.model.EncryptionMaterialsProvider;

@Deprecated
class S3CryptoModuleAEStrict extends S3CryptoModuleAE {
    protected final boolean isStrict() {
        return true;
    }

    S3CryptoModuleAEStrict(AWSKMSClient aWSKMSClient, S3Direct s3Direct, AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        super(aWSKMSClient, s3Direct, aWSCredentialsProvider, encryptionMaterialsProvider, cryptoConfiguration);
        if (cryptoConfiguration.getCryptoMode() != CryptoMode.StrictAuthenticatedEncryption) {
            throw new IllegalArgumentException();
        }
    }

    protected void securityCheck(ContentCryptoMaterial contentCryptoMaterial, S3ObjectWrapper s3ObjectWrapper) {
        if (ContentCryptoScheme.AES_GCM.equals(contentCryptoMaterial.getContentCryptoScheme()) == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("S3 object [bucket: ");
            stringBuilder.append(s3ObjectWrapper.getBucketName());
            stringBuilder.append(", key: ");
            stringBuilder.append(s3ObjectWrapper.getKey());
            stringBuilder.append("] not encrypted using authenticated encryption");
            throw new SecurityException(stringBuilder.toString());
        }
    }
}
