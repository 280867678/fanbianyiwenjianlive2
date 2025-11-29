package com.amazonaws.mobileconnectors.p053s3.transferutility;

import com.amazonaws.AmazonClientException;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.retry.RetryUtils;
import com.amazonaws.services.p054s3.AmazonS3;
import com.amazonaws.services.p054s3.model.GetObjectRequest;
import com.amazonaws.services.p054s3.model.S3Object;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.concurrent.Callable;

/* access modifiers changed from: package-private */
/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.DownloadTask */
public class DownloadTask implements Callable<Boolean> {
    private static final Log LOGGER = LogFactory.getLog(DownloadTask.class);
    private final TransferRecord download;

    /* renamed from: s3 */
    private final AmazonS3 f1186s3;
    private final TransferStatusUpdater updater;

    public DownloadTask(TransferRecord transferRecord, AmazonS3 amazonS3, TransferStatusUpdater transferStatusUpdater) {
        this.download = transferRecord;
        this.f1186s3 = amazonS3;
        this.updater = transferStatusUpdater;
    }

    @Override // java.util.concurrent.Callable
    public Boolean call() {
        try {
            if (TransferNetworkLossHandler.getInstance() != null && !TransferNetworkLossHandler.getInstance().isNetworkConnected()) {
                Log log = LOGGER;
                log.info("Thread:[" + Thread.currentThread().getId() + "]: Network wasn't available.");
                this.updater.updateState(this.download.f1188id, TransferState.WAITING_FOR_NETWORK);
                return false;
            }
        } catch (TransferUtilityException e) {
            Log log2 = LOGGER;
            log2.error("TransferUtilityException: [" + e + "]");
        }
        this.updater.updateState(this.download.f1188id, TransferState.IN_PROGRESS);
        ProgressListener newProgressListener = this.updater.newProgressListener(this.download.f1188id);
        try {
            GetObjectRequest getObjectRequest = new GetObjectRequest(this.download.bucketName, this.download.key);
            TransferUtility.appendTransferServiceUserAgentString(getObjectRequest);
            File file = new File(this.download.file);
            long length = file.length();
            if (length > 0) {
                LOGGER.debug(String.format("Resume transfer %d from %d bytes", Integer.valueOf(this.download.f1188id), Long.valueOf(length)));
                getObjectRequest.setRange(length, -1);
            }
            getObjectRequest.setGeneralProgressListener(newProgressListener);
            S3Object object = this.f1186s3.getObject(getObjectRequest);
            if (object == null) {
                this.updater.throwError(this.download.f1188id, new IllegalStateException("AmazonS3.getObject returns null"));
                this.updater.updateState(this.download.f1188id, TransferState.FAILED);
                return false;
            }
            long instanceLength = object.getObjectMetadata().getInstanceLength();
            this.updater.updateProgress(this.download.f1188id, length, instanceLength, true);
            saveToFile(object.getObjectContent(), file);
            this.updater.updateProgress(this.download.f1188id, instanceLength, instanceLength, true);
            this.updater.updateState(this.download.f1188id, TransferState.COMPLETED);
            return true;
        } catch (Exception e2) {
            if (TransferState.PENDING_CANCEL.equals(this.download.state)) {
                this.updater.updateState(this.download.f1188id, TransferState.CANCELED);
                Log log3 = LOGGER;
                log3.info("Transfer is " + TransferState.CANCELED);
                return false;
            } else if (TransferState.PENDING_PAUSE.equals(this.download.state)) {
                this.updater.updateState(this.download.f1188id, TransferState.PAUSED);
                Log log4 = LOGGER;
                log4.info("Transfer is " + TransferState.PAUSED);
                new ProgressEvent(0).setEventCode(32);
                newProgressListener.progressChanged(new ProgressEvent(0));
                return false;
            } else {
                try {
                    if (TransferNetworkLossHandler.getInstance() != null && !TransferNetworkLossHandler.getInstance().isNetworkConnected()) {
                        Log log5 = LOGGER;
                        log5.info("Thread:[" + Thread.currentThread().getId() + "]: Network wasn't available.");
                        this.updater.updateState(this.download.f1188id, TransferState.WAITING_FOR_NETWORK);
                        LOGGER.debug("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                        new ProgressEvent(0).setEventCode(32);
                        newProgressListener.progressChanged(new ProgressEvent(0));
                        return false;
                    }
                } catch (TransferUtilityException e3) {
                    Log log6 = LOGGER;
                    log6.error("TransferUtilityException: [" + e3 + "]");
                }
                if (RetryUtils.isInterrupted(e2)) {
                    Log log7 = LOGGER;
                    log7.info("Transfer is interrupted. " + e2);
                    this.updater.updateState(this.download.f1188id, TransferState.FAILED);
                    return false;
                }
                Log log8 = LOGGER;
                log8.debug("Failed to download: " + this.download.f1188id + " due to " + e2.getMessage());
                this.updater.throwError(this.download.f1188id, e2);
                this.updater.updateState(this.download.f1188id, TransferState.FAILED);
                return false;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x009d A[SYNTHETIC, Splitter:B:42:0x009d] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00a9 A[SYNTHETIC, Splitter:B:47:0x00a9] */
    private void saveToFile(InputStream inputStream, File file) {
        Throwable th;
        SocketTimeoutException e;
        IOException e2;
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        BufferedOutputStream bufferedOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file, file.length() > 0));
            try {
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read != -1) {
                        bufferedOutputStream2.write(bArr, 0, read);
                    } else {
                        try {
                            break;
                        } catch (IOException e3) {
                            LOGGER.warn("got exception", e3);
                        }
                    }
                }
                bufferedOutputStream2.close();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        LOGGER.warn("got exception", e4);
                    }
                }
            } catch (SocketTimeoutException e5) {
                e = e5;
                String str = "SocketTimeoutException: Unable to retrieve contents over network: " + e.getMessage();
                LOGGER.error(str);
                throw new AmazonClientException(str, e);
            } catch (IOException e6) {
                e2 = e6;
                bufferedOutputStream = bufferedOutputStream2;
                throw new AmazonClientException("Unable to store object contents to disk: " + e2.getMessage(), e2);
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = bufferedOutputStream2;
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException e7) {
                        LOGGER.warn("got exception", e7);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e8) {
                        LOGGER.warn("got exception", e8);
                    }
                }
                throw th;
            }
        } catch (SocketTimeoutException e9) {
            e = e9;
            String str2 = "SocketTimeoutException: Unable to retrieve contents over network: " + e.getMessage();
            LOGGER.error(str2);
            throw new AmazonClientException(str2, e);
        } catch (IOException e10) {
            e2 = e10;
            throw new AmazonClientException("Unable to store object contents to disk: " + e2.getMessage(), e2);
        } catch (Throwable th3) {
            th = th3;
            if (bufferedOutputStream != null) {
            }
            if (inputStream != null) {
            }
            throw th;
        }
    }
}
