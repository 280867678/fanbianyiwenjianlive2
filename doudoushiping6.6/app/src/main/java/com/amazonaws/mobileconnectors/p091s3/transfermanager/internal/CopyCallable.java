package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferManager;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferManagerConfiguration;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.model.CopyResult;
import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CopyObjectRequest;
import com.amazonaws.services.p092s3.model.CopyObjectResult;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.PartETag;
import com.amazonaws.services.p092s3.model.StorageClass;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyCallable */
/* loaded from: classes2.dex */
public class CopyCallable implements Callable<CopyResult> {

    /* renamed from: g */
    private static final Log f7419g = LogFactory.m65837a(CopyCallable.class);

    /* renamed from: a */
    private final AmazonS3 f7420a;

    /* renamed from: b */
    private final ExecutorService f7421b;

    /* renamed from: c */
    private final CopyObjectRequest f7422c;

    /* renamed from: d */
    private String f7423d;

    /* renamed from: e */
    private final ObjectMetadata f7424e;

    /* renamed from: f */
    private final CopyImpl f7425f;

    /* renamed from: h */
    private final TransferManagerConfiguration f7426h;

    /* renamed from: i */
    private final List<Future<PartETag>> f7427i = new ArrayList();

    /* renamed from: j */
    private final ProgressListenerCallbackExecutor f7428j;

    public CopyCallable(TransferManager transferManager, ExecutorService executorService, CopyImpl copyImpl, CopyObjectRequest copyObjectRequest, ObjectMetadata objectMetadata, ProgressListenerChain progressListenerChain) {
        this.f7420a = transferManager.m64936b();
        this.f7426h = transferManager.m64962a();
        this.f7421b = executorService;
        this.f7422c = copyObjectRequest;
        this.f7424e = objectMetadata;
        this.f7428j = ProgressListenerCallbackExecutor.m66033a(progressListenerChain);
        this.f7425f = copyImpl;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<Future<PartETag>> m64897a() {
        return this.f7427i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m64891b() {
        return this.f7423d;
    }

    /* renamed from: c */
    public boolean m64890c() {
        return this.f7424e.getContentLength() > this.f7426h.m64923d();
    }

    /* renamed from: d */
    public CopyResult call() throws Exception {
        this.f7425f.mo64856a(Transfer.TransferState.InProgress);
        if (!m64890c()) {
            return m64888e();
        }
        m64896a(2);
        m64887f();
        return null;
    }

    /* renamed from: e */
    private CopyResult m64888e() {
        CopyObjectResult a = this.f7420a.mo63579a(this.f7422c);
        CopyResult copyResult = new CopyResult();
        copyResult.m64792a(this.f7422c.getSourceBucketName());
        copyResult.m64790b(this.f7422c.getSourceKey());
        copyResult.m64788c(this.f7422c.getDestinationBucketName());
        copyResult.m64786d(this.f7422c.getDestinationKey());
        copyResult.m64784e(a.getETag());
        copyResult.m64782f(a.getVersionId());
        return copyResult;
    }

    /* renamed from: f */
    private void m64887f() throws Exception {
        String destinationBucketName = this.f7422c.getDestinationBucketName();
        String destinationKey = this.f7422c.getDestinationKey();
        this.f7423d = m64893a(this.f7422c);
        try {
            m64894a(new CopyPartRequestFactory(this.f7422c, this.f7423d, m64895a(this.f7424e.getContentLength()), this.f7424e.getContentLength()));
        } catch (Exception e) {
            m64896a(8);
            try {
                this.f7420a.mo63282a(new AbortMultipartUploadRequest(destinationBucketName, destinationKey, this.f7423d));
            } catch (Exception e2) {
                Log log = f7419g;
                log.mo65846c("Unable to abort multipart upload, you may need to manually remove uploaded parts: " + e2.getMessage(), e2);
            }
            throw e;
        }
    }

    /* renamed from: a */
    private long m64895a(long j) {
        long a = TransferManagerUtils.m64844a(this.f7422c, this.f7426h, j);
        Log log = f7419g;
        log.mo65850b("Calculated optimal part size: " + a);
        return a;
    }

    /* renamed from: a */
    private void m64894a(CopyPartRequestFactory copyPartRequestFactory) {
        while (copyPartRequestFactory.m64870a()) {
            if (!this.f7421b.isShutdown()) {
                this.f7427i.add(this.f7421b.submit(new CopyPartCallable(this.f7420a, copyPartRequestFactory.m64868b())));
            } else {
                throw new CancellationException("TransferManager has been shutdown");
            }
        }
    }

    /* renamed from: a */
    private String m64893a(CopyObjectRequest copyObjectRequest) {
        InitiateMultipartUploadRequest withCannedACL = new InitiateMultipartUploadRequest(copyObjectRequest.getDestinationBucketName(), copyObjectRequest.getDestinationKey()).withCannedACL(copyObjectRequest.getCannedAccessControlList());
        if (copyObjectRequest.getAccessControlList() != null) {
            withCannedACL.setAccessControlList(copyObjectRequest.getAccessControlList());
        }
        if (copyObjectRequest.getStorageClass() != null) {
            withCannedACL.setStorageClass(StorageClass.fromValue(copyObjectRequest.getStorageClass()));
        }
        if (copyObjectRequest.getDestinationSSECustomerKey() != null) {
            withCannedACL.setSSECustomerKey(copyObjectRequest.getDestinationSSECustomerKey());
        }
        ObjectMetadata newObjectMetadata = copyObjectRequest.getNewObjectMetadata();
        if (newObjectMetadata == null) {
            newObjectMetadata = new ObjectMetadata();
        }
        if (newObjectMetadata.getContentType() == null) {
            newObjectMetadata.setContentType(this.f7424e.getContentType());
        }
        withCannedACL.setObjectMetadata(newObjectMetadata);
        m64892a(this.f7424e, newObjectMetadata);
        String c = this.f7420a.mo63277a(withCannedACL).m62877c();
        Log log = f7419g;
        log.mo65850b("Initiated new multipart upload: " + c);
        return c;
    }

    /* renamed from: a */
    private void m64896a(int i) {
        if (this.f7428j != null) {
            ProgressEvent progressEvent = new ProgressEvent(0L);
            progressEvent.m66038a(i);
            this.f7428j.m66034a(progressEvent);
        }
    }

    /* renamed from: a */
    private void m64892a(ObjectMetadata objectMetadata, ObjectMetadata objectMetadata2) {
        Map<String, String> userMetadata = objectMetadata.getUserMetadata();
        Map<String, String> userMetadata2 = objectMetadata2.getUserMetadata();
        String[] strArr = {Headers.f8265ad, Headers.f8256V, Headers.f8254T, Headers.f8255U, Headers.f8264ac, Headers.f8266ae, Headers.f8257W, Headers.f8259Y, Headers.f8260Z};
        if (userMetadata != null) {
            if (userMetadata2 == null) {
                userMetadata2 = new HashMap<>();
                objectMetadata2.setUserMetadata(userMetadata2);
            }
            for (String str : strArr) {
                String str2 = userMetadata.get(str);
                if (str2 != null) {
                    userMetadata2.put(str, str2);
                }
            }
        }
    }
}
