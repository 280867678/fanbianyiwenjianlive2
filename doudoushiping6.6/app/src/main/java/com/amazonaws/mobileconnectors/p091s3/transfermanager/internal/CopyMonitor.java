package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferManager;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.model.CopyResult;
import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p092s3.model.CopyObjectRequest;
import com.amazonaws.services.p092s3.model.PartETag;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyMonitor */
/* loaded from: classes2.dex */
public class CopyMonitor implements TransferMonitor, Callable<CopyResult> {

    /* renamed from: a */
    private final AmazonS3 f7429a;

    /* renamed from: b */
    private final ExecutorService f7430b;

    /* renamed from: c */
    private final CopyObjectRequest f7431c;

    /* renamed from: d */
    private ScheduledExecutorService f7432d;

    /* renamed from: e */
    private final CopyCallable f7433e;

    /* renamed from: f */
    private final CopyImpl f7434f;

    /* renamed from: g */
    private final ProgressListenerCallbackExecutor f7435g;

    /* renamed from: h */
    private String f7436h;

    /* renamed from: k */
    private Future<CopyResult> f7439k;

    /* renamed from: i */
    private final List<Future<PartETag>> f7437i = new ArrayList();

    /* renamed from: j */
    private boolean f7438j = false;

    /* renamed from: l */
    private int f7440l = 5000;

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferMonitor
    /* renamed from: a */
    public synchronized Future<CopyResult> mo64815a() {
        return this.f7439k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m64882a(Future<CopyResult> future) {
        this.f7439k = future;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferMonitor
    /* renamed from: b */
    public synchronized boolean mo64808b() {
        return this.f7438j;
    }

    /* renamed from: d */
    private synchronized void m64879d() {
        this.f7438j = true;
    }

    public CopyMonitor(TransferManager transferManager, CopyImpl copyImpl, ExecutorService executorService, CopyCallable copyCallable, CopyObjectRequest copyObjectRequest, ProgressListenerChain progressListenerChain) {
        this.f7429a = transferManager.m64936b();
        this.f7433e = copyCallable;
        this.f7430b = executorService;
        this.f7431c = copyObjectRequest;
        this.f7434f = copyImpl;
        this.f7435g = ProgressListenerCallbackExecutor.m66033a(progressListenerChain);
        m64882a(executorService.submit(this));
    }

    /* renamed from: c */
    public CopyResult call() throws Exception {
        try {
            if (this.f7436h == null) {
                return m64877f();
            }
            return m64878e();
        } catch (CancellationException unused) {
            this.f7434f.mo64856a(Transfer.TransferState.Canceled);
            m64885a(16);
            throw new AmazonClientException("Upload canceled");
        } catch (Exception e) {
            this.f7434f.mo64856a(Transfer.TransferState.Failed);
            m64885a(8);
            throw e;
        }
    }

    /* renamed from: a */
    public void m64881a(ScheduledExecutorService scheduledExecutorService) {
        this.f7432d = scheduledExecutorService;
    }

    /* renamed from: e */
    private CopyResult m64878e() throws InterruptedException {
        for (Future<PartETag> future : this.f7437i) {
            if (!future.isDone()) {
                m64875h();
                return null;
            }
        }
        for (Future<PartETag> future2 : this.f7437i) {
            if (future2.isCancelled()) {
                throw new CancellationException();
            }
        }
        return m64874i();
    }

    /* renamed from: a */
    private void m64885a(int i) {
        if (this.f7435g != null) {
            ProgressEvent progressEvent = new ProgressEvent(0L);
            progressEvent.m66038a(i);
            this.f7435g.m66034a(progressEvent);
        }
    }

    /* renamed from: f */
    private CopyResult m64877f() throws Exception, InterruptedException {
        CopyResult d = this.f7433e.call();
        if (d != null) {
            m64876g();
        } else {
            this.f7436h = this.f7433e.m64891b();
            this.f7437i.addAll(this.f7433e.m64897a());
            m64875h();
        }
        return d;
    }

    /* renamed from: g */
    private void m64876g() {
        m64879d();
        this.f7434f.mo64856a(Transfer.TransferState.Completed);
        if (this.f7433e.m64890c()) {
            m64885a(4);
        }
    }

    /* renamed from: h */
    private void m64875h() {
        m64882a(this.f7432d.schedule(new Callable<CopyResult>() { // from class: com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyMonitor.1
            /* renamed from: a */
            public CopyResult call() throws Exception {
                CopyMonitor copyMonitor = CopyMonitor.this;
                copyMonitor.m64882a(copyMonitor.f7430b.submit(CopyMonitor.this));
                return null;
            }
        }, this.f7440l, TimeUnit.MILLISECONDS));
    }

    /* renamed from: i */
    private CopyResult m64874i() {
        CompleteMultipartUploadResult a = this.f7429a.mo63281a(new CompleteMultipartUploadRequest(this.f7431c.getDestinationBucketName(), this.f7431c.getDestinationKey(), this.f7436h, m64873j()));
        m64876g();
        CopyResult copyResult = new CopyResult();
        copyResult.m64792a(this.f7431c.getSourceBucketName());
        copyResult.m64790b(this.f7431c.getSourceKey());
        copyResult.m64788c(a.getBucketName());
        copyResult.m64786d(a.getKey());
        copyResult.m64784e(a.getETag());
        copyResult.m64782f(a.getVersionId());
        return copyResult;
    }

    /* renamed from: j */
    private List<PartETag> m64873j() {
        ArrayList arrayList = new ArrayList(this.f7437i.size());
        for (Future<PartETag> future : this.f7437i) {
            try {
                arrayList.add(future.get());
            } catch (Exception e) {
                throw new AmazonClientException("Unable to copy part: " + e.getCause().getMessage(), e.getCause());
            }
        }
        return arrayList;
    }
}
