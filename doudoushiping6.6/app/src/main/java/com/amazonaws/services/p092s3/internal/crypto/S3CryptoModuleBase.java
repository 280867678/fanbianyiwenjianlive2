package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.internal.ReleasableInputStream;
import com.amazonaws.internal.ResettableInputStream;
import com.amazonaws.internal.SdkFilterInputStream;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.kms.model.GenerateDataKeyRequest;
import com.amazonaws.services.kms.model.GenerateDataKeyResult;
import com.amazonaws.services.p092s3.AmazonS3EncryptionClient;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.internal.InputSubstream;
import com.amazonaws.services.p092s3.internal.S3Direct;
import com.amazonaws.services.p092s3.internal.crypto.MultipartUploadCryptoContext;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.AbstractPutObjectRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p092s3.model.CopyPartRequest;
import com.amazonaws.services.p092s3.model.CopyPartResult;
import com.amazonaws.services.p092s3.model.CryptoConfiguration;
import com.amazonaws.services.p092s3.model.CryptoMode;
import com.amazonaws.services.p092s3.model.CryptoStorageMode;
import com.amazonaws.services.p092s3.model.EncryptionMaterials;
import com.amazonaws.services.p092s3.model.EncryptionMaterialsAccessor;
import com.amazonaws.services.p092s3.model.EncryptionMaterialsFactory;
import com.amazonaws.services.p092s3.model.EncryptionMaterialsProvider;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.p092s3.model.InstructionFileId;
import com.amazonaws.services.p092s3.model.MaterialsDescriptionProvider;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.PutInstructionFileRequest;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.PutObjectResult;
import com.amazonaws.services.p092s3.model.S3DataSource;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.S3ObjectId;
import com.amazonaws.services.p092s3.model.UploadObjectRequest;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.services.p092s3.model.UploadPartResult;
import com.amazonaws.services.p092s3.util.Mimetypes;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.IOUtils;
import com.amazonaws.util.LengthCheckInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.JsonUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase */
/* loaded from: classes2.dex */
public abstract class S3CryptoModuleBase<T extends MultipartUploadCryptoContext> extends S3CryptoModule<T> {

    /* renamed from: a */
    protected static final int f8545a = 2048;

    /* renamed from: j */
    private static final boolean f8546j = true;

    /* renamed from: k */
    private static final int f8547k = 9;

    /* renamed from: b */
    protected final EncryptionMaterialsProvider f8548b;

    /* renamed from: c */
    protected final Log f8549c;

    /* renamed from: d */
    protected final S3CryptoScheme f8550d;

    /* renamed from: e */
    protected final ContentCryptoScheme f8551e;

    /* renamed from: f */
    protected final CryptoConfiguration f8552f;

    /* renamed from: g */
    protected final Map<String, T> f8553g;

    /* renamed from: h */
    protected final S3Direct f8554h;

    /* renamed from: i */
    protected final AWSKMSClient f8555i;

    /* renamed from: a */
    protected abstract long mo63027a(long j);

    /* renamed from: a */
    abstract <I extends CipherLiteInputStream> SdkFilterInputStream mo63026a(I i, long j);

    /* renamed from: a */
    abstract CipherLite mo63023a(T t);

    /* renamed from: a */
    abstract T mo63019a(InitiateMultipartUploadRequest initiateMultipartUploadRequest, ContentCryptoMaterial contentCryptoMaterial);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo63058a(ContentCryptoMaterial contentCryptoMaterial, S3ObjectWrapper s3ObjectWrapper) {
    }

    /* renamed from: a */
    abstract void mo63022a(T t, SdkFilterInputStream sdkFilterInputStream);

    /* renamed from: b */
    abstract long mo63016b(UploadPartRequest uploadPartRequest);

    /* JADX INFO: Access modifiers changed from: protected */
    public S3CryptoModuleBase(AWSKMSClient aWSKMSClient, S3Direct s3Direct, AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        this.f8549c = LogFactory.m65837a(getClass());
        this.f8553g = Collections.synchronizedMap(new HashMap());
        if (cryptoConfiguration.isReadOnly()) {
            this.f8548b = encryptionMaterialsProvider;
            this.f8554h = s3Direct;
            this.f8552f = cryptoConfiguration;
            this.f8550d = S3CryptoScheme.m63014a(cryptoConfiguration.getCryptoMode());
            this.f8551e = this.f8550d.m63012b();
            this.f8555i = aWSKMSClient;
            return;
        }
        throw new IllegalArgumentException("The crypto configuration parameter is required to be read-only");
    }

    protected S3CryptoModuleBase(S3Direct s3Direct, AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        this.f8549c = LogFactory.m65837a(getClass());
        this.f8553g = Collections.synchronizedMap(new HashMap());
        this.f8548b = encryptionMaterialsProvider;
        this.f8554h = s3Direct;
        this.f8552f = cryptoConfiguration;
        this.f8550d = S3CryptoScheme.m63014a(cryptoConfiguration.getCryptoMode());
        this.f8551e = this.f8550d.m63012b();
        this.f8555i = null;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public PutObjectResult mo63043a(PutObjectRequest putObjectRequest) {
        m63059a((S3CryptoModuleBase<T>) putObjectRequest, AmazonS3EncryptionClient.f8222k);
        if (this.f8552f.getStorageMode() == CryptoStorageMode.InstructionFile) {
            return m63028c(putObjectRequest);
        }
        return m63031b(putObjectRequest);
    }

    /* renamed from: b */
    private PutObjectResult m63031b(PutObjectRequest putObjectRequest) {
        ContentCryptoMaterial a = m63060a((AmazonWebServiceRequest) putObjectRequest);
        File file = putObjectRequest.getFile();
        InputStream inputStream = putObjectRequest.getInputStream();
        PutObjectRequest putObjectRequest2 = (PutObjectRequest) m63055a((S3CryptoModuleBase<T>) putObjectRequest, a);
        putObjectRequest.setMetadata(m63045a(putObjectRequest.getMetadata(), putObjectRequest.getFile(), a));
        try {
            return this.f8554h.mo63276a(putObjectRequest2);
        } finally {
            S3DataSource.Utils.cleanupDataSource(putObjectRequest, file, inputStream, putObjectRequest2.getInputStream(), this.f8549c);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: c */
    private PutObjectResult m63028c(PutObjectRequest putObjectRequest) {
        File file = putObjectRequest.getFile();
        InputStream inputStream = putObjectRequest.getInputStream();
        PutObjectRequest withInputStream = putObjectRequest.clone().withFile((File) null).withInputStream((InputStream) null);
        withInputStream.setKey(withInputStream.getKey() + ".instruction");
        ContentCryptoMaterial a = m63060a((AmazonWebServiceRequest) putObjectRequest);
        PutObjectRequest putObjectRequest2 = (PutObjectRequest) m63055a((S3CryptoModuleBase<T>) putObjectRequest, a);
        try {
            PutObjectResult a2 = this.f8554h.mo63276a(putObjectRequest2);
            S3DataSource.Utils.cleanupDataSource(putObjectRequest, file, inputStream, putObjectRequest2.getInputStream(), this.f8549c);
            this.f8554h.mo63276a(m63042a(withInputStream, a));
            return a2;
        } catch (Throwable th) {
            S3DataSource.Utils.cleanupDataSource(putObjectRequest, file, inputStream, putObjectRequest2.getInputStream(), this.f8549c);
            throw th;
        }
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public final void mo63056a(AbortMultipartUploadRequest abortMultipartUploadRequest) {
        this.f8554h.mo63282a(abortMultipartUploadRequest);
        this.f8553g.remove(abortMultipartUploadRequest.getUploadId());
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public final CopyPartResult mo63051a(CopyPartRequest copyPartRequest) {
        T t = this.f8553g.get(copyPartRequest.getUploadId());
        CopyPartResult a = this.f8554h.mo63280a(copyPartRequest);
        if (t != null && !t.m63074f()) {
            t.m63077a(true);
        }
        return a;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public InitiateMultipartUploadResult mo63046a(InitiateMultipartUploadRequest initiateMultipartUploadRequest) {
        m63059a((S3CryptoModuleBase<T>) initiateMultipartUploadRequest, AmazonS3EncryptionClient.f8222k);
        ContentCryptoMaterial a = m63060a((AmazonWebServiceRequest) initiateMultipartUploadRequest);
        if (this.f8552f.getStorageMode() == CryptoStorageMode.ObjectMetadata) {
            ObjectMetadata objectMetadata = initiateMultipartUploadRequest.getObjectMetadata();
            if (objectMetadata == null) {
                objectMetadata = new ObjectMetadata();
            }
            initiateMultipartUploadRequest.setObjectMetadata(m63045a(objectMetadata, (File) null, a));
        }
        InitiateMultipartUploadResult a2 = this.f8554h.mo63277a(initiateMultipartUploadRequest);
        T a3 = mo63019a(initiateMultipartUploadRequest, a);
        if (initiateMultipartUploadRequest instanceof MaterialsDescriptionProvider) {
            a3.m63078a(((MaterialsDescriptionProvider) initiateMultipartUploadRequest).getMaterialsDescription());
        }
        this.f8553g.put(a2.m62877c(), a3);
        return a2;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public UploadPartResult mo63038a(UploadPartRequest uploadPartRequest) {
        CipherLiteInputStream cipherLiteInputStream;
        Throwable th;
        m63059a((S3CryptoModuleBase<T>) uploadPartRequest, AmazonS3EncryptionClient.f8222k);
        int d = this.f8551e.mo63159d();
        boolean isLastPart = uploadPartRequest.isLastPart();
        String uploadId = uploadPartRequest.getUploadId();
        long partSize = uploadPartRequest.getPartSize();
        boolean z = 0 == partSize % ((long) d);
        if (isLastPart || z) {
            T t = this.f8553g.get(uploadId);
            if (t != null) {
                t.m63072a(uploadPartRequest.getPartNumber());
                CipherLite a = mo63023a((S3CryptoModuleBase<T>) t);
                File file = uploadPartRequest.getFile();
                InputStream inputStream = uploadPartRequest.getInputStream();
                try {
                    cipherLiteInputStream = m63037a(uploadPartRequest, a);
                    try {
                        SdkFilterInputStream a2 = mo63026a((S3CryptoModuleBase<T>) cipherLiteInputStream, partSize);
                        uploadPartRequest.setInputStream(a2);
                        uploadPartRequest.setFile(null);
                        uploadPartRequest.setFileOffset(0L);
                        if (isLastPart) {
                            long b = mo63016b(uploadPartRequest);
                            if (b > -1) {
                                uploadPartRequest.setPartSize(b);
                            }
                            if (t.m63074f()) {
                                throw new AmazonClientException("This part was specified as the last part in a multipart upload, but a previous part was already marked as the last part.  Only the last part of the upload should be marked as the last part.");
                            }
                        }
                        UploadPartResult a3 = this.f8554h.mo63275a(uploadPartRequest);
                        S3DataSource.Utils.cleanupDataSource(uploadPartRequest, file, inputStream, a2, this.f8549c);
                        t.m63069h();
                        if (isLastPart) {
                            t.m63077a(true);
                        }
                        mo63022a((S3CryptoModuleBase<T>) t, a2);
                        return a3;
                    } catch (Throwable th2) {
                        th = th2;
                        S3DataSource.Utils.cleanupDataSource(uploadPartRequest, file, inputStream, cipherLiteInputStream, this.f8549c);
                        t.m63069h();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cipherLiteInputStream = null;
                }
            } else {
                throw new AmazonClientException("No client-side information available on upload ID " + uploadId);
            }
        } else {
            throw new AmazonClientException("Invalid part size: part sizes for encrypted multipart uploads must be multiples of the cipher block size (" + d + ") with the exception of the last part.");
        }
    }

    /* renamed from: a */
    protected final CipherLiteInputStream m63037a(UploadPartRequest uploadPartRequest, CipherLite cipherLite) {
        Exception e;
        InputStream inputStream;
        File file = uploadPartRequest.getFile();
        InputStream inputStream2 = uploadPartRequest.getInputStream();
        InputStream inputStream3 = null;
        try {
            if (file != null) {
                inputStream = new ResettableInputStream(file);
            } else if (inputStream2 != null) {
                inputStream = inputStream2;
            } else {
                throw new IllegalArgumentException("A File or InputStream must be specified when uploading part");
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            InputSubstream inputSubstream = new InputSubstream(inputStream, uploadPartRequest.getFileOffset(), uploadPartRequest.getPartSize(), uploadPartRequest.isLastPart());
            if (cipherLite.mo63089l()) {
                return new CipherLiteInputStream(inputSubstream, cipherLite, 2048, true, uploadPartRequest.isLastPart());
            }
            return new RenewableCipherLiteInputStream(inputSubstream, cipherLite, 2048, true, uploadPartRequest.isLastPart());
        } catch (Exception e3) {
            e = e3;
            inputStream3 = inputStream;
            S3DataSource.Utils.cleanupDataSource(uploadPartRequest, file, inputStream2, inputStream3, this.f8549c);
            throw new AmazonClientException("Unable to create cipher input stream", e);
        }
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public CompleteMultipartUploadResult mo63052a(CompleteMultipartUploadRequest completeMultipartUploadRequest) {
        m63059a((S3CryptoModuleBase<T>) completeMultipartUploadRequest, AmazonS3EncryptionClient.f8222k);
        String uploadId = completeMultipartUploadRequest.getUploadId();
        T t = this.f8553g.get(uploadId);
        if (t == null || t.m63074f()) {
            CompleteMultipartUploadResult a = this.f8554h.mo63281a(completeMultipartUploadRequest);
            if (t != null && this.f8552f.getStorageMode() == CryptoStorageMode.InstructionFile) {
                this.f8554h.mo63276a(m63035a(t.m63076d(), t.m63075e(), t.m63070c()));
            }
            this.f8553g.remove(uploadId);
            return a;
        }
        throw new AmazonClientException("Unable to complete an encrypted multipart upload without being told which part was the last.  Without knowing which part was the last, the encrypted data in Amazon S3 is incomplete and corrupt.");
    }

    /* renamed from: a */
    protected final ObjectMetadata m63045a(ObjectMetadata objectMetadata, File file, ContentCryptoMaterial contentCryptoMaterial) {
        if (objectMetadata == null) {
            objectMetadata = new ObjectMetadata();
        }
        if (file != null) {
            objectMetadata.setContentType(Mimetypes.m62157a().m62156a(file));
        }
        return contentCryptoMaterial.m63198a(objectMetadata, this.f8552f.getCryptoMode());
    }

    /* renamed from: a */
    protected final ContentCryptoMaterial m63060a(AmazonWebServiceRequest amazonWebServiceRequest) {
        EncryptionMaterials a;
        if ((amazonWebServiceRequest instanceof EncryptionMaterialsFactory) && (a = ((EncryptionMaterialsFactory) amazonWebServiceRequest).mo62639a()) != null) {
            return m63049a(a, this.f8552f.getCryptoProvider(), amazonWebServiceRequest);
        }
        if (amazonWebServiceRequest instanceof MaterialsDescriptionProvider) {
            Map<String, String> materialsDescription = ((MaterialsDescriptionProvider) amazonWebServiceRequest).getMaterialsDescription();
            ContentCryptoMaterial a2 = m63047a(this.f8548b, materialsDescription, this.f8552f.getCryptoProvider(), amazonWebServiceRequest);
            if (a2 != null) {
                return a2;
            }
            if (materialsDescription != null && !this.f8548b.getEncryptionMaterials().isKMSEnabled()) {
                throw new AmazonClientException("No material available from the encryption material provider for description " + materialsDescription);
            }
        }
        return m63048a(this.f8548b, this.f8552f.getCryptoProvider(), amazonWebServiceRequest);
    }

    /* renamed from: a */
    private ContentCryptoMaterial m63047a(EncryptionMaterialsProvider encryptionMaterialsProvider, Map<String, String> map, Provider provider, AmazonWebServiceRequest amazonWebServiceRequest) {
        EncryptionMaterials encryptionMaterials = encryptionMaterialsProvider.getEncryptionMaterials(map);
        if (encryptionMaterials == null) {
            return null;
        }
        return m63049a(encryptionMaterials, provider, amazonWebServiceRequest);
    }

    /* renamed from: a */
    private ContentCryptoMaterial m63048a(EncryptionMaterialsProvider encryptionMaterialsProvider, Provider provider, AmazonWebServiceRequest amazonWebServiceRequest) {
        EncryptionMaterials encryptionMaterials = encryptionMaterialsProvider.getEncryptionMaterials();
        if (encryptionMaterials != null) {
            return m63049a(encryptionMaterials, provider, amazonWebServiceRequest);
        }
        throw new AmazonClientException("No material available from the encryption material provider");
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public final void mo63039a(UploadObjectRequest uploadObjectRequest, String str, OutputStream outputStream) throws IOException {
        UploadObjectRequest clone = uploadObjectRequest.clone();
        File file = clone.getFile();
        InputStream inputStream = clone.getInputStream();
        T t = this.f8553g.get(str);
        UploadObjectRequest uploadObjectRequest2 = (UploadObjectRequest) m63055a((S3CryptoModuleBase<T>) clone, t.m63070c());
        try {
            IOUtils.copy(uploadObjectRequest2.getInputStream(), outputStream);
            t.m63077a(true);
        } finally {
            S3DataSource.Utils.cleanupDataSource(uploadObjectRequest2, file, inputStream, uploadObjectRequest2.getInputStream(), this.f8549c);
            IOUtils.closeQuietly(outputStream, this.f8549c);
        }
    }

    /* renamed from: a */
    private ContentCryptoMaterial m63049a(EncryptionMaterials encryptionMaterials, Provider provider, AmazonWebServiceRequest amazonWebServiceRequest) {
        byte[] bArr = new byte[this.f8551e.mo63158e()];
        this.f8550d.m63015a().nextBytes(bArr);
        if (!encryptionMaterials.isKMSEnabled()) {
            return ContentCryptoMaterial.m63186a(m63050a(encryptionMaterials, provider), bArr, encryptionMaterials, this.f8550d, provider, this.f8555i, amazonWebServiceRequest);
        }
        Map<String, String> a = ContentCryptoMaterial.m63201a(encryptionMaterials, amazonWebServiceRequest);
        GenerateDataKeyRequest withKeySpec = new GenerateDataKeyRequest().withEncryptionContext(a).withKeyId(encryptionMaterials.getCustomerMasterKeyId()).withKeySpec(this.f8551e.m63154i());
        withKeySpec.withGeneralProgressListener(amazonWebServiceRequest.getGeneralProgressListener()).withRequestMetricCollector(amazonWebServiceRequest.getRequestMetricCollector());
        GenerateDataKeyResult a2 = this.f8555i.mo63782a(withKeySpec);
        return ContentCryptoMaterial.m63188a(new SecretKeySpec(BinaryUtils.m61968b(a2.getPlaintext()), this.f8551e.mo63170a()), bArr, this.f8551e, provider, new KMSSecuredCEK(BinaryUtils.m61968b(a2.getCiphertextBlob()), a));
    }

    /* renamed from: a */
    protected final SecretKey m63050a(EncryptionMaterials encryptionMaterials, Provider provider) {
        KeyGenerator keyGenerator;
        boolean z;
        String a = this.f8551e.mo63170a();
        try {
            if (provider == null) {
                keyGenerator = KeyGenerator.getInstance(a);
            } else {
                keyGenerator = KeyGenerator.getInstance(a, provider);
            }
            keyGenerator.init(this.f8551e.mo63160c(), this.f8550d.m63015a());
            KeyPair keyPair = encryptionMaterials.getKeyPair();
            if (keyPair == null || this.f8550d.m63011c().mo63010a(keyPair.getPublic(), provider) != null) {
                z = false;
            } else {
                Provider provider2 = keyGenerator.getProvider();
                z = "BC".equals(provider2 == null ? null : provider2.getName());
            }
            SecretKey generateKey = keyGenerator.generateKey();
            if (z && generateKey.getEncoded()[0] == 0) {
                for (int i = 0; i < 9; i++) {
                    SecretKey generateKey2 = keyGenerator.generateKey();
                    if (generateKey2.getEncoded()[0] != 0) {
                        return generateKey2;
                    }
                }
                throw new AmazonClientException("Failed to generate secret key");
            }
            return generateKey;
        } catch (NoSuchAlgorithmException e) {
            throw new AmazonClientException("Unable to generate envelope symmetric key:" + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    protected final <R extends AbstractPutObjectRequest> R m63055a(R r, ContentCryptoMaterial contentCryptoMaterial) {
        ObjectMetadata metadata = r.getMetadata();
        if (metadata == null) {
            metadata = new ObjectMetadata();
        }
        if (metadata.getContentMD5() != null) {
            metadata.addUserMetadata(Headers.f8260Z, metadata.getContentMD5());
        }
        metadata.setContentMD5(null);
        long a = m63053a(r, metadata);
        if (a >= 0) {
            metadata.addUserMetadata(Headers.f8259Y, Long.toString(a));
            metadata.setContentLength(mo63027a(a));
        }
        r.setMetadata(metadata);
        r.setInputStream(m63054a(r, contentCryptoMaterial, a));
        r.setFile(null);
        return r;
    }

    /* renamed from: a */
    private CipherLiteInputStream m63054a(AbstractPutObjectRequest abstractPutObjectRequest, ContentCryptoMaterial contentCryptoMaterial, long j) {
        File file = abstractPutObjectRequest.getFile();
        InputStream inputStream = abstractPutObjectRequest.getInputStream();
        FilterInputStream filterInputStream = null;
        try {
            if (file != null) {
                filterInputStream = new ResettableInputStream(file);
            } else if (inputStream != null) {
                filterInputStream = ReleasableInputStream.m65912a(inputStream);
            }
            if (j > -1) {
                filterInputStream = new LengthCheckInputStream(filterInputStream, j, false);
            }
            CipherLite d = contentCryptoMaterial.m63177d();
            if (d.mo63089l()) {
                return new CipherLiteInputStream(filterInputStream, d, 2048);
            }
            return new RenewableCipherLiteInputStream(filterInputStream, d, 2048);
        } catch (Exception e) {
            S3DataSource.Utils.cleanupDataSource(abstractPutObjectRequest, file, inputStream, null, this.f8549c);
            throw new AmazonClientException("Unable to create cipher input stream", e);
        }
    }

    /* renamed from: a */
    protected final long m63053a(AbstractPutObjectRequest abstractPutObjectRequest, ObjectMetadata objectMetadata) {
        if (abstractPutObjectRequest.getFile() != null) {
            return abstractPutObjectRequest.getFile().length();
        }
        if (abstractPutObjectRequest.getInputStream() == null || objectMetadata.getRawMetadataValue("Content-Length") == null) {
            return -1L;
        }
        return objectMetadata.getContentLength();
    }

    /* renamed from: b */
    public final S3CryptoScheme m63033b() {
        return this.f8550d;
    }

    /* renamed from: a */
    protected final PutObjectRequest m63042a(PutObjectRequest putObjectRequest, ContentCryptoMaterial contentCryptoMaterial) {
        byte[] bytes = contentCryptoMaterial.m63202a(this.f8552f.getCryptoMode()).getBytes(StringUtils.f9201a);
        ObjectMetadata metadata = putObjectRequest.getMetadata();
        if (metadata == null) {
            metadata = new ObjectMetadata();
            putObjectRequest.setMetadata(metadata);
        }
        metadata.setContentLength(bytes.length);
        metadata.addUserMetadata(Headers.f8258X, "");
        putObjectRequest.setMetadata(metadata);
        putObjectRequest.setInputStream(new ByteArrayInputStream(bytes));
        return putObjectRequest;
    }

    /* renamed from: a */
    protected final PutObjectRequest m63035a(String str, String str2, ContentCryptoMaterial contentCryptoMaterial) {
        byte[] bytes = contentCryptoMaterial.m63202a(this.f8552f.getCryptoMode()).getBytes(StringUtils.f9201a);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentLength(bytes.length);
        objectMetadata.addUserMetadata(Headers.f8258X, "");
        InstructionFileId instructionFileId = new S3ObjectId(str, str2).instructionFileId();
        return new PutObjectRequest(instructionFileId.getBucket(), instructionFileId.getKey(), byteArrayInputStream, objectMetadata);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final <X extends AmazonWebServiceRequest> X m63059a(X x, String str) {
        x.getRequestClientOptions().m66307b(str);
        return x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final S3ObjectWrapper m63040a(S3ObjectId s3ObjectId, String str) {
        try {
            S3Object a = this.f8554h.mo63279a(m63030b(s3ObjectId, str));
            if (a == null) {
                return null;
            }
            return new S3ObjectWrapper(a, s3ObjectId);
        } catch (AmazonServiceException e) {
            if (this.f8549c.mo65855a()) {
                Log log = this.f8549c;
                log.mo65850b("Unable to retrieve instruction file : " + e.getMessage());
            }
            return null;
        }
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule
    /* renamed from: a */
    public final PutObjectResult mo63044a(PutInstructionFileRequest putInstructionFileRequest) {
        ContentCryptoMaterial contentCryptoMaterial;
        S3ObjectId b = putInstructionFileRequest.m62633b();
        GetObjectRequest getObjectRequest = new GetObjectRequest(b);
        m63059a((S3CryptoModuleBase<T>) getObjectRequest, AmazonS3EncryptionClient.f8222k);
        S3Object a = this.f8554h.mo63279a(getObjectRequest);
        IOUtils.closeQuietly(a, this.f8549c);
        if (a != null) {
            S3ObjectWrapper s3ObjectWrapper = new S3ObjectWrapper(a, b);
            try {
                ContentCryptoMaterial a2 = m63057a(s3ObjectWrapper);
                if (ContentCryptoScheme.f8494f.equals(a2.m63183b()) && this.f8552f.getCryptoMode() == CryptoMode.EncryptionOnly) {
                    throw new SecurityException("Lowering the protection of encryption material is not allowed");
                }
                mo63058a(a2, s3ObjectWrapper);
                EncryptionMaterials a3 = putInstructionFileRequest.mo62639a();
                if (a3 == null) {
                    contentCryptoMaterial = a2.m63192a(putInstructionFileRequest.getMaterialsDescription(), this.f8548b, this.f8550d, this.f8552f.getCryptoProvider(), this.f8555i, putInstructionFileRequest);
                } else {
                    contentCryptoMaterial = a2.m63200a(a3, this.f8548b, this.f8550d, this.f8552f.getCryptoProvider(), this.f8555i, putInstructionFileRequest);
                }
                return this.f8554h.mo63276a(m63042a(putInstructionFileRequest.m62636a(a), contentCryptoMaterial));
            } catch (Error e) {
                IOUtils.closeQuietly(a, this.f8549c);
                throw e;
            } catch (RuntimeException e2) {
                IOUtils.closeQuietly(a, this.f8549c);
                throw e2;
            }
        } else {
            throw new IllegalArgumentException("The specified S3 object (" + b + ") doesn't exist.");
        }
    }

    /* renamed from: a */
    private ContentCryptoMaterial m63057a(S3ObjectWrapper s3ObjectWrapper) {
        if (s3ObjectWrapper.m62994h()) {
            return ContentCryptoMaterial.m63197a(s3ObjectWrapper.m63003b(), (EncryptionMaterialsAccessor) this.f8548b, this.f8552f.getCryptoProvider(), false, this.f8555i);
        }
        S3ObjectWrapper a = m63040a(s3ObjectWrapper.m63009a(), (String) null);
        if (a == null) {
            throw new IllegalArgumentException("S3 object is not encrypted: " + s3ObjectWrapper);
        } else if (a.m62995g()) {
            return m63036a(a.m62993i());
        } else {
            throw new AmazonClientException("Invalid instruction file for S3 object: " + s3ObjectWrapper);
        }
    }

    /* renamed from: a */
    private ContentCryptoMaterial m63036a(String str) {
        return ContentCryptoMaterial.m63191a((Map<String, String>) Collections.unmodifiableMap(JsonUtils.m61771a(str)), (EncryptionMaterialsAccessor) this.f8548b, this.f8552f.getCryptoProvider(), false, this.f8555i);
    }

    /* renamed from: a */
    final GetObjectRequest m63041a(S3ObjectId s3ObjectId) {
        return m63030b(s3ObjectId, null);
    }

    /* renamed from: b */
    final GetObjectRequest m63030b(S3ObjectId s3ObjectId, String str) {
        return new GetObjectRequest(s3ObjectId.instructionFileId(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static long[] m63034a(long[] jArr) {
        if (jArr == null || jArr[0] > jArr[1]) {
            return null;
        }
        return new long[]{m63032b(jArr[0]), m63029c(jArr[1])};
    }

    /* renamed from: b */
    private static long m63032b(long j) {
        long j2 = (j - (j % 16)) - 16;
        if (j2 < 0) {
            return 0L;
        }
        return j2;
    }

    /* renamed from: c */
    private static long m63029c(long j) {
        long j2 = j + (16 - (j % 16)) + 16;
        if (j2 < 0) {
            return Long.MAX_VALUE;
        }
        return j2;
    }
}
