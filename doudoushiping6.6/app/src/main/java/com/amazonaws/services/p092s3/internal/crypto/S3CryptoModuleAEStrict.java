package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.p092s3.internal.S3Direct;
import com.amazonaws.services.p092s3.model.CryptoConfiguration;
import com.amazonaws.services.p092s3.model.CryptoMode;
import com.amazonaws.services.p092s3.model.EncryptionMaterialsProvider;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.S3CryptoModuleAEStrict */
/* loaded from: classes2.dex */
class S3CryptoModuleAEStrict extends S3CryptoModuleAE {
    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModuleAE
    /* renamed from: a */
    protected final boolean mo63061a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public S3CryptoModuleAEStrict(AWSKMSClient aWSKMSClient, S3Direct s3Direct, AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        super(aWSKMSClient, s3Direct, aWSCredentialsProvider, encryptionMaterialsProvider, cryptoConfiguration);
        if (cryptoConfiguration.getCryptoMode() != CryptoMode.StrictAuthenticatedEncryption) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModuleBase
    /* renamed from: a */
    public void mo63058a(ContentCryptoMaterial contentCryptoMaterial, S3ObjectWrapper s3ObjectWrapper) {
        if (!ContentCryptoScheme.f8494f.equals(contentCryptoMaterial.m63183b())) {
            throw new SecurityException("S3 object [bucket: " + s3ObjectWrapper.m62998d() + ", key: " + s3ObjectWrapper.m62997e() + "] not encrypted using authenticated encryption");
        }
    }
}
