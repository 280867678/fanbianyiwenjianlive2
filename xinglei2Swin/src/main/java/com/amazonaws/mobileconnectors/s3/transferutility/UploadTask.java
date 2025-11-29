package com.amazonaws.mobileconnectors.s3.transferutility;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.retry.RetryUtils;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.Headers;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.AbstractPutObjectRequest;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.ObjectTagging;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.SSEAwsKeyManagementParams;
import com.amazonaws.services.s3.model.Tag;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.services.s3.util.Mimetypes;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

class UploadTask implements Callable<Boolean> {
    private static final Map<String, CannedAccessControlList> CANNED_ACL_MAP = new HashMap();
    private static final Log LOGGER = LogFactory.getLog(UploadTask.class);
    private static final String OBJECT_TAGS_DELIMITER = "&";
    private static final String OBJECT_TAG_KEY_VALUE_SEPARATOR = "=";
    private static final String REQUESTER_PAYS = "requester";
    private final TransferDBUtil dbUtil;
    private List<UploadPartRequest> requestList;
    private final AmazonS3 s3;
    private final TransferStatusUpdater updater;
    private final TransferRecord upload;
    Map<Integer, UploadPartTaskMetadata> uploadPartTasks = new HashMap();

    class UploadPartTaskMetadata {
        long bytesTransferredSoFar;
        TransferState state;
        UploadPartRequest uploadPartRequest;
        Future<Boolean> uploadPartTask;

        UploadPartTaskMetadata() {
        }
    }

    class UploadTaskProgressListener implements ProgressListener {
        private long prevTotalBytesTransferredOfAllParts;

        public void progressChanged(ProgressEvent progressEvent) {
        }

        UploadTaskProgressListener(TransferRecord transferRecord) {
            this.prevTotalBytesTransferredOfAllParts = transferRecord.bytesCurrent;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public synchronized void onProgressChanged(int r8, long r9) {
            /*
            r7 = this;
            monitor-enter(r7);
            r0 = com.amazonaws.mobileconnectors.s3.transferutility.UploadTask.this;	 Catch:{ all -> 0x0067 }
            r0 = r0.uploadPartTasks;	 Catch:{ all -> 0x0067 }
            r8 = java.lang.Integer.valueOf(r8);	 Catch:{ all -> 0x0067 }
            r8 = r0.get(r8);	 Catch:{ all -> 0x0067 }
            r8 = (com.amazonaws.mobileconnectors.s3.transferutility.UploadTask.UploadPartTaskMetadata) r8;	 Catch:{ all -> 0x0067 }
            if (r8 != 0) goto L_0x001c;
        L_0x0011:
            r8 = com.amazonaws.mobileconnectors.s3.transferutility.UploadTask.LOGGER;	 Catch:{ all -> 0x0067 }
            r9 = "Update received for unknown part. Ignoring.";
            r8.info(r9);	 Catch:{ all -> 0x0067 }
            monitor-exit(r7);
            return;
        L_0x001c:
            r8.bytesTransferredSoFar = r9;	 Catch:{ all -> 0x0067 }
            r8 = 0;
            r10 = com.amazonaws.mobileconnectors.s3.transferutility.UploadTask.this;	 Catch:{ all -> 0x0067 }
            r10 = r10.uploadPartTasks;	 Catch:{ all -> 0x0067 }
            r10 = r10.entrySet();	 Catch:{ all -> 0x0067 }
            r10 = r10.iterator();	 Catch:{ all -> 0x0067 }
        L_0x002c:
            r0 = r10.hasNext();	 Catch:{ all -> 0x0067 }
            if (r0 == 0) goto L_0x0042;
        L_0x0032:
            r0 = r10.next();	 Catch:{ all -> 0x0067 }
            r0 = (java.util.Map.Entry) r0;	 Catch:{ all -> 0x0067 }
            r0 = r0.getValue();	 Catch:{ all -> 0x0067 }
            r0 = (com.amazonaws.mobileconnectors.s3.transferutility.UploadTask.UploadPartTaskMetadata) r0;	 Catch:{ all -> 0x0067 }
            r0 = r0.bytesTransferredSoFar;	 Catch:{ all -> 0x0067 }
            r8 = r8 + r0;
            goto L_0x002c;
        L_0x0042:
            r0 = r7.prevTotalBytesTransferredOfAllParts;	 Catch:{ all -> 0x0067 }
            r10 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1));
            if (r10 <= 0) goto L_0x0065;
        L_0x0048:
            r10 = com.amazonaws.mobileconnectors.s3.transferutility.UploadTask.this;	 Catch:{ all -> 0x0067 }
            r0 = r10.updater;	 Catch:{ all -> 0x0067 }
            r10 = com.amazonaws.mobileconnectors.s3.transferutility.UploadTask.this;	 Catch:{ all -> 0x0067 }
            r10 = r10.upload;	 Catch:{ all -> 0x0067 }
            r1 = r10.id;	 Catch:{ all -> 0x0067 }
            r10 = com.amazonaws.mobileconnectors.s3.transferutility.UploadTask.this;	 Catch:{ all -> 0x0067 }
            r10 = r10.upload;	 Catch:{ all -> 0x0067 }
            r4 = r10.bytesTotal;	 Catch:{ all -> 0x0067 }
            r6 = 1;
            r2 = r8;
            r0.updateProgress(r1, r2, r4, r6);	 Catch:{ all -> 0x0067 }
            r7.prevTotalBytesTransferredOfAllParts = r8;	 Catch:{ all -> 0x0067 }
        L_0x0065:
            monitor-exit(r7);
            return;
        L_0x0067:
            r8 = move-exception;
            monitor-exit(r7);
            goto L_0x006b;
        L_0x006a:
            throw r8;
        L_0x006b:
            goto L_0x006a;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transferutility.UploadTask.UploadTaskProgressListener.onProgressChanged(int, long):void");
        }
    }

    static {
        for (CannedAccessControlList cannedAccessControlList : CannedAccessControlList.values()) {
            CANNED_ACL_MAP.put(cannedAccessControlList.toString(), cannedAccessControlList);
        }
    }

    public UploadTask(TransferRecord transferRecord, AmazonS3 amazonS3, TransferDBUtil transferDBUtil, TransferStatusUpdater transferStatusUpdater) {
        this.upload = transferRecord;
        this.s3 = amazonS3;
        this.dbUtil = transferDBUtil;
        this.updater = transferStatusUpdater;
    }

    public Boolean call() throws Exception {
        try {
            if (!(TransferNetworkLossHandler.getInstance() == null || TransferNetworkLossHandler.getInstance().isNetworkConnected())) {
                LOGGER.info("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                this.updater.updateState(this.upload.id, TransferState.WAITING_FOR_NETWORK);
                return Boolean.valueOf(false);
            }
        } catch (TransferUtilityException e) {
            Log log = LOGGER;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TransferUtilityException: [");
            stringBuilder.append(e);
            stringBuilder.append("]");
            log.error(stringBuilder.toString());
        }
        this.updater.updateState(this.upload.id, TransferState.IN_PROGRESS);
        TransferRecord transferRecord = this.upload;
        if (transferRecord.isMultipart == 1 && transferRecord.partNumber == 0) {
            return uploadMultipartAndWaitForCompletion();
        }
        if (this.upload.isMultipart == 0) {
            return uploadSinglePartAndWaitForCompletion();
        }
        return Boolean.valueOf(false);
    }

    private Boolean uploadMultipartAndWaitForCompletion() throws ExecutionException {
        UploadTaskProgressListener uploadTaskProgressListener;
        int i;
        StringBuilder stringBuilder;
        Log log;
        StringBuilder stringBuilder2;
        Log log2;
        StringBuilder stringBuilder3;
        Throwable th;
        String str = "Network not connected. Setting the state to WAITING_FOR_NETWORK.";
        String str2 = "]";
        String str3 = "TransferUtilityException: [";
        String str4 = this.upload.multipartId;
        String str5 = " due to ";
        Boolean valueOf = Boolean.valueOf(false);
        if (str4 != null) {
            if (!str4.isEmpty()) {
                long queryBytesTransferredByMainUploadId = r1.dbUtil.queryBytesTransferredByMainUploadId(r1.upload.id);
                if (queryBytesTransferredByMainUploadId > 0) {
                    LOGGER.info(String.format("Resume transfer %d from %d bytes", new Object[]{Integer.valueOf(r1.upload.id), Long.valueOf(queryBytesTransferredByMainUploadId)}));
                }
                long j = queryBytesTransferredByMainUploadId;
                uploadTaskProgressListener = new UploadTaskProgressListener(r1.upload);
                TransferStatusUpdater transferStatusUpdater = r1.updater;
                TransferRecord transferRecord = r1.upload;
                transferStatusUpdater.updateProgress(transferRecord.id, j, transferRecord.bytesTotal, false);
                TransferDBUtil transferDBUtil = r1.dbUtil;
                transferRecord = r1.upload;
                r1.requestList = transferDBUtil.getNonCompletedPartRequestsFromDB(transferRecord.id, transferRecord.multipartId);
                Log log3 = LOGGER;
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("Multipart upload ");
                stringBuilder4.append(r1.upload.id);
                stringBuilder4.append(" in ");
                stringBuilder4.append(r1.requestList.size());
                stringBuilder4.append(" parts.");
                log3.info(stringBuilder4.toString());
                for (UploadPartRequest uploadPartRequest : r1.requestList) {
                    TransferUtility.appendMultipartTransferServiceUserAgentString(uploadPartRequest);
                    UploadPartTaskMetadata uploadPartTaskMetadata = new UploadPartTaskMetadata();
                    uploadPartTaskMetadata.uploadPartRequest = uploadPartRequest;
                    uploadPartTaskMetadata.bytesTransferredSoFar = 0;
                    uploadPartTaskMetadata.state = TransferState.WAITING;
                    r1.uploadPartTasks.put(Integer.valueOf(uploadPartRequest.getPartNumber()), uploadPartTaskMetadata);
                    uploadPartTaskMetadata.uploadPartTask = TransferThreadPool.submitTask(new UploadPartTask(uploadPartTaskMetadata, uploadTaskProgressListener, uploadPartRequest, r1.s3, r1.dbUtil));
                }
                i = 1;
                for (UploadPartTaskMetadata uploadPartTaskMetadata2 : r1.uploadPartTasks.values()) {
                    i &= ((Boolean) uploadPartTaskMetadata2.uploadPartTask.get()).booleanValue();
                }
                if (i == 0) {
                    try {
                        if (!(TransferNetworkLossHandler.getInstance() == null || TransferNetworkLossHandler.getInstance().isNetworkConnected())) {
                            LOGGER.info(str);
                            r1.updater.updateState(r1.upload.id, TransferState.WAITING_FOR_NETWORK);
                            return valueOf;
                        }
                    } catch (TransferUtilityException e) {
                        Log log4 = LOGGER;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str3);
                        stringBuilder.append(e);
                        stringBuilder.append(str2);
                        log4.error(stringBuilder.toString());
                    }
                }
                log = LOGGER;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Completing the multi-part upload transfer for ");
                stringBuilder2.append(r1.upload.id);
                log.info(stringBuilder2.toString());
                completeMultiPartUpload(r1.upload.id, r1.upload.bucketName, r1.upload.key, r1.upload.multipartId);
                r1.updater.updateProgress(r1.upload.id, r1.upload.bytesTotal, r1.upload.bytesTotal, true);
                r1.updater.updateState(r1.upload.id, TransferState.COMPLETED);
                return Boolean.valueOf(true);
            }
        }
        AmazonWebServiceRequest createPutObjectRequest = createPutObjectRequest(r1.upload);
        TransferUtility.appendMultipartTransferServiceUserAgentString(createPutObjectRequest);
        try {
            r1.upload.multipartId = initiateMultipartUpload(createPutObjectRequest);
            TransferDBUtil transferDBUtil2 = r1.dbUtil;
            transferRecord = r1.upload;
            transferDBUtil2.updateMultipartId(transferRecord.id, transferRecord.multipartId);
            j = 0;
            uploadTaskProgressListener = new UploadTaskProgressListener(r1.upload);
            TransferStatusUpdater transferStatusUpdater2 = r1.updater;
            TransferRecord transferRecord2 = r1.upload;
            transferStatusUpdater2.updateProgress(transferRecord2.id, j, transferRecord2.bytesTotal, false);
            TransferDBUtil transferDBUtil3 = r1.dbUtil;
            transferRecord2 = r1.upload;
            r1.requestList = transferDBUtil3.getNonCompletedPartRequestsFromDB(transferRecord2.id, transferRecord2.multipartId);
            Log log32 = LOGGER;
            StringBuilder stringBuilder42 = new StringBuilder();
            stringBuilder42.append("Multipart upload ");
            stringBuilder42.append(r1.upload.id);
            stringBuilder42.append(" in ");
            stringBuilder42.append(r1.requestList.size());
            stringBuilder42.append(" parts.");
            log32.info(stringBuilder42.toString());
            for (UploadPartRequest uploadPartRequest2 : r1.requestList) {
                TransferUtility.appendMultipartTransferServiceUserAgentString(uploadPartRequest2);
                UploadPartTaskMetadata uploadPartTaskMetadata3 = new UploadPartTaskMetadata();
                uploadPartTaskMetadata3.uploadPartRequest = uploadPartRequest2;
                uploadPartTaskMetadata3.bytesTransferredSoFar = 0;
                uploadPartTaskMetadata3.state = TransferState.WAITING;
                r1.uploadPartTasks.put(Integer.valueOf(uploadPartRequest2.getPartNumber()), uploadPartTaskMetadata3);
                uploadPartTaskMetadata3.uploadPartTask = TransferThreadPool.submitTask(new UploadPartTask(uploadPartTaskMetadata3, uploadTaskProgressListener, uploadPartRequest2, r1.s3, r1.dbUtil));
            }
            try {
                i = 1;
                while (r0.hasNext()) {
                    i &= ((Boolean) uploadPartTaskMetadata2.uploadPartTask.get()).booleanValue();
                }
                if (i == 0) {
                    LOGGER.info(str);
                    r1.updater.updateState(r1.upload.id, TransferState.WAITING_FOR_NETWORK);
                    return valueOf;
                }
                log = LOGGER;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Completing the multi-part upload transfer for ");
                stringBuilder2.append(r1.upload.id);
                log.info(stringBuilder2.toString());
                try {
                    completeMultiPartUpload(r1.upload.id, r1.upload.bucketName, r1.upload.key, r1.upload.multipartId);
                    r1.updater.updateProgress(r1.upload.id, r1.upload.bytesTotal, r1.upload.bytesTotal, true);
                    r1.updater.updateState(r1.upload.id, TransferState.COMPLETED);
                    return Boolean.valueOf(true);
                } catch (Throwable e2) {
                    log2 = LOGGER;
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Failed to complete multipart: ");
                    stringBuilder3.append(r1.upload.id);
                    stringBuilder3.append(str5);
                    stringBuilder3.append(e2.getMessage());
                    log2.error(stringBuilder3.toString(), e2);
                    TransferRecord transferRecord3 = r1.upload;
                    abortMultiPartUpload(transferRecord3.id, transferRecord3.bucketName, transferRecord3.key, transferRecord3.multipartId);
                    r1.updater.throwError(r1.upload.id, e2);
                    r1.updater.updateState(r1.upload.id, TransferState.FAILED);
                    return valueOf;
                }
            } catch (Throwable e22) {
                th = e22;
                log = LOGGER;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Upload resulted in an exception. ");
                stringBuilder.append(th);
                log.error(stringBuilder.toString());
                for (UploadPartTaskMetadata uploadPartTaskMetadata22 : r1.uploadPartTasks.values()) {
                    uploadPartTaskMetadata22.uploadPartTask.cancel(true);
                }
                r7 = "Transfer is ";
                String str6;
                if (TransferState.PENDING_CANCEL.equals(r1.upload.state)) {
                    r1.updater.updateState(r1.upload.id, TransferState.CANCELED);
                    log = LOGGER;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str6);
                    stringBuilder2.append(TransferState.CANCELED);
                    log.info(stringBuilder2.toString());
                    return valueOf;
                } else if (TransferState.PENDING_PAUSE.equals(r1.upload.state)) {
                    r1.updater.updateState(r1.upload.id, TransferState.PAUSED);
                    log = LOGGER;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str6);
                    stringBuilder2.append(TransferState.PAUSED);
                    log.info(stringBuilder2.toString());
                    return valueOf;
                } else {
                    for (UploadPartTaskMetadata uploadPartTaskMetadata222 : r1.uploadPartTasks.values()) {
                        if (TransferState.WAITING_FOR_NETWORK.equals(uploadPartTaskMetadata222.state)) {
                            LOGGER.info("Individual part is WAITING_FOR_NETWORK.");
                            r1.updater.updateState(r1.upload.id, TransferState.WAITING_FOR_NETWORK);
                            return valueOf;
                        }
                    }
                    try {
                        if (!(TransferNetworkLossHandler.getInstance() == null || TransferNetworkLossHandler.getInstance().isNetworkConnected())) {
                            LOGGER.info(str);
                            r1.updater.updateState(r1.upload.id, TransferState.WAITING_FOR_NETWORK);
                            return valueOf;
                        }
                    } catch (TransferUtilityException e3) {
                        log2 = LOGGER;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str3);
                        stringBuilder.append(e3);
                        stringBuilder.append(str2);
                        log2.error(stringBuilder.toString());
                    }
                    if (RetryUtils.isInterrupted(th)) {
                        log = LOGGER;
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Transfer is interrupted. ");
                        stringBuilder2.append(th);
                        log.info(stringBuilder2.toString());
                        r1.updater.updateState(r1.upload.id, TransferState.FAILED);
                        return valueOf;
                    }
                    log = LOGGER;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Error encountered during multi-part upload: ");
                    stringBuilder2.append(r1.upload.id);
                    stringBuilder2.append(str5);
                    stringBuilder2.append(th.getMessage());
                    log.error(stringBuilder2.toString(), th);
                    r1.updater.throwError(r1.upload.id, th);
                    r1.updater.updateState(r1.upload.id, TransferState.FAILED);
                    return valueOf;
                }
            }
        } catch (Throwable e222) {
            log2 = LOGGER;
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Error initiating multipart upload: ");
            stringBuilder3.append(r1.upload.id);
            stringBuilder3.append(str5);
            stringBuilder3.append(e222.getMessage());
            log2.error(stringBuilder3.toString(), e222);
            r1.updater.throwError(r1.upload.id, e222);
            r1.updater.updateState(r1.upload.id, TransferState.FAILED);
            return valueOf;
        }
    }

    private Boolean uploadSinglePartAndWaitForCompletion() {
        AmazonWebServiceRequest createPutObjectRequest = createPutObjectRequest(this.upload);
        ProgressListener newProgressListener = this.updater.newProgressListener(this.upload.id);
        long length = createPutObjectRequest.getFile().length();
        TransferUtility.appendTransferServiceUserAgentString(createPutObjectRequest);
        createPutObjectRequest.setGeneralProgressListener(newProgressListener);
        try {
            this.s3.putObject(createPutObjectRequest);
            this.updater.updateProgress(this.upload.id, length, length, true);
            this.updater.updateState(this.upload.id, TransferState.COMPLETED);
            return Boolean.valueOf(true);
        } catch (Throwable e) {
            String str = "Transfer is ";
            Log log;
            if (TransferState.PENDING_CANCEL.equals(this.upload.state)) {
                this.updater.updateState(this.upload.id, TransferState.CANCELED);
                log = LOGGER;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(TransferState.CANCELED);
                log.info(stringBuilder.toString());
                return Boolean.valueOf(false);
            } else if (TransferState.PENDING_PAUSE.equals(this.upload.state)) {
                this.updater.updateState(this.upload.id, TransferState.PAUSED);
                log = LOGGER;
                r2 = new StringBuilder();
                r2.append(str);
                r2.append(TransferState.PAUSED);
                log.info(r2.toString());
                new ProgressEvent(0).setEventCode(32);
                newProgressListener.progressChanged(new ProgressEvent(0));
                return Boolean.valueOf(false);
            } else {
                Log log2;
                StringBuilder stringBuilder2;
                try {
                    if (!(TransferNetworkLossHandler.getInstance() == null || TransferNetworkLossHandler.getInstance().isNetworkConnected())) {
                        log2 = LOGGER;
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Thread:[");
                        stringBuilder2.append(Thread.currentThread().getId());
                        stringBuilder2.append("]: Network wasn't available.");
                        log2.info(stringBuilder2.toString());
                        this.updater.updateState(this.upload.id, TransferState.WAITING_FOR_NETWORK);
                        LOGGER.debug("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                        new ProgressEvent(0).setEventCode(32);
                        newProgressListener.progressChanged(new ProgressEvent(0));
                        return Boolean.valueOf(false);
                    }
                } catch (TransferUtilityException e2) {
                    log2 = LOGGER;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("TransferUtilityException: [");
                    stringBuilder2.append(e2);
                    stringBuilder2.append("]");
                    log2.error(stringBuilder2.toString());
                }
                Log log3;
                if (RetryUtils.isInterrupted(e)) {
                    log3 = LOGGER;
                    r2 = new StringBuilder();
                    r2.append("Transfer is interrupted. ");
                    r2.append(e);
                    log3.info(r2.toString());
                    this.updater.updateState(this.upload.id, TransferState.FAILED);
                    return Boolean.valueOf(false);
                }
                log3 = LOGGER;
                r2 = new StringBuilder();
                r2.append("Failed to upload: ");
                r2.append(this.upload.id);
                r2.append(" due to ");
                r2.append(e.getMessage());
                log3.debug(r2.toString());
                this.updater.throwError(this.upload.id, e);
                this.updater.updateState(this.upload.id, TransferState.FAILED);
                return Boolean.valueOf(false);
            }
        }
    }

    private void completeMultiPartUpload(int i, String str, String str2, String str3) throws AmazonClientException, AmazonServiceException {
        AmazonWebServiceRequest completeMultipartUploadRequest = new CompleteMultipartUploadRequest(str, str2, str3, this.dbUtil.queryPartETagsOfUpload(i));
        TransferUtility.appendMultipartTransferServiceUserAgentString(completeMultipartUploadRequest);
        this.s3.completeMultipartUpload(completeMultipartUploadRequest);
    }

    private void abortMultiPartUpload(int i, String str, String str2, String str3) {
        LOGGER.info("Aborting the multipart since complete multipart failed.");
        try {
            this.s3.abortMultipartUpload(new AbortMultipartUploadRequest(str, str2, str3));
            str = LOGGER;
            str2 = new StringBuilder();
            str2.append("Successfully aborted multipart upload: ");
            str2.append(i);
            str.debug(str2.toString());
        } catch (String str4) {
            str2 = LOGGER;
            str3 = new StringBuilder();
            str3.append("Failed to abort the multipart upload: ");
            str3.append(i);
            str2.debug(str3.toString(), str4);
        }
    }

    private String initiateMultipartUpload(PutObjectRequest putObjectRequest) {
        putObjectRequest = new InitiateMultipartUploadRequest(putObjectRequest.getBucketName(), putObjectRequest.getKey()).withCannedACL(putObjectRequest.getCannedAcl()).withObjectMetadata(putObjectRequest.getMetadata()).withSSEAwsKeyManagementParams(putObjectRequest.getSSEAwsKeyManagementParams()).withTagging(putObjectRequest.getTagging());
        TransferUtility.appendMultipartTransferServiceUserAgentString(putObjectRequest);
        return this.s3.initiateMultipartUpload(putObjectRequest).getUploadId();
    }

    private PutObjectRequest createPutObjectRequest(TransferRecord transferRecord) {
        File file = new File(transferRecord.file);
        AbstractPutObjectRequest putObjectRequest = new PutObjectRequest(transferRecord.bucketName, transferRecord.key, file);
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentLength(file.length());
        String str = transferRecord.headerCacheControl;
        if (str != null) {
            objectMetadata.setCacheControl(str);
        }
        str = transferRecord.headerContentDisposition;
        if (str != null) {
            objectMetadata.setContentDisposition(str);
        }
        str = transferRecord.headerContentEncoding;
        if (str != null) {
            objectMetadata.setContentEncoding(str);
        }
        str = transferRecord.headerContentType;
        if (str != null) {
            objectMetadata.setContentType(str);
        } else {
            objectMetadata.setContentType(Mimetypes.getInstance().getMimetype(file));
        }
        String str2 = transferRecord.headerStorageClass;
        if (str2 != null) {
            putObjectRequest.setStorageClass(str2);
        }
        str2 = transferRecord.expirationTimeRuleId;
        if (str2 != null) {
            objectMetadata.setExpirationTimeRuleId(str2);
        }
        str2 = transferRecord.httpExpires;
        if (str2 != null) {
            objectMetadata.setHttpExpiresDate(new Date(Long.valueOf(str2).longValue()));
        }
        str2 = transferRecord.sseAlgorithm;
        if (str2 != null) {
            objectMetadata.setSSEAlgorithm(str2);
        }
        Map map = transferRecord.userMetadata;
        if (map != null) {
            objectMetadata.setUserMetadata(map);
            str2 = (String) transferRecord.userMetadata.get(Headers.S3_TAGGING);
            if (str2 != null) {
                try {
                    String[] split = str2.split("&");
                    List arrayList = new ArrayList();
                    for (String split2 : split) {
                        String[] split3 = split2.split(OBJECT_TAG_KEY_VALUE_SEPARATOR);
                        arrayList.add(new Tag(split3[0], split3[1]));
                    }
                    putObjectRequest.setTagging(new ObjectTagging(arrayList));
                } catch (Throwable e) {
                    LOGGER.error("Error in passing the object tags as request headers.", e);
                }
            }
            str2 = (String) transferRecord.userMetadata.get(Headers.REDIRECT_LOCATION);
            if (str2 != null) {
                putObjectRequest.setRedirectLocation(str2);
            }
            str2 = (String) transferRecord.userMetadata.get(Headers.REQUESTER_PAYS_HEADER);
            if (str2 != null) {
                putObjectRequest.setRequesterPays("requester".equals(str2));
            }
        }
        str2 = transferRecord.md5;
        if (str2 != null) {
            objectMetadata.setContentMD5(str2);
        }
        str2 = transferRecord.sseKMSKey;
        if (str2 != null) {
            putObjectRequest.setSSEAwsKeyManagementParams(new SSEAwsKeyManagementParams(str2));
        }
        putObjectRequest.setMetadata(objectMetadata);
        putObjectRequest.setCannedAcl(getCannedAclFromString(transferRecord.cannedAcl));
        return putObjectRequest;
    }

    private static CannedAccessControlList getCannedAclFromString(String str) {
        return str == null ? null : (CannedAccessControlList) CANNED_ACL_MAP.get(str);
    }
}
