package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManagerConfiguration;
import com.amazonaws.mobileconnectors.s3.transfermanager.model.CopyResult;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.Headers;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.CopyObjectRequest;
import com.amazonaws.services.s3.model.CopyObjectResult;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PartETag;
import com.amazonaws.services.s3.model.StorageClass;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class CopyCallable implements Callable<CopyResult> {
    private static final Log log = LogFactory.getLog(CopyCallable.class);
    private final TransferManagerConfiguration configuration;
    private final CopyImpl copy;
    private final CopyObjectRequest copyObjectRequest;
    private final List<Future<PartETag>> futures = new ArrayList();
    private final ObjectMetadata metadata;
    private String multipartUploadId;
    private final ProgressListenerCallbackExecutor progressListenerChainCallbackExecutor;
    private final AmazonS3 s3;
    private final ExecutorService threadPool;

    public CopyCallable(TransferManager transferManager, ExecutorService executorService, CopyImpl copyImpl, CopyObjectRequest copyObjectRequest, ObjectMetadata objectMetadata, ProgressListenerChain progressListenerChain) {
        this.s3 = transferManager.getAmazonS3Client();
        this.configuration = transferManager.getConfiguration();
        this.threadPool = executorService;
        this.copyObjectRequest = copyObjectRequest;
        this.metadata = objectMetadata;
        this.progressListenerChainCallbackExecutor = ProgressListenerCallbackExecutor.wrapListener(progressListenerChain);
        this.copy = copyImpl;
    }

    List<Future<PartETag>> getFutures() {
        return this.futures;
    }

    String getMultipartUploadId() {
        return this.multipartUploadId;
    }

    public boolean isMultipartCopy() {
        return this.metadata.getContentLength() > this.configuration.getMultipartCopyThreshold();
    }

    public CopyResult call() throws Exception {
        this.copy.setState(TransferState.InProgress);
        if (!isMultipartCopy()) {
            return copyInOneChunk();
        }
        fireProgressEvent(2);
        copyInParts();
        return null;
    }

    private CopyResult copyInOneChunk() {
        CopyObjectResult copyObject = this.s3.copyObject(this.copyObjectRequest);
        CopyResult copyResult = new CopyResult();
        copyResult.setSourceBucketName(this.copyObjectRequest.getSourceBucketName());
        copyResult.setSourceKey(this.copyObjectRequest.getSourceKey());
        copyResult.setDestinationBucketName(this.copyObjectRequest.getDestinationBucketName());
        copyResult.setDestinationKey(this.copyObjectRequest.getDestinationKey());
        copyResult.setETag(copyObject.getETag());
        copyResult.setVersionId(copyObject.getVersionId());
        return copyResult;
    }

    private void copyInParts() throws Exception {
        String destinationBucketName = this.copyObjectRequest.getDestinationBucketName();
        String destinationKey = this.copyObjectRequest.getDestinationKey();
        this.multipartUploadId = initiateMultipartUpload(this.copyObjectRequest);
        try {
            copyPartsInParallel(new CopyPartRequestFactory(this.copyObjectRequest, this.multipartUploadId, getOptimalPartSize(this.metadata.getContentLength()), this.metadata.getContentLength()));
        } catch (Exception e) {
            fireProgressEvent(8);
            try {
                this.s3.abortMultipartUpload(new AbortMultipartUploadRequest(destinationBucketName, destinationKey, this.multipartUploadId));
            } catch (Throwable e2) {
                Log log = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to abort multipart upload, you may need to manually remove uploaded parts: ");
                stringBuilder.append(e2.getMessage());
                log.info(stringBuilder.toString(), e2);
            }
            throw e;
        }
    }

    private long getOptimalPartSize(long j) {
        j = TransferManagerUtils.calculateOptimalPartSizeForCopy(this.copyObjectRequest, this.configuration, j);
        Log log = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Calculated optimal part size: ");
        stringBuilder.append(j);
        log.debug(stringBuilder.toString());
        return j;
    }

    private void copyPartsInParallel(CopyPartRequestFactory copyPartRequestFactory) {
        while (copyPartRequestFactory.hasMoreRequests()) {
            if (this.threadPool.isShutdown()) {
                throw new CancellationException("TransferManager has been shutdown");
            }
            this.futures.add(this.threadPool.submit(new CopyPartCallable(this.s3, copyPartRequestFactory.getNextCopyPartRequest())));
        }
    }

    private String initiateMultipartUpload(CopyObjectRequest copyObjectRequest) {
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
        copyObjectRequest = copyObjectRequest.getNewObjectMetadata();
        if (copyObjectRequest == null) {
            copyObjectRequest = new ObjectMetadata();
        }
        if (copyObjectRequest.getContentType() == null) {
            copyObjectRequest.setContentType(this.metadata.getContentType());
        }
        withCannedACL.setObjectMetadata(copyObjectRequest);
        populateMetadataWithEncryptionParams(this.metadata, copyObjectRequest);
        copyObjectRequest = this.s3.initiateMultipartUpload(withCannedACL).getUploadId();
        Log log = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Initiated new multipart upload: ");
        stringBuilder.append(copyObjectRequest);
        log.debug(stringBuilder.toString());
        return copyObjectRequest;
    }

    private void fireProgressEvent(int i) {
        if (this.progressListenerChainCallbackExecutor != null) {
            ProgressEvent progressEvent = new ProgressEvent(0);
            progressEvent.setEventCode(i);
            this.progressListenerChainCallbackExecutor.progressChanged(progressEvent);
        }
    }

    private void populateMetadataWithEncryptionParams(ObjectMetadata objectMetadata, ObjectMetadata objectMetadata2) {
        objectMetadata = objectMetadata.getUserMetadata();
        Map userMetadata = objectMetadata2.getUserMetadata();
        String[] strArr = new String[]{Headers.CRYPTO_CEK_ALGORITHM, Headers.CRYPTO_IV, Headers.CRYPTO_KEY, Headers.CRYPTO_KEY_V2, Headers.CRYPTO_KEYWRAP_ALGORITHM, Headers.CRYPTO_TAG_LENGTH, Headers.MATERIALS_DESCRIPTION, Headers.UNENCRYPTED_CONTENT_LENGTH, Headers.UNENCRYPTED_CONTENT_MD5};
        if (objectMetadata != null) {
            if (userMetadata == null) {
                userMetadata = new HashMap();
                objectMetadata2.setUserMetadata(userMetadata);
            }
            for (Object obj : strArr) {
                String str = (String) objectMetadata.get(obj);
                if (str != null) {
                    userMetadata.put(obj, str);
                }
            }
        }
    }
}
