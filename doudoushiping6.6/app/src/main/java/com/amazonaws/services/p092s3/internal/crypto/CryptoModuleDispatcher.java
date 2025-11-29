package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.p092s3.internal.S3Direct;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p092s3.model.CopyPartRequest;
import com.amazonaws.services.p092s3.model.CopyPartResult;
import com.amazonaws.services.p092s3.model.CryptoConfiguration;
import com.amazonaws.services.p092s3.model.CryptoMode;
import com.amazonaws.services.p092s3.model.EncryptionMaterialsProvider;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.PutInstructionFileRequest;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.PutObjectResult;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.UploadObjectRequest;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.services.p092s3.model.UploadPartResult;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.CryptoModuleDispatcher */
/* loaded from: classes2.dex */
public class CryptoModuleDispatcher extends S3CryptoModule<MultipartUploadContext> {

    /* renamed from: a */
    private final CryptoMode f8503a;

    /* renamed from: b */
    private final S3CryptoModuleEO f8504b;

    /* renamed from: c */
    private final S3CryptoModuleAE f8505c;

    public CryptoModuleDispatcher(AWSKMSClient aWSKMSClient, S3Direct s3Direct, AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        CryptoConfiguration clone = cryptoConfiguration.clone();
        if (clone.getCryptoMode() == null) {
            clone.setCryptoMode(CryptoMode.EncryptionOnly);
        }
        CryptoConfiguration readOnly = clone.readOnly();
        this.f8503a = readOnly.getCryptoMode();
        int i = C30641.f8506a[this.f8503a.ordinal()];
        if (i == 1) {
            this.f8505c = new S3CryptoModuleAEStrict(aWSKMSClient, s3Direct, aWSCredentialsProvider, encryptionMaterialsProvider, readOnly);
            this.f8504b = null;
        } else if (i == 2) {
            this.f8505c = new S3CryptoModuleAE(aWSKMSClient, s3Direct, aWSCredentialsProvider, encryptionMaterialsProvider, readOnly);
            this.f8504b = null;
        } else if (i == 3) {
            this.f8504b = new S3CryptoModuleEO(aWSKMSClient, s3Direct, aWSCredentialsProvider, encryptionMaterialsProvider, readOnly);
            CryptoConfiguration clone2 = readOnly.clone();
            try {
                clone2.setCryptoMode(CryptoMode.AuthenticatedEncryption);
            } catch (UnsupportedOperationException unused) {
            }
            this.f8505c = new S3CryptoModuleAE(aWSKMSClient, s3Direct, aWSCredentialsProvider, encryptionMaterialsProvider, clone2.readOnly());
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: com.amazonaws.services.s3.internal.crypto.CryptoModuleDispatcher$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C30641 {

        /* renamed from: a */
        static final /* synthetic */ int[] f8506a = new int[CryptoMode.values().length];

        static {
            try {
                f8506a[CryptoMode.StrictAuthenticatedEncryption.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8506a[CryptoMode.AuthenticatedEncryption.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8506a[CryptoMode.EncryptionOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public PutObjectResult mo63043a(PutObjectRequest putObjectRequest) {
        if (this.f8503a == CryptoMode.EncryptionOnly) {
            return this.f8504b.mo63043a(putObjectRequest);
        }
        return this.f8505c.mo63043a(putObjectRequest);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public S3Object mo63021a(GetObjectRequest getObjectRequest) {
        return this.f8505c.mo63021a(getObjectRequest);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public ObjectMetadata mo63020a(GetObjectRequest getObjectRequest, File file) {
        return this.f8505c.mo63020a(getObjectRequest, file);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public CompleteMultipartUploadResult mo63052a(CompleteMultipartUploadRequest completeMultipartUploadRequest) {
        if (this.f8503a == CryptoMode.EncryptionOnly) {
            return this.f8504b.mo63052a(completeMultipartUploadRequest);
        }
        return this.f8505c.mo63052a(completeMultipartUploadRequest);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public void mo63056a(AbortMultipartUploadRequest abortMultipartUploadRequest) {
        if (this.f8503a == CryptoMode.EncryptionOnly) {
            this.f8504b.mo63056a(abortMultipartUploadRequest);
        } else {
            this.f8505c.mo63056a(abortMultipartUploadRequest);
        }
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public InitiateMultipartUploadResult mo63046a(InitiateMultipartUploadRequest initiateMultipartUploadRequest) {
        if (this.f8503a == CryptoMode.EncryptionOnly) {
            return this.f8504b.mo63046a(initiateMultipartUploadRequest);
        }
        return this.f8505c.mo63046a(initiateMultipartUploadRequest);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public UploadPartResult mo63038a(UploadPartRequest uploadPartRequest) {
        if (this.f8503a == CryptoMode.EncryptionOnly) {
            return this.f8504b.mo63038a(uploadPartRequest);
        }
        return this.f8505c.mo63038a(uploadPartRequest);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public CopyPartResult mo63051a(CopyPartRequest copyPartRequest) {
        if (this.f8503a == CryptoMode.EncryptionOnly) {
            return this.f8504b.mo63051a(copyPartRequest);
        }
        return this.f8505c.mo63051a(copyPartRequest);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public PutObjectResult mo63044a(PutInstructionFileRequest putInstructionFileRequest) {
        if (this.f8503a == CryptoMode.EncryptionOnly) {
            return this.f8504b.mo63044a(putInstructionFileRequest);
        }
        return this.f8505c.mo63044a(putInstructionFileRequest);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public void mo63039a(UploadObjectRequest uploadObjectRequest, String str, OutputStream outputStream) throws IOException {
        if (this.f8503a == CryptoMode.EncryptionOnly) {
            this.f8504b.mo63039a(uploadObjectRequest, str, outputStream);
        } else {
            this.f8505c.mo63039a(uploadObjectRequest, str, outputStream);
        }
    }
}
