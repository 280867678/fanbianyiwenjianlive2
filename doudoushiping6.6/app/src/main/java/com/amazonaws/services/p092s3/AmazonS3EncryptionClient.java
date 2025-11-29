package com.amazonaws.services.p092s3;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.internal.StaticCredentialsProvider;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.regions.Region;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.p092s3.internal.MultiFileOutputStream;
import com.amazonaws.services.p092s3.internal.S3Direct;
import com.amazonaws.services.p092s3.internal.crypto.CryptoModuleDispatcher;
import com.amazonaws.services.p092s3.internal.crypto.S3CryptoModule;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p092s3.model.CopyPartRequest;
import com.amazonaws.services.p092s3.model.CopyPartResult;
import com.amazonaws.services.p092s3.model.CryptoConfiguration;
import com.amazonaws.services.p092s3.model.DeleteObjectRequest;
import com.amazonaws.services.p092s3.model.EncryptedInitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.EncryptionMaterials;
import com.amazonaws.services.p092s3.model.EncryptionMaterialsProvider;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.p092s3.model.InstructionFileId;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.PartETag;
import com.amazonaws.services.p092s3.model.PutInstructionFileRequest;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.PutObjectResult;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.S3ObjectId;
import com.amazonaws.services.p092s3.model.StaticEncryptionMaterialsProvider;
import com.amazonaws.services.p092s3.model.UploadObjectRequest;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.services.p092s3.model.UploadPartResult;
import com.amazonaws.util.VersionInfoUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Deprecated
/* renamed from: com.amazonaws.services.s3.AmazonS3EncryptionClient */
/* loaded from: classes2.dex */
public class AmazonS3EncryptionClient extends AmazonS3Client implements AmazonS3Encryption {

    /* renamed from: k */
    public static final String f8222k = AmazonS3EncryptionClient.class.getName() + "/" + VersionInfoUtils.m61844a();

    /* renamed from: l */
    private final S3CryptoModule<?> f8223l;

    /* renamed from: m */
    private final AWSKMSClient f8224m;

    /* renamed from: n */
    private final boolean f8225n;

    public AmazonS3EncryptionClient(EncryptionMaterials encryptionMaterials) {
        this(new StaticEncryptionMaterialsProvider(encryptionMaterials));
    }

    public AmazonS3EncryptionClient(EncryptionMaterialsProvider encryptionMaterialsProvider) {
        this((AWSCredentialsProvider) null, encryptionMaterialsProvider, new ClientConfiguration(), new CryptoConfiguration());
    }

    public AmazonS3EncryptionClient(EncryptionMaterials encryptionMaterials, CryptoConfiguration cryptoConfiguration) {
        this(new StaticEncryptionMaterialsProvider(encryptionMaterials), cryptoConfiguration);
    }

    public AmazonS3EncryptionClient(EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        this((AWSCredentialsProvider) null, encryptionMaterialsProvider, new ClientConfiguration(), cryptoConfiguration);
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials, EncryptionMaterials encryptionMaterials) {
        this(aWSCredentials, new StaticEncryptionMaterialsProvider(encryptionMaterials));
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials, EncryptionMaterialsProvider encryptionMaterialsProvider) {
        this(aWSCredentials, encryptionMaterialsProvider, new ClientConfiguration(), new CryptoConfiguration());
    }

    public AmazonS3EncryptionClient(AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider) {
        this(aWSCredentialsProvider, encryptionMaterialsProvider, new ClientConfiguration(), new CryptoConfiguration());
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials, EncryptionMaterials encryptionMaterials, CryptoConfiguration cryptoConfiguration) {
        this(aWSCredentials, new StaticEncryptionMaterialsProvider(encryptionMaterials), cryptoConfiguration);
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        this(aWSCredentials, encryptionMaterialsProvider, new ClientConfiguration(), cryptoConfiguration);
    }

    public AmazonS3EncryptionClient(AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        this(aWSCredentialsProvider, encryptionMaterialsProvider, new ClientConfiguration(), cryptoConfiguration);
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials, EncryptionMaterials encryptionMaterials, ClientConfiguration clientConfiguration, CryptoConfiguration cryptoConfiguration) {
        this(aWSCredentials, new StaticEncryptionMaterialsProvider(encryptionMaterials), clientConfiguration, cryptoConfiguration);
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials, EncryptionMaterialsProvider encryptionMaterialsProvider, ClientConfiguration clientConfiguration, CryptoConfiguration cryptoConfiguration) {
        this(new StaticCredentialsProvider(aWSCredentials), encryptionMaterialsProvider, clientConfiguration, cryptoConfiguration);
    }

    public AmazonS3EncryptionClient(AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, ClientConfiguration clientConfiguration, CryptoConfiguration cryptoConfiguration) {
        this(aWSCredentialsProvider, encryptionMaterialsProvider, clientConfiguration, cryptoConfiguration, null);
    }

    public AmazonS3EncryptionClient(AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, ClientConfiguration clientConfiguration, CryptoConfiguration cryptoConfiguration, RequestMetricCollector requestMetricCollector) {
        this(null, aWSCredentialsProvider, encryptionMaterialsProvider, clientConfiguration, cryptoConfiguration, requestMetricCollector);
    }

    public AmazonS3EncryptionClient(AWSKMSClient aWSKMSClient, AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, ClientConfiguration clientConfiguration, CryptoConfiguration cryptoConfiguration, RequestMetricCollector requestMetricCollector) {
        super(aWSCredentialsProvider, clientConfiguration, requestMetricCollector);
        m63389a(encryptionMaterialsProvider, "EncryptionMaterialsProvider parameter must not be null.");
        m63389a(cryptoConfiguration, "CryptoConfiguration parameter must not be null.");
        this.f8225n = aWSKMSClient == null;
        this.f8224m = this.f8225n ? m63402a(aWSCredentialsProvider, clientConfiguration, cryptoConfiguration, requestMetricCollector) : aWSKMSClient;
        this.f8223l = new CryptoModuleDispatcher(this.f8224m, new S3DirectImpl(), aWSCredentialsProvider, encryptionMaterialsProvider, cryptoConfiguration);
    }

    /* renamed from: a */
    private AWSKMSClient m63402a(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, CryptoConfiguration cryptoConfiguration, RequestMetricCollector requestMetricCollector) {
        AWSKMSClient aWSKMSClient = new AWSKMSClient(aWSCredentialsProvider, clientConfiguration, requestMetricCollector);
        Region awsKmsRegion = cryptoConfiguration.getAwsKmsRegion();
        if (awsKmsRegion != null) {
            aWSKMSClient.mo63583a(awsKmsRegion);
        }
        return aWSKMSClient;
    }

    /* renamed from: a */
    private void m63389a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3Client, com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public PutObjectResult mo63276a(PutObjectRequest putObjectRequest) {
        return this.f8223l.mo63043a(putObjectRequest.clone());
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3Client, com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public S3Object mo63279a(GetObjectRequest getObjectRequest) {
        return this.f8223l.mo63021a(getObjectRequest);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3Client, com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public ObjectMetadata mo63278a(GetObjectRequest getObjectRequest, File file) {
        return this.f8223l.mo63020a(getObjectRequest, file);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3Client, com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63392a(DeleteObjectRequest deleteObjectRequest) {
        deleteObjectRequest.getRequestClientOptions().m66307b(f8222k);
        super.mo63392a(deleteObjectRequest);
        InstructionFileId instructionFileId = new S3ObjectId(deleteObjectRequest.getBucketName(), deleteObjectRequest.getKey()).instructionFileId();
        DeleteObjectRequest deleteObjectRequest2 = (DeleteObjectRequest) deleteObjectRequest.clone();
        deleteObjectRequest2.withBucketName(instructionFileId.getBucket()).withKey(instructionFileId.getKey());
        super.mo63392a(deleteObjectRequest2);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3Client, com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public CompleteMultipartUploadResult mo63281a(CompleteMultipartUploadRequest completeMultipartUploadRequest) {
        return this.f8223l.mo63052a(completeMultipartUploadRequest);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3Client, com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public InitiateMultipartUploadResult mo63277a(InitiateMultipartUploadRequest initiateMultipartUploadRequest) {
        if (initiateMultipartUploadRequest instanceof EncryptedInitiateMultipartUploadRequest ? ((EncryptedInitiateMultipartUploadRequest) initiateMultipartUploadRequest).isCreateEncryptionMaterial() : true) {
            return this.f8223l.mo63046a(initiateMultipartUploadRequest);
        }
        return super.mo63277a(initiateMultipartUploadRequest);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3Client, com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public UploadPartResult mo63275a(UploadPartRequest uploadPartRequest) throws AmazonClientException, AmazonServiceException {
        return this.f8223l.mo63038a(uploadPartRequest);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3Client, com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public CopyPartResult mo63280a(CopyPartRequest copyPartRequest) {
        return this.f8223l.mo63051a(copyPartRequest);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3Client, com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public void mo63282a(AbortMultipartUploadRequest abortMultipartUploadRequest) {
        this.f8223l.mo63056a(abortMultipartUploadRequest);
    }

    /* renamed from: a */
    public PutObjectResult m63391a(PutInstructionFileRequest putInstructionFileRequest) {
        return this.f8223l.mo63044a(putInstructionFileRequest);
    }

    @Override // com.amazonaws.AmazonWebServiceClient
    /* renamed from: e */
    public void mo63388e() {
        super.mo63388e();
        if (this.f8225n) {
            this.f8224m.mo63388e();
        }
    }

    /* renamed from: com.amazonaws.services.s3.AmazonS3EncryptionClient$S3DirectImpl */
    /* loaded from: classes2.dex */
    private final class S3DirectImpl extends S3Direct {
        private S3DirectImpl() {
        }

        @Override // com.amazonaws.services.p092s3.internal.S3Direct, com.amazonaws.services.p092s3.internal.S3DirectSpi
        /* renamed from: a */
        public PutObjectResult mo63276a(PutObjectRequest putObjectRequest) {
            return AmazonS3EncryptionClient.super.mo63276a(putObjectRequest);
        }

        @Override // com.amazonaws.services.p092s3.internal.S3Direct, com.amazonaws.services.p092s3.internal.S3DirectSpi
        /* renamed from: a */
        public S3Object mo63279a(GetObjectRequest getObjectRequest) {
            return AmazonS3EncryptionClient.super.mo63279a(getObjectRequest);
        }

        @Override // com.amazonaws.services.p092s3.internal.S3Direct, com.amazonaws.services.p092s3.internal.S3DirectSpi
        /* renamed from: a */
        public ObjectMetadata mo63278a(GetObjectRequest getObjectRequest, File file) {
            return AmazonS3EncryptionClient.super.mo63278a(getObjectRequest, file);
        }

        @Override // com.amazonaws.services.p092s3.internal.S3Direct, com.amazonaws.services.p092s3.internal.S3DirectSpi
        /* renamed from: a */
        public CompleteMultipartUploadResult mo63281a(CompleteMultipartUploadRequest completeMultipartUploadRequest) {
            return AmazonS3EncryptionClient.super.mo63281a(completeMultipartUploadRequest);
        }

        @Override // com.amazonaws.services.p092s3.internal.S3Direct, com.amazonaws.services.p092s3.internal.S3DirectSpi
        /* renamed from: a */
        public InitiateMultipartUploadResult mo63277a(InitiateMultipartUploadRequest initiateMultipartUploadRequest) {
            return AmazonS3EncryptionClient.super.mo63277a(initiateMultipartUploadRequest);
        }

        @Override // com.amazonaws.services.p092s3.internal.S3Direct, com.amazonaws.services.p092s3.internal.S3DirectSpi
        /* renamed from: a */
        public UploadPartResult mo63275a(UploadPartRequest uploadPartRequest) throws AmazonClientException, AmazonServiceException {
            return AmazonS3EncryptionClient.super.mo63275a(uploadPartRequest);
        }

        @Override // com.amazonaws.services.p092s3.internal.S3Direct, com.amazonaws.services.p092s3.internal.S3DirectSpi
        /* renamed from: a */
        public CopyPartResult mo63280a(CopyPartRequest copyPartRequest) {
            return AmazonS3EncryptionClient.super.mo63280a(copyPartRequest);
        }

        @Override // com.amazonaws.services.p092s3.internal.S3Direct, com.amazonaws.services.p092s3.internal.S3DirectSpi
        /* renamed from: a */
        public void mo63282a(AbortMultipartUploadRequest abortMultipartUploadRequest) {
            AmazonS3EncryptionClient.super.mo63282a(abortMultipartUploadRequest);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public CompleteMultipartUploadResult m63390a(UploadObjectRequest uploadObjectRequest) throws IOException, InterruptedException, ExecutionException {
        ExecutorService executorService = uploadObjectRequest.getExecutorService();
        boolean z = executorService == null;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(this.f5872c.m66389b());
        }
        UploadObjectObserver uploadObjectObserver = uploadObjectRequest.getUploadObjectObserver();
        if (uploadObjectObserver == null) {
            uploadObjectObserver = new UploadObjectObserver();
        }
        uploadObjectObserver.m63351a(uploadObjectRequest, new S3DirectImpl(), this, executorService);
        String b = uploadObjectObserver.m63347b(uploadObjectRequest);
        ArrayList arrayList = new ArrayList();
        MultiFileOutputStream multiFileOutputStream = uploadObjectRequest.getMultiFileOutputStream();
        if (multiFileOutputStream == null) {
            multiFileOutputStream = new MultiFileOutputStream();
        }
        MultiFileOutputStream multiFileOutputStream2 = multiFileOutputStream;
        try {
            try {
                try {
                    multiFileOutputStream2.m63314a(uploadObjectObserver, uploadObjectRequest.getPartSize(), uploadObjectRequest.getDiskLimit());
                    this.f8223l.mo63039a(uploadObjectRequest, b, multiFileOutputStream2);
                    for (Future<UploadPartResult> future : uploadObjectObserver.m63348b()) {
                        UploadPartResult uploadPartResult = future.get();
                        arrayList.add(new PartETag(uploadPartResult.m62407a(), uploadPartResult.m62404b()));
                    }
                    if (z) {
                        executorService.shutdownNow();
                    }
                    multiFileOutputStream2.m63316a();
                    return uploadObjectObserver.m63349a(arrayList);
                } catch (Error e) {
                    throw ((Error) m63393a(uploadObjectObserver, (UploadObjectObserver) e));
                } catch (RuntimeException e2) {
                    throw ((RuntimeException) m63393a(uploadObjectObserver, (UploadObjectObserver) e2));
                }
            } catch (IOException e3) {
                throw ((IOException) m63393a(uploadObjectObserver, (UploadObjectObserver) e3));
            } catch (InterruptedException e4) {
                throw ((InterruptedException) m63393a(uploadObjectObserver, (UploadObjectObserver) e4));
            } catch (ExecutionException e5) {
                throw ((ExecutionException) m63393a(uploadObjectObserver, (UploadObjectObserver) e5));
            }
        } catch (Throwable th) {
            if (z) {
                executorService.shutdownNow();
            }
            multiFileOutputStream2.m63316a();
            throw th;
        }
    }

    /* renamed from: a */
    private <T extends Throwable> T m63393a(UploadObjectObserver uploadObjectObserver, T t) {
        uploadObjectObserver.m63356a();
        return t;
    }
}
