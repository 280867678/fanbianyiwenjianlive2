package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.DefaultAWSCredentialsProviderChain;
import com.amazonaws.internal.SdkFilterInputStream;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.p092s3.AmazonS3EncryptionClient;
import com.amazonaws.services.p092s3.internal.S3Direct;
import com.amazonaws.services.p092s3.model.CryptoConfiguration;
import com.amazonaws.services.p092s3.model.CryptoMode;
import com.amazonaws.services.p092s3.model.EncryptedGetObjectRequest;
import com.amazonaws.services.p092s3.model.EncryptionMaterialsProvider;
import com.amazonaws.services.p092s3.model.ExtraMaterialsDescription;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.S3ObjectId;
import com.amazonaws.services.p092s3.model.S3ObjectInputStream;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.util.IOUtils;
import com.amazonaws.util.json.JsonUtils;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.S3CryptoModuleAE */
/* loaded from: classes2.dex */
class S3CryptoModuleAE extends S3CryptoModuleBase<MultipartUploadCryptoContext> {

    /* renamed from: j */
    private static final int f8543j = 8;

    /* renamed from: k */
    private static final int f8544k = 10240;

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModuleBase
    /* renamed from: a */
    final SdkFilterInputStream mo63026a(CipherLiteInputStream cipherLiteInputStream, long j) {
        return cipherLiteInputStream;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModuleBase
    /* renamed from: a */
    final void mo63022a(MultipartUploadCryptoContext multipartUploadCryptoContext, SdkFilterInputStream sdkFilterInputStream) {
    }

    /* renamed from: a */
    protected boolean mo63061a() {
        return false;
    }

    static {
        CryptoRuntime.m63151b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public S3CryptoModuleAE(AWSKMSClient aWSKMSClient, S3Direct s3Direct, AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        super(aWSKMSClient, s3Direct, aWSCredentialsProvider, encryptionMaterialsProvider, cryptoConfiguration);
        CryptoMode cryptoMode = cryptoConfiguration.getCryptoMode();
        if (cryptoMode != CryptoMode.StrictAuthenticatedEncryption && cryptoMode != CryptoMode.AuthenticatedEncryption) {
            throw new IllegalArgumentException();
        }
    }

    S3CryptoModuleAE(S3Direct s3Direct, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        this(null, s3Direct, new DefaultAWSCredentialsProviderChain(), encryptionMaterialsProvider, cryptoConfiguration);
    }

    S3CryptoModuleAE(AWSKMSClient aWSKMSClient, S3Direct s3Direct, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        this(aWSKMSClient, s3Direct, new DefaultAWSCredentialsProviderChain(), encryptionMaterialsProvider, cryptoConfiguration);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public S3Object mo63021a(GetObjectRequest getObjectRequest) {
        m63059a((S3CryptoModuleAE) getObjectRequest, AmazonS3EncryptionClient.f8222k);
        long[] range = getObjectRequest.getRange();
        if (!mo63061a() || (range == null && getObjectRequest.getPartNumber() == null)) {
            long[] a = m63034a(range);
            if (a != null) {
                getObjectRequest.setRange(a[0], a[1]);
            }
            S3Object a2 = this.f8554h.mo63279a(getObjectRequest);
            String str = null;
            if (a2 == null) {
                return null;
            }
            if (getObjectRequest instanceof EncryptedGetObjectRequest) {
                str = ((EncryptedGetObjectRequest) getObjectRequest).getInstructionFileSuffix();
            }
            String str2 = str;
            if (str2 != null) {
                try {
                    if (!str2.trim().isEmpty()) {
                        return m63063a(getObjectRequest, range, a, a2, str2);
                    }
                } catch (Error e) {
                    IOUtils.closeQuietly(a2, this.f8549c);
                    throw e;
                } catch (RuntimeException e2) {
                    IOUtils.closeQuietly(a2, this.f8549c);
                    throw e2;
                }
            }
            return m63064a(getObjectRequest, range, a, a2);
        }
        throw new SecurityException("Range get and getting a part are not allowed in strict crypto mode");
    }

    /* renamed from: a */
    private S3Object m63064a(GetObjectRequest getObjectRequest, long[] jArr, long[] jArr2, S3Object s3Object) {
        S3ObjectWrapper s3ObjectWrapper = new S3ObjectWrapper(s3Object, getObjectRequest.getS3ObjectId());
        if (s3ObjectWrapper.m62994h()) {
            return m63066a(getObjectRequest, jArr, jArr2, s3ObjectWrapper);
        }
        S3ObjectWrapper a = m63040a(getObjectRequest.getS3ObjectId(), (String) null);
        if (a != null) {
            try {
                if (a.m62995g()) {
                    return m63065a(getObjectRequest, jArr, jArr2, s3ObjectWrapper, a);
                }
            } finally {
                IOUtils.closeQuietly(a, this.f8549c);
            }
        }
        if (mo63061a() || !this.f8552f.isIgnoreMissingInstructionFile()) {
            IOUtils.closeQuietly(s3ObjectWrapper, this.f8549c);
            throw new SecurityException("Instruction file not found for S3 object with bucket name: " + s3Object.getBucketName() + ", key: " + s3Object.getKey());
        }
        this.f8549c.mo65844d(String.format("Unable to detect encryption information for object '%s' in bucket '%s'. Returning object without decryption.", s3Object.getKey(), s3Object.getBucketName()));
        return m63067a(s3ObjectWrapper, jArr, (Map<String, String>) null).m62992j();
    }

    /* renamed from: a */
    private S3Object m63063a(GetObjectRequest getObjectRequest, long[] jArr, long[] jArr2, S3Object s3Object, String str) {
        S3ObjectId s3ObjectId = getObjectRequest.getS3ObjectId();
        S3ObjectWrapper a = m63040a(s3ObjectId, str);
        if (a != null) {
            try {
                if (a.m62995g()) {
                    return m63065a(getObjectRequest, jArr, jArr2, new S3ObjectWrapper(s3Object, s3ObjectId), a);
                }
                throw new AmazonClientException("Invalid Instruction file with suffix " + str + " detected for " + s3Object);
            } finally {
                IOUtils.closeQuietly(a, this.f8549c);
            }
        } else {
            throw new AmazonClientException("Instruction file with suffix " + str + " is not found for " + s3Object);
        }
    }

    /* renamed from: a */
    private S3Object m63065a(GetObjectRequest getObjectRequest, long[] jArr, long[] jArr2, S3ObjectWrapper s3ObjectWrapper, S3ObjectWrapper s3ObjectWrapper2) {
        ExtraMaterialsDescription extraMaterialsDescription = ExtraMaterialsDescription.NONE;
        boolean a = mo63061a();
        if (getObjectRequest instanceof EncryptedGetObjectRequest) {
            EncryptedGetObjectRequest encryptedGetObjectRequest = (EncryptedGetObjectRequest) getObjectRequest;
            extraMaterialsDescription = encryptedGetObjectRequest.getExtraMaterialDescription();
            if (!a) {
                a = encryptedGetObjectRequest.isKeyWrapExpected();
            }
        }
        Map<String, String> unmodifiableMap = Collections.unmodifiableMap(JsonUtils.m61771a(s3ObjectWrapper2.m62993i()));
        ContentCryptoMaterial a2 = ContentCryptoMaterial.m63190a(unmodifiableMap, this.f8548b, this.f8552f.getCryptoProvider(), jArr2, extraMaterialsDescription, a, this.f8555i);
        mo63058a(a2, s3ObjectWrapper);
        return m63067a(m63068a(s3ObjectWrapper, a2, jArr2), jArr, unmodifiableMap).m62992j();
    }

    /* renamed from: a */
    private S3Object m63066a(GetObjectRequest getObjectRequest, long[] jArr, long[] jArr2, S3ObjectWrapper s3ObjectWrapper) {
        ExtraMaterialsDescription extraMaterialsDescription = ExtraMaterialsDescription.NONE;
        boolean a = mo63061a();
        if (getObjectRequest instanceof EncryptedGetObjectRequest) {
            EncryptedGetObjectRequest encryptedGetObjectRequest = (EncryptedGetObjectRequest) getObjectRequest;
            extraMaterialsDescription = encryptedGetObjectRequest.getExtraMaterialDescription();
            if (!a) {
                a = encryptedGetObjectRequest.isKeyWrapExpected();
            }
        }
        ContentCryptoMaterial a2 = ContentCryptoMaterial.m63196a(s3ObjectWrapper.m63003b(), this.f8548b, this.f8552f.getCryptoProvider(), jArr2, extraMaterialsDescription, a, this.f8555i);
        mo63058a(a2, s3ObjectWrapper);
        return m63067a(m63068a(s3ObjectWrapper, a2, jArr2), jArr, (Map<String, String>) null).m62992j();
    }

    /* renamed from: a */
    protected final S3ObjectWrapper m63067a(S3ObjectWrapper s3ObjectWrapper, long[] jArr, Map<String, String> map) {
        if (jArr == null) {
            return s3ObjectWrapper;
        }
        long instanceLength = (s3ObjectWrapper.m63003b().getInstanceLength() - (s3ObjectWrapper.m63004a(map).mo63156g() / 8)) - 1;
        if (jArr[1] > instanceLength) {
            jArr[1] = instanceLength;
            if (jArr[0] > jArr[1]) {
                IOUtils.closeQuietly(s3ObjectWrapper.m63000c(), this.f8549c);
                s3ObjectWrapper.m63006a(new ByteArrayInputStream(new byte[0]));
                return s3ObjectWrapper;
            }
        }
        if (jArr[0] > jArr[1]) {
            return s3ObjectWrapper;
        }
        try {
            S3ObjectInputStream c = s3ObjectWrapper.m63000c();
            s3ObjectWrapper.m63007a(new S3ObjectInputStream(new AdjustedRangeInputStream(c, jArr[0], jArr[1]), c.m62533a()));
            return s3ObjectWrapper;
        } catch (IOException e) {
            throw new AmazonClientException("Error adjusting output to desired byte range: " + e.getMessage());
        }
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public ObjectMetadata mo63020a(GetObjectRequest getObjectRequest, File file) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        m63062a(file, "The destination file parameter must be specified when downloading an object directly to a file");
        S3Object a = mo63021a(getObjectRequest);
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            if (a == null) {
                return null;
            }
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            } catch (IOException e2) {
                e = e2;
            }
            try {
                byte[] bArr = new byte[f8544k];
                while (true) {
                    int read = a.getObjectContent().read(bArr);
                    if (read > -1) {
                        bufferedOutputStream.write(bArr, 0, read);
                    } else {
                        IOUtils.closeQuietly(bufferedOutputStream, this.f8549c);
                        IOUtils.closeQuietly(a.getObjectContent(), this.f8549c);
                        return a.getObjectMetadata();
                    }
                }
            } catch (IOException e3) {
                e = e3;
                throw new AmazonClientException("Unable to store object contents to disk: " + e.getMessage(), e);
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream2 = bufferedOutputStream;
                IOUtils.closeQuietly(bufferedOutputStream2, this.f8549c);
                IOUtils.closeQuietly(a.getObjectContent(), this.f8549c);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModuleBase
    /* renamed from: a */
    final MultipartUploadCryptoContext mo63019a(InitiateMultipartUploadRequest initiateMultipartUploadRequest, ContentCryptoMaterial contentCryptoMaterial) {
        return new MultipartUploadCryptoContext(initiateMultipartUploadRequest.getBucketName(), initiateMultipartUploadRequest.getKey(), contentCryptoMaterial);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModuleBase
    /* renamed from: a */
    final CipherLite mo63023a(MultipartUploadCryptoContext multipartUploadCryptoContext) {
        return multipartUploadCryptoContext.m63071b();
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModuleBase
    /* renamed from: b */
    final long mo63016b(UploadPartRequest uploadPartRequest) {
        return uploadPartRequest.getPartSize() + (this.f8551e.mo63156g() / 8);
    }

    /* renamed from: a */
    private S3ObjectWrapper m63068a(S3ObjectWrapper s3ObjectWrapper, ContentCryptoMaterial contentCryptoMaterial, long[] jArr) {
        S3ObjectInputStream c = s3ObjectWrapper.m63000c();
        s3ObjectWrapper.m63007a(new S3ObjectInputStream(new CipherLiteInputStream(c, contentCryptoMaterial.m63177d(), 2048), c.m62533a()));
        return s3ObjectWrapper;
    }

    /* renamed from: a */
    private void m63062a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModuleBase
    /* renamed from: a */
    protected final long mo63027a(long j) {
        return j + (this.f8551e.mo63156g() / 8);
    }
}
