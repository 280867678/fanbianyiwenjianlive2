package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.PersistableUpload;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferManager;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferManagerConfiguration;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferProgress;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.model.UploadResult;
import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.AmazonS3EncryptionClient;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p092s3.model.EncryptedInitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.EncryptedPutObjectRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.ListPartsRequest;
import com.amazonaws.services.p092s3.model.PartETag;
import com.amazonaws.services.p092s3.model.PartListing;
import com.amazonaws.services.p092s3.model.PartSummary;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.PutObjectResult;
import com.amazonaws.services.p092s3.model.StorageClass;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadCallable */
/* loaded from: classes2.dex */
public class UploadCallable implements Callable<UploadResult> {

    /* renamed from: f */
    private static final Log f7469f = LogFactory.m65837a(UploadCallable.class);

    /* renamed from: a */
    private final AmazonS3 f7470a;

    /* renamed from: b */
    private final ExecutorService f7471b;

    /* renamed from: c */
    private final PutObjectRequest f7472c;

    /* renamed from: d */
    private String f7473d;

    /* renamed from: e */
    private final UploadImpl f7474e;

    /* renamed from: g */
    private final TransferManagerConfiguration f7475g;

    /* renamed from: i */
    private final ProgressListenerChain f7477i;

    /* renamed from: j */
    private final TransferProgress f7478j;

    /* renamed from: l */
    private PersistableUpload f7480l;

    /* renamed from: h */
    private final List<Future<PartETag>> f7476h = new ArrayList();

    /* renamed from: k */
    private final List<PartETag> f7479k = new ArrayList();

    public UploadCallable(TransferManager transferManager, ExecutorService executorService, UploadImpl uploadImpl, PutObjectRequest putObjectRequest, ProgressListenerChain progressListenerChain, String str, TransferProgress transferProgress) {
        this.f7470a = transferManager.m64936b();
        this.f7475g = transferManager.m64962a();
        this.f7471b = executorService;
        this.f7472c = putObjectRequest;
        this.f7477i = progressListenerChain;
        this.f7474e = uploadImpl;
        this.f7473d = str;
        this.f7478j = transferProgress;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<Future<PartETag>> m64837a() {
        return this.f7476h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public List<PartETag> m64830b() {
        return this.f7479k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String m64829c() {
        return this.f7473d;
    }

    /* renamed from: d */
    public boolean m64828d() {
        return TransferManagerUtils.m64839b(this.f7472c, this.f7475g);
    }

    /* renamed from: e */
    public UploadResult call() throws Exception {
        this.f7474e.mo64856a(Transfer.TransferState.InProgress);
        if (!m64828d()) {
            return m64824h();
        }
        m64836a(2);
        return m64821k();
    }

    /* renamed from: h */
    private UploadResult m64824h() {
        PutObjectResult a = this.f7470a.mo63276a(this.f7472c);
        UploadResult uploadResult = new UploadResult();
        uploadResult.m64780a(this.f7472c.getBucketName());
        uploadResult.m64778b(this.f7472c.getKey());
        uploadResult.m64776c(a.m62621a());
        uploadResult.m64774d(a.getVersionId());
        return uploadResult;
    }

    /* renamed from: i */
    private void m64823i() {
        if (this.f7472c.getSSECustomerKey() == null) {
            this.f7480l = new PersistableUpload(this.f7472c.getBucketName(), this.f7472c.getKey(), this.f7472c.getFile().getAbsolutePath(), this.f7473d, this.f7475g.m64929a(), this.f7475g.m64927b());
            m64822j();
        }
    }

    /* renamed from: f */
    public PersistableUpload m64826f() {
        return this.f7480l;
    }

    /* renamed from: j */
    private void m64822j() {
        S3ProgressPublisher.m64847a(this.f7477i, this.f7480l);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: k */
    private UploadResult m64821k() throws Exception {
        boolean z = this.f7470a instanceof AmazonS3EncryptionClient;
        long a = m64831a(z);
        if (this.f7473d == null) {
            this.f7473d = m64833a(this.f7472c, z);
        }
        try {
            try {
                UploadPartRequestFactory uploadPartRequestFactory = new UploadPartRequestFactory(this.f7472c, this.f7473d, a);
                if (TransferManagerUtils.m64841a(this.f7472c, z)) {
                    m64823i();
                    m64834a(uploadPartRequestFactory, this.f7473d);
                    if (this.f7472c.getInputStream() != null) {
                        try {
                            this.f7472c.getInputStream().close();
                        } catch (Exception e) {
                            Log log = f7469f;
                            log.mo65843d("Unable to cleanly close input stream: " + e.getMessage(), e);
                        }
                    }
                    return null;
                }
                UploadResult a2 = m64835a(uploadPartRequestFactory);
                if (this.f7472c.getInputStream() != null) {
                    try {
                        this.f7472c.getInputStream().close();
                    } catch (Exception e2) {
                        Log log2 = f7469f;
                        log2.mo65843d("Unable to cleanly close input stream: " + e2.getMessage(), e2);
                    }
                }
                return a2;
            } catch (Exception e3) {
                m64836a(8);
                m64825g();
                throw e3;
            }
        } catch (Throwable th) {
            if (this.f7472c.getInputStream() != null) {
                try {
                    this.f7472c.getInputStream().close();
                } catch (Exception e4) {
                    Log log3 = f7469f;
                    log3.mo65843d("Unable to cleanly close input stream: " + e4.getMessage(), e4);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m64825g() {
        try {
            if (this.f7473d != null) {
                this.f7470a.mo63282a(new AbortMultipartUploadRequest(this.f7472c.getBucketName(), this.f7472c.getKey(), this.f7473d));
            }
        } catch (Exception e) {
            Log log = f7469f;
            log.mo65846c("Unable to abort multipart upload, you may need to manually remove uploaded parts: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    private long m64831a(boolean z) {
        long a = TransferManagerUtils.m64842a(this.f7472c, this.f7475g);
        if (z) {
            long j = a % 32;
            if (j > 0) {
                a = (a - j) + 32;
            }
        }
        Log log = f7469f;
        log.mo65850b("Calculated optimal part size: " + a);
        return a;
    }

    /* renamed from: a */
    private UploadResult m64835a(UploadPartRequestFactory uploadPartRequestFactory) {
        ArrayList arrayList = new ArrayList();
        while (uploadPartRequestFactory.m64795a()) {
            if (!this.f7471b.isShutdown()) {
                UploadPartRequest b = uploadPartRequestFactory.m64794b();
                InputStream inputStream = b.getInputStream();
                if (inputStream != null && inputStream.markSupported()) {
                    if (b.getPartSize() >= 2147483647L) {
                        inputStream.mark(Integer.MAX_VALUE);
                    } else {
                        inputStream.mark((int) b.getPartSize());
                    }
                }
                arrayList.add(this.f7470a.mo63275a(b).m62403c());
            } else {
                throw new CancellationException("TransferManager has been shutdown");
            }
        }
        CompleteMultipartUploadResult a = this.f7470a.mo63281a(new CompleteMultipartUploadRequest(this.f7472c.getBucketName(), this.f7472c.getKey(), this.f7473d, arrayList));
        UploadResult uploadResult = new UploadResult();
        uploadResult.m64780a(a.getBucketName());
        uploadResult.m64778b(a.getKey());
        uploadResult.m64776c(a.getETag());
        uploadResult.m64774d(a.getVersionId());
        return uploadResult;
    }

    /* renamed from: a */
    private void m64834a(UploadPartRequestFactory uploadPartRequestFactory, String str) {
        Map<Integer, PartSummary> a = m64832a(str);
        while (uploadPartRequestFactory.m64795a()) {
            if (!this.f7471b.isShutdown()) {
                UploadPartRequest b = uploadPartRequestFactory.m64794b();
                if (a.containsKey(Integer.valueOf(b.getPartNumber()))) {
                    PartSummary partSummary = a.get(Integer.valueOf(b.getPartNumber()));
                    this.f7479k.add(new PartETag(b.getPartNumber(), partSummary.m62644c()));
                    this.f7478j.m64920a(partSummary.m62643d());
                } else {
                    this.f7476h.add(this.f7471b.submit(new UploadPartCallable(this.f7470a, b)));
                }
            } else {
                throw new CancellationException("TransferManager has been shutdown");
            }
        }
    }

    /* renamed from: a */
    private Map<Integer, PartSummary> m64832a(String str) {
        HashMap hashMap = new HashMap();
        if (str == null) {
            return hashMap;
        }
        int i = 0;
        while (true) {
            PartListing a = this.f7470a.mo63533a(new ListPartsRequest(this.f7472c.getBucketName(), this.f7472c.getKey(), str).m62770b(Integer.valueOf(i)));
            for (PartSummary partSummary : a.m62653l()) {
                hashMap.put(Integer.valueOf(partSummary.m62650a()), partSummary);
            }
            if (!a.m62654k()) {
                return hashMap;
            }
            i = a.m62657h().intValue();
        }
    }

    /* renamed from: a */
    private String m64833a(PutObjectRequest putObjectRequest, boolean z) {
        InitiateMultipartUploadRequest initiateMultipartUploadRequest;
        if (!z || !(putObjectRequest instanceof EncryptedPutObjectRequest)) {
            initiateMultipartUploadRequest = new InitiateMultipartUploadRequest(putObjectRequest.getBucketName(), putObjectRequest.getKey()).withCannedACL(putObjectRequest.getCannedAcl()).withObjectMetadata(putObjectRequest.getMetadata());
        } else {
            initiateMultipartUploadRequest = new EncryptedInitiateMultipartUploadRequest(putObjectRequest.getBucketName(), putObjectRequest.getKey()).withCannedACL(putObjectRequest.getCannedAcl()).withObjectMetadata(putObjectRequest.getMetadata());
            ((EncryptedInitiateMultipartUploadRequest) initiateMultipartUploadRequest).setMaterialsDescription(((EncryptedPutObjectRequest) putObjectRequest).getMaterialsDescription());
        }
        TransferManager.m64935b(initiateMultipartUploadRequest);
        if (putObjectRequest.getStorageClass() != null) {
            initiateMultipartUploadRequest.setStorageClass(StorageClass.fromValue(putObjectRequest.getStorageClass()));
        }
        if (putObjectRequest.getRedirectLocation() != null) {
            initiateMultipartUploadRequest.setRedirectLocation(putObjectRequest.getRedirectLocation());
        }
        if (putObjectRequest.getSSECustomerKey() != null) {
            initiateMultipartUploadRequest.setSSECustomerKey(putObjectRequest.getSSECustomerKey());
        }
        String c = this.f7470a.mo63277a(initiateMultipartUploadRequest).m62877c();
        Log log = f7469f;
        log.mo65850b("Initiated new multipart upload: " + c);
        return c;
    }

    /* renamed from: a */
    private void m64836a(int i) {
        ProgressEvent progressEvent = new ProgressEvent(0L);
        progressEvent.m66038a(i);
        ProgressListenerCallbackExecutor.m66032a(this.f7477i, progressEvent);
    }
}
