package com.amazonaws.mobileconnectors.s3.transferutility;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.services.s3.model.UploadPartResult;
import java.util.concurrent.Callable;

class UploadPartTask implements Callable<Boolean> {
    private static final Log LOGGER = LogFactory.getLog(UploadPartTask.class);
    private final TransferDBUtil dbUtil;
    private final AmazonS3 s3;
    private final UploadPartRequest uploadPartRequest;
    private final UploadPartTaskMetadata uploadPartTaskMetadata;
    private final UploadTaskProgressListener uploadTaskProgressListener;

    private class UploadPartTaskProgressListener implements ProgressListener {
        private long bytesTransferredSoFar;
        private UploadTaskProgressListener uploadTaskProgressListener;

        public UploadPartTaskProgressListener(UploadTaskProgressListener uploadTaskProgressListener) {
            this.uploadTaskProgressListener = uploadTaskProgressListener;
        }

        public void progressChanged(ProgressEvent progressEvent) {
            if (32 == progressEvent.getEventCode()) {
                UploadPartTask.LOGGER.info("Reset Event triggered. Resetting the bytesCurrent to 0.");
                this.bytesTransferredSoFar = 0;
            } else {
                this.bytesTransferredSoFar += progressEvent.getBytesTransferred();
            }
            this.uploadTaskProgressListener.onProgressChanged(UploadPartTask.this.uploadPartRequest.getPartNumber(), this.bytesTransferredSoFar);
        }
    }

    public UploadPartTask(UploadPartTaskMetadata uploadPartTaskMetadata, UploadTaskProgressListener uploadTaskProgressListener, UploadPartRequest uploadPartRequest, AmazonS3 amazonS3, TransferDBUtil transferDBUtil) {
        this.uploadPartTaskMetadata = uploadPartTaskMetadata;
        this.uploadTaskProgressListener = uploadTaskProgressListener;
        this.uploadPartRequest = uploadPartRequest;
        this.s3 = amazonS3;
        this.dbUtil = transferDBUtil;
    }

    public Boolean call() throws Exception {
        try {
            this.uploadPartTaskMetadata.state = TransferState.IN_PROGRESS;
            this.uploadPartRequest.setGeneralProgressListener(new UploadPartTaskProgressListener(this.uploadTaskProgressListener));
            UploadPartResult uploadPart = this.s3.uploadPart(this.uploadPartRequest);
            this.uploadPartTaskMetadata.state = TransferState.PART_COMPLETED;
            this.dbUtil.updateState(this.uploadPartRequest.getId(), TransferState.PART_COMPLETED);
            this.dbUtil.updateETag(this.uploadPartRequest.getId(), uploadPart.getETag());
            return Boolean.valueOf(true);
        } catch (Throwable e) {
            Log log = LOGGER;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Upload part interrupted: ");
            stringBuilder.append(e);
            log.error(stringBuilder.toString());
            new ProgressEvent(0).setEventCode(32);
            this.uploadTaskProgressListener.progressChanged(new ProgressEvent(0));
            try {
                if (!(TransferNetworkLossHandler.getInstance() == null || TransferNetworkLossHandler.getInstance().isNetworkConnected())) {
                    log = LOGGER;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Thread: [");
                    stringBuilder.append(Thread.currentThread().getId());
                    stringBuilder.append("]: Network wasn't available.");
                    log.info(stringBuilder.toString());
                    this.uploadPartTaskMetadata.state = TransferState.WAITING_FOR_NETWORK;
                    this.dbUtil.updateState(this.uploadPartRequest.getId(), TransferState.WAITING_FOR_NETWORK);
                    LOGGER.info("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                    return Boolean.valueOf(false);
                }
            } catch (TransferUtilityException e2) {
                Log log2 = LOGGER;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("TransferUtilityException: [");
                stringBuilder2.append(e2);
                stringBuilder2.append("]");
                log2.error(stringBuilder2.toString());
            }
            this.uploadPartTaskMetadata.state = TransferState.FAILED;
            this.dbUtil.updateState(this.uploadPartRequest.getId(), TransferState.FAILED);
            LOGGER.error("Encountered error uploading part ", e);
            throw e;
        }
    }
}
