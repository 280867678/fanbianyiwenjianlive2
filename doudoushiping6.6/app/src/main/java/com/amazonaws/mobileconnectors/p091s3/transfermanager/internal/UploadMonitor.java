package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.PauseResult;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.PauseStatus;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.PersistableUpload;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferManager;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferManagerConfiguration;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.model.UploadResult;
import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p092s3.model.PartETag;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadMonitor */
/* loaded from: classes2.dex */
public class UploadMonitor implements TransferMonitor, Callable<UploadResult> {

    /* renamed from: e */
    private static final Log f7481e = LogFactory.m65837a(UploadMonitor.class);

    /* renamed from: a */
    private final AmazonS3 f7482a;

    /* renamed from: b */
    private final ExecutorService f7483b;

    /* renamed from: c */
    private final PutObjectRequest f7484c;

    /* renamed from: d */
    private ScheduledExecutorService f7485d;

    /* renamed from: f */
    private final TransferManagerConfiguration f7486f;

    /* renamed from: g */
    private final ProgressListenerCallbackExecutor f7487g;

    /* renamed from: h */
    private final UploadCallable f7488h;

    /* renamed from: i */
    private final UploadImpl f7489i;

    /* renamed from: j */
    private String f7490j;

    /* renamed from: m */
    private Future<UploadResult> f7493m;

    /* renamed from: k */
    private final List<Future<PartETag>> f7491k = new ArrayList();

    /* renamed from: l */
    private boolean f7492l = false;

    /* renamed from: n */
    private int f7494n = 5000;

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferMonitor
    /* renamed from: a */
    public synchronized Future<UploadResult> mo64815a() {
        return this.f7493m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m64811a(Future<UploadResult> future) {
        this.f7493m = future;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferMonitor
    /* renamed from: b */
    public synchronized boolean mo64808b() {
        return this.f7492l;
    }

    /* renamed from: e */
    private synchronized void m64805e() {
        this.f7492l = true;
    }

    public UploadMonitor(TransferManager transferManager, UploadImpl uploadImpl, ExecutorService executorService, UploadCallable uploadCallable, PutObjectRequest putObjectRequest, ProgressListenerChain progressListenerChain) {
        this.f7482a = transferManager.m64936b();
        this.f7486f = transferManager.m64962a();
        this.f7488h = uploadCallable;
        this.f7483b = executorService;
        this.f7484c = putObjectRequest;
        this.f7487g = ProgressListenerCallbackExecutor.m66033a(progressListenerChain);
        this.f7489i = uploadImpl;
        m64811a(executorService.submit(this));
    }

    /* renamed from: a */
    public void m64810a(ScheduledExecutorService scheduledExecutorService) {
        this.f7485d = scheduledExecutorService;
    }

    /* renamed from: c */
    public UploadResult call() throws Exception {
        try {
            if (this.f7490j == null) {
                return m64803g();
            }
            return m64804f();
        } catch (CancellationException unused) {
            this.f7489i.mo64856a(Transfer.TransferState.Canceled);
            m64814a(16);
            throw new AmazonClientException("Upload canceled");
        } catch (Exception e) {
            this.f7489i.mo64856a(Transfer.TransferState.Failed);
            m64814a(8);
            throw e;
        }
    }

    /* renamed from: f */
    private UploadResult m64804f() throws InterruptedException {
        for (Future<PartETag> future : this.f7491k) {
            if (!future.isDone()) {
                m64801i();
                return null;
            }
        }
        for (Future<PartETag> future2 : this.f7491k) {
            if (future2.isCancelled()) {
                throw new CancellationException();
            }
        }
        return m64800j();
    }

    /* renamed from: g */
    private UploadResult m64803g() throws Exception, InterruptedException {
        UploadResult e = this.f7488h.call();
        if (e != null) {
            m64802h();
        } else {
            this.f7490j = this.f7488h.m64829c();
            this.f7491k.addAll(this.f7488h.m64837a());
            m64801i();
        }
        return e;
    }

    /* renamed from: h */
    private void m64802h() {
        m64805e();
        this.f7489i.mo64856a(Transfer.TransferState.Completed);
        if (this.f7488h.m64828d()) {
            m64814a(4);
        }
    }

    /* renamed from: i */
    private void m64801i() {
        m64811a(this.f7485d.schedule(new Callable<UploadResult>() { // from class: com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadMonitor.1
            /* renamed from: a */
            public UploadResult call() throws Exception {
                UploadMonitor uploadMonitor = UploadMonitor.this;
                uploadMonitor.m64811a(uploadMonitor.f7483b.submit(UploadMonitor.this));
                return null;
            }
        }, this.f7494n, TimeUnit.MILLISECONDS));
    }

    /* renamed from: a */
    private void m64814a(int i) {
        if (this.f7487g != null) {
            ProgressEvent progressEvent = new ProgressEvent(0L);
            progressEvent.m66038a(i);
            this.f7487g.m66034a(progressEvent);
        }
    }

    /* renamed from: j */
    private UploadResult m64800j() {
        CompleteMultipartUploadResult a = this.f7482a.mo63281a(new CompleteMultipartUploadRequest(this.f7484c.getBucketName(), this.f7484c.getKey(), this.f7490j, m64799k()));
        m64802h();
        UploadResult uploadResult = new UploadResult();
        uploadResult.m64780a(a.getBucketName());
        uploadResult.m64778b(a.getKey());
        uploadResult.m64776c(a.getETag());
        uploadResult.m64774d(a.getVersionId());
        return uploadResult;
    }

    /* renamed from: k */
    private List<PartETag> m64799k() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f7488h.m64830b());
        for (Future<PartETag> future : this.f7491k) {
            try {
                arrayList.add(future.get());
            } catch (Exception e) {
                throw new AmazonClientException("Unable to upload part: " + e.getCause().getMessage(), e.getCause());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public PauseResult<PersistableUpload> m64809a(boolean z) {
        PersistableUpload f = this.f7488h.m64826f();
        if (f == null) {
            PauseStatus a = TransferManagerUtils.m64845a(this.f7489i.mo64900j(), z);
            if (z) {
                m64798l();
                this.f7488h.m64825g();
            }
            return new PauseResult<>(a);
        }
        m64798l();
        return new PauseResult<>(PauseStatus.SUCCESS, f);
    }

    /* renamed from: l */
    private void m64798l() {
        this.f7493m.cancel(true);
        for (Future<PartETag> future : this.f7491k) {
            future.cancel(true);
        }
        this.f7488h.m64837a().clear();
        this.f7491k.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m64806d() {
        m64798l();
        this.f7488h.m64825g();
    }
}
