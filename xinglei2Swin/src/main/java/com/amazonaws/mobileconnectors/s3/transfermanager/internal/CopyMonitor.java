package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager;
import com.amazonaws.mobileconnectors.s3.transfermanager.model.CopyResult;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.CopyObjectRequest;
import com.amazonaws.services.s3.model.PartETag;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class CopyMonitor implements Callable<CopyResult>, TransferMonitor {
    private final CopyObjectRequest copyObjectRequest;
    private final List<Future<PartETag>> futures = new ArrayList();
    private boolean isCopyDone = false;
    private final CopyCallable multipartCopyCallable;
    private Future<CopyResult> nextFuture;
    private int pollInterval = 5000;
    private final ProgressListenerCallbackExecutor progressListenerChainCallbackExecutor;
    private final AmazonS3 s3;
    private final ExecutorService threadPool;
    private ScheduledExecutorService timedThreadPool;
    private final CopyImpl transfer;
    private String uploadId;

    public synchronized Future<CopyResult> getFuture() {
        return this.nextFuture;
    }

    private synchronized void setNextFuture(Future<CopyResult> future) {
        this.nextFuture = future;
    }

    public synchronized boolean isDone() {
        return this.isCopyDone;
    }

    private synchronized void markAllDone() {
        this.isCopyDone = true;
    }

    public CopyMonitor(TransferManager transferManager, CopyImpl copyImpl, ExecutorService executorService, CopyCallable copyCallable, CopyObjectRequest copyObjectRequest, ProgressListenerChain progressListenerChain) {
        this.s3 = transferManager.getAmazonS3Client();
        this.multipartCopyCallable = copyCallable;
        this.threadPool = executorService;
        this.copyObjectRequest = copyObjectRequest;
        this.transfer = copyImpl;
        this.progressListenerChainCallbackExecutor = ProgressListenerCallbackExecutor.wrapListener(progressListenerChain);
        setNextFuture(executorService.submit(this));
    }

    public com.amazonaws.mobileconnectors.s3.transfermanager.model.CopyResult call() throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.uploadId;	 Catch:{ CancellationException -> 0x001c, Exception -> 0x000e }
        if (r0 != 0) goto L_0x0009;	 Catch:{ CancellationException -> 0x001c, Exception -> 0x000e }
    L_0x0004:
        r0 = r3.copy();	 Catch:{ CancellationException -> 0x001c, Exception -> 0x000e }
        return r0;	 Catch:{ CancellationException -> 0x001c, Exception -> 0x000e }
    L_0x0009:
        r0 = r3.poll();	 Catch:{ CancellationException -> 0x001c, Exception -> 0x000e }
        return r0;
    L_0x000e:
        r0 = move-exception;
        r1 = r3.transfer;
        r2 = com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState.Failed;
        r1.setState(r2);
        r1 = 8;
        r3.fireProgressEvent(r1);
        throw r0;
    L_0x001c:
        r0 = r3.transfer;
        r1 = com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState.Canceled;
        r0.setState(r1);
        r0 = 16;
        r3.fireProgressEvent(r0);
        r0 = new com.amazonaws.AmazonClientException;
        r1 = "Upload canceled";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyMonitor.call():com.amazonaws.mobileconnectors.s3.transfermanager.model.CopyResult");
    }

    public void setTimedThreadPool(ScheduledExecutorService scheduledExecutorService) {
        this.timedThreadPool = scheduledExecutorService;
    }

    private CopyResult poll() throws InterruptedException {
        for (Future isDone : this.futures) {
            if (!isDone.isDone()) {
                reschedule();
                return null;
            }
        }
        for (Future isDone2 : this.futures) {
            if (isDone2.isCancelled()) {
                throw new CancellationException();
            }
        }
        return completeMultipartUpload();
    }

    private void fireProgressEvent(int i) {
        if (this.progressListenerChainCallbackExecutor != null) {
            ProgressEvent progressEvent = new ProgressEvent(0);
            progressEvent.setEventCode(i);
            this.progressListenerChainCallbackExecutor.progressChanged(progressEvent);
        }
    }

    private CopyResult copy() throws Exception, InterruptedException {
        CopyResult call = this.multipartCopyCallable.call();
        if (call != null) {
            copyComplete();
        } else {
            this.uploadId = this.multipartCopyCallable.getMultipartUploadId();
            this.futures.addAll(this.multipartCopyCallable.getFutures());
            reschedule();
        }
        return call;
    }

    private void copyComplete() {
        markAllDone();
        this.transfer.setState(TransferState.Completed);
        if (this.multipartCopyCallable.isMultipartCopy()) {
            fireProgressEvent(4);
        }
    }

    private void reschedule() {
        setNextFuture(this.timedThreadPool.schedule(new Callable<CopyResult>() {
            public CopyResult call() throws Exception {
                CopyMonitor copyMonitor = CopyMonitor.this;
                copyMonitor.setNextFuture(copyMonitor.threadPool.submit(CopyMonitor.this));
                return null;
            }
        }, (long) this.pollInterval, TimeUnit.MILLISECONDS));
    }

    private CopyResult completeMultipartUpload() {
        CompleteMultipartUploadResult completeMultipartUpload = this.s3.completeMultipartUpload(new CompleteMultipartUploadRequest(this.copyObjectRequest.getDestinationBucketName(), this.copyObjectRequest.getDestinationKey(), this.uploadId, collectPartETags()));
        copyComplete();
        CopyResult copyResult = new CopyResult();
        copyResult.setSourceBucketName(this.copyObjectRequest.getSourceBucketName());
        copyResult.setSourceKey(this.copyObjectRequest.getSourceKey());
        copyResult.setDestinationBucketName(completeMultipartUpload.getBucketName());
        copyResult.setDestinationKey(completeMultipartUpload.getKey());
        copyResult.setETag(completeMultipartUpload.getETag());
        copyResult.setVersionId(completeMultipartUpload.getVersionId());
        return copyResult;
    }

    private List<PartETag> collectPartETags() {
        List<PartETag> arrayList = new ArrayList(this.futures.size());
        for (Future future : this.futures) {
            try {
                arrayList.add(future.get());
            } catch (Exception e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to copy part: ");
                stringBuilder.append(e.getCause().getMessage());
                throw new AmazonClientException(stringBuilder.toString(), e.getCause());
            }
        }
        return arrayList;
    }
}
