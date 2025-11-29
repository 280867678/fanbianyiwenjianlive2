package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.DefaultAWSCredentialsProviderChain;
import com.amazonaws.internal.SdkFilterInputStream;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.p092s3.internal.S3Direct;
import com.amazonaws.services.p092s3.model.CryptoConfiguration;
import com.amazonaws.services.p092s3.model.CryptoMode;
import com.amazonaws.services.p092s3.model.EncryptionMaterialsProvider;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import java.io.File;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.S3CryptoModuleEO */
/* loaded from: classes2.dex */
class S3CryptoModuleEO extends S3CryptoModuleBase<MultipartUploadCbcContext> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public S3CryptoModuleEO(AWSKMSClient aWSKMSClient, S3Direct s3Direct, AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        super(aWSKMSClient, s3Direct, aWSCredentialsProvider, encryptionMaterialsProvider, cryptoConfiguration);
        if (cryptoConfiguration.getCryptoMode() != CryptoMode.EncryptionOnly) {
            throw new IllegalArgumentException();
        }
    }

    S3CryptoModuleEO(S3Direct s3Direct, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        this(null, s3Direct, new DefaultAWSCredentialsProviderChain(), encryptionMaterialsProvider, cryptoConfiguration);
    }

    S3CryptoModuleEO(AWSKMSClient aWSKMSClient, S3Direct s3Direct, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        this(aWSKMSClient, s3Direct, new DefaultAWSCredentialsProviderChain(), encryptionMaterialsProvider, cryptoConfiguration);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public S3Object mo63021a(GetObjectRequest getObjectRequest) {
        throw new IllegalStateException();
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public ObjectMetadata mo63020a(GetObjectRequest getObjectRequest, File file) {
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final MultipartUploadCbcContext mo63019a(InitiateMultipartUploadRequest initiateMultipartUploadRequest, ContentCryptoMaterial contentCryptoMaterial) {
        MultipartUploadCbcContext multipartUploadCbcContext = new MultipartUploadCbcContext(initiateMultipartUploadRequest.getBucketName(), initiateMultipartUploadRequest.getKey(), contentCryptoMaterial);
        multipartUploadCbcContext.m63079a(contentCryptoMaterial.m63177d().m63211i());
        return multipartUploadCbcContext;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void mo63022a(MultipartUploadCbcContext multipartUploadCbcContext, SdkFilterInputStream sdkFilterInputStream) {
        multipartUploadCbcContext.m63079a(((ByteRangeCapturingInputStream) sdkFilterInputStream).m63224a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final ByteRangeCapturingInputStream mo63026a(CipherLiteInputStream cipherLiteInputStream, long j) {
        return new ByteRangeCapturingInputStream(cipherLiteInputStream, j - this.f8551e.mo63159d(), j);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModuleBase
    /* renamed from: b */
    final long mo63016b(UploadPartRequest uploadPartRequest) {
        long j;
        if (uploadPartRequest.getFile() != null) {
            if (uploadPartRequest.getPartSize() > 0) {
                j = uploadPartRequest.getPartSize();
            } else {
                j = uploadPartRequest.getFile().length();
            }
        } else if (uploadPartRequest.getInputStream() == null) {
            return -1L;
        } else {
            j = uploadPartRequest.getPartSize();
        }
        long d = this.f8551e.mo63159d();
        return j + (d - (j % d));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final CipherLite mo63023a(MultipartUploadCbcContext multipartUploadCbcContext) {
        return multipartUploadCbcContext.m63071b().m63217a(multipartUploadCbcContext.m63080a());
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModuleBase
    /* renamed from: a */
    protected final long mo63027a(long j) {
        long d = this.f8551e.mo63159d();
        return j + (d - (j % d));
    }
}
