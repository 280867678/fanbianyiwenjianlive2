package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.s3.transfermanager.PauseResult;
import com.amazonaws.mobileconnectors.s3.transfermanager.PauseStatus;
import com.amazonaws.mobileconnectors.s3.transfermanager.PersistableUpload;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManagerConfiguration;
import com.amazonaws.mobileconnectors.s3.transfermanager.model.UploadResult;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.PartETag;
import com.amazonaws.services.s3.model.PutObjectRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class UploadMonitor implements Callable<UploadResult>, TransferMonitor {
    private static final Log log = LogFactory.getLog(UploadMonitor.class);
    private final TransferManagerConfiguration configuration;
    private final List<Future<PartETag>> futures = new ArrayList();
    private boolean isUploadDone = false;
    private final UploadCallable multipartUploadCallable;
    private Future<UploadResult> nextFuture;
    private int pollInterval = 5000;
    private final ProgressListenerCallbackExecutor progressListenerChainCallbackExecutor;
    private final PutObjectRequest putObjectRequest;
    private final AmazonS3 s3;
    private final ExecutorService threadPool;
    private ScheduledExecutorService timedThreadPool;
    private final UploadImpl transfer;
    private String uploadId;

    public synchronized Future<UploadResult> getFuture() {
        return this.nextFuture;
    }

    private synchronized void setNextFuture(Future<UploadResult> future) {
        this.nextFuture = future;
    }

    public synchronized boolean isDone() {
        return this.isUploadDone;
    }

    private synchronized void markAllDone() {
        this.isUploadDone = true;
    }

    public UploadMonitor(TransferManager transferManager, UploadImpl uploadImpl, ExecutorService executorService, UploadCallable uploadCallable, PutObjectRequest putObjectRequest, ProgressListenerChain progressListenerChain) {
        this.s3 = transferManager.getAmazonS3Client();
        this.configuration = transferManager.getConfiguration();
        this.multipartUploadCallable = uploadCallable;
        this.threadPool = executorService;
        this.putObjectRequest = putObjectRequest;
        this.progressListenerChainCallbackExecutor = ProgressListenerCallbackExecutor.wrapListener(progressListenerChain);
        this.transfer = uploadImpl;
        setNextFuture(executorService.submit(this));
    }

    public void setTimedThreadPool(ScheduledExecutorService scheduledExecutorService) {
        this.timedThreadPool = scheduledExecutorService;
    }

    public com.amazonaws.mobileconnectors.s3.transfermanager.model.UploadResult call() throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.uploadId;	 Catch:{ CancellationException -> 0x001c, Exception -> 0x000e }
        if (r0 != 0) goto L_0x0009;	 Catch:{ CancellationException -> 0x001c, Exception -> 0x000e }
    L_0x0004:
        r0 = r3.upload();	 Catch:{ CancellationException -> 0x001c, Exception -> 0x000e }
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
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadMonitor.call():com.amazonaws.mobileconnectors.s3.transfermanager.model.UploadResult");
    }

    private UploadResult poll() throws InterruptedException {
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

    private UploadResult upload() throws Exception, InterruptedException {
        UploadResult call = this.multipartUploadCallable.call();
        if (call != null) {
            uploadComplete();
        } else {
            this.uploadId = this.multipartUploadCallable.getMultipartUploadId();
            this.futures.addAll(this.multipartUploadCallable.getFutures());
            reschedule();
        }
        return call;
    }

    private void uploadComplete() {
        markAllDone();
        this.transfer.setState(TransferState.Completed);
        if (this.multipartUploadCallable.isMultipartUpload()) {
            fireProgressEvent(4);
        }
    }

    private void reschedule() {
        setNextFuture(this.timedThreadPool.schedule(new Callable<UploadResult>() {
            public UploadResult call() throws Exception {
                UploadMonitor uploadMonitor = UploadMonitor.this;
                uploadMonitor.setNextFuture(uploadMonitor.threadPool.submit(UploadMonitor.this));
                return null;
            }
        }, (long) this.pollInterval, TimeUnit.MILLISECONDS));
    }

    private void fireProgressEvent(int i) {
        if (this.progressListenerChainCallbackExecutor != null) {
            ProgressEvent progressEvent = new ProgressEvent(0);
            progressEvent.setEventCode(i);
            this.progressListenerChainCallbackExecutor.progressChanged(progressEvent);
        }
    }

    private UploadResult completeMultipartUpload() {
        CompleteMultipartUploadResult completeMultipartUpload = this.s3.completeMultipartUpload(new CompleteMultipartUploadRequest(this.putObjectRequest.getBucketName(), this.putObjectRequest.getKey(), this.uploadId, collectPartETags()));
        uploadComplete();
        UploadResult uploadResult = new UploadResult();
        uploadResult.setBucketName(completeMultipartUpload.getBucketName());
        uploadResult.setKey(completeMultipartUpload.getKey());
        uploadResult.setETag(completeMultipartUpload.getETag());
        uploadResult.setVersionId(completeMultipartUpload.getVersionId());
        return uploadResult;
    }

    private List<PartETag> collectPartETags() {
        List<PartETag> arrayList = new ArrayList();
        arrayList.addAll(this.multipartUploadCallable.getETags());
        for (Future future : this.futures) {
            try {
                arrayList.add(future.get());
            } catch (Exception e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to upload part: ");
                stringBuilder.append(e.getCause().getMessage());
                throw new AmazonClientException(stringBuilder.toString(), e.getCause());
            }
        }
        return arrayList;
    }

    PauseResult<PersistableUpload> pause(boolean z) {
        PersistableUpload persistableUpload = this.multipartUploadCallable.getPersistableUpload();
        if (persistableUpload == null) {
            PauseStatus determinePauseStatus = TransferManagerUtils.determinePauseStatus(this.transfer.getState(), z);
            if (z) {
                cancelFutures();
                this.multipartUploadCallable.performAbortMultipartUpload();
            }
            return new PauseResult(determinePauseStatus);
        }
        cancelFutures();
        return new PauseResult(PauseStatus.SUCCESS, persistableUpload);
    }

    private void cancelFutures() {
        this.nextFuture.cancel(true);
        for (Future cancel : this.futures) {
            cancel.cancel(true);
        }
        this.multipartUploadCallable.getFutures().clear();
        this.futures.clear();
    }

    void performAbort() {
        cancelFutures();
        this.multipartUploadCallable.performAbortMultipartUpload();
    }
}
