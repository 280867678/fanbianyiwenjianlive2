package com.amazonaws.mobileconnectors.s3.transferutility;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.retry.RetryUtils;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketTimeoutException;
import java.util.concurrent.Callable;

class DownloadTask implements Callable<Boolean> {
    private static final Log LOGGER = LogFactory.getLog(DownloadTask.class);
    private static final int SIXTEEN_KB = 16384;
    private final TransferRecord download;
    private final AmazonS3 s3;
    private final TransferStatusUpdater updater;

    public DownloadTask(TransferRecord transferRecord, AmazonS3 amazonS3, TransferStatusUpdater transferStatusUpdater) {
        this.download = transferRecord;
        this.s3 = amazonS3;
        this.updater = transferStatusUpdater;
    }

    public Boolean call() {
        DownloadTask downloadTask = this;
        String str = "]: Network wasn't available.";
        String str2 = "Thread:[";
        String str3 = "]";
        String str4 = "TransferUtilityException: [";
        try {
            if (!(TransferNetworkLossHandler.getInstance() == null || TransferNetworkLossHandler.getInstance().isNetworkConnected())) {
                Log log = LOGGER;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(Thread.currentThread().getId());
                stringBuilder.append(str);
                log.info(stringBuilder.toString());
                downloadTask.updater.updateState(downloadTask.download.id, TransferState.WAITING_FOR_NETWORK);
                return Boolean.valueOf(false);
            }
        } catch (TransferUtilityException e) {
            Log log2 = LOGGER;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str4);
            stringBuilder2.append(e);
            stringBuilder2.append(str3);
            log2.error(stringBuilder2.toString());
        }
        downloadTask.updater.updateState(downloadTask.download.id, TransferState.IN_PROGRESS);
        ProgressListener newProgressListener = downloadTask.updater.newProgressListener(downloadTask.download.id);
        try {
            AmazonWebServiceRequest getObjectRequest = new GetObjectRequest(downloadTask.download.bucketName, downloadTask.download.key);
            TransferUtility.appendTransferServiceUserAgentString(getObjectRequest);
            File file = new File(downloadTask.download.file);
            long length = file.length();
            if (length > 0) {
                LOGGER.debug(String.format("Resume transfer %d from %d bytes", new Object[]{Integer.valueOf(downloadTask.download.id), Long.valueOf(length)}));
                getObjectRequest.setRange(length, -1);
            }
            getObjectRequest.setGeneralProgressListener(newProgressListener);
            S3Object object = downloadTask.s3.getObject(getObjectRequest);
            if (object == null) {
                downloadTask.updater.throwError(downloadTask.download.id, new IllegalStateException("AmazonS3.getObject returns null"));
                downloadTask.updater.updateState(downloadTask.download.id, TransferState.FAILED);
                return Boolean.valueOf(false);
            }
            long instanceLength = object.getObjectMetadata().getInstanceLength();
            downloadTask.updater.updateProgress(downloadTask.download.id, length, instanceLength, true);
            saveToFile(object.getObjectContent(), file);
            downloadTask.updater.updateProgress(downloadTask.download.id, instanceLength, instanceLength, true);
            downloadTask.updater.updateState(downloadTask.download.id, TransferState.COMPLETED);
            return Boolean.valueOf(true);
        } catch (Throwable e2) {
            Throwable th = e2;
            String str5 = "Transfer is ";
            StringBuilder stringBuilder3;
            if (TransferState.PENDING_CANCEL.equals(downloadTask.download.state)) {
                downloadTask.updater.updateState(downloadTask.download.id, TransferState.CANCELED);
                log = LOGGER;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str5);
                stringBuilder3.append(TransferState.CANCELED);
                log.info(stringBuilder3.toString());
                return Boolean.valueOf(false);
            } else if (TransferState.PENDING_PAUSE.equals(downloadTask.download.state)) {
                downloadTask.updater.updateState(downloadTask.download.id, TransferState.PAUSED);
                log = LOGGER;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str5);
                stringBuilder3.append(TransferState.PAUSED);
                log.info(stringBuilder3.toString());
                new ProgressEvent(0).setEventCode(32);
                newProgressListener.progressChanged(new ProgressEvent(0));
                return Boolean.valueOf(false);
            } else {
                try {
                    if (!(TransferNetworkLossHandler.getInstance() == null || TransferNetworkLossHandler.getInstance().isNetworkConnected())) {
                        log = LOGGER;
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append(str2);
                        stringBuilder4.append(Thread.currentThread().getId());
                        stringBuilder4.append(str);
                        log.info(stringBuilder4.toString());
                        downloadTask.updater.updateState(downloadTask.download.id, TransferState.WAITING_FOR_NETWORK);
                        LOGGER.debug("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                        new ProgressEvent(0).setEventCode(32);
                        newProgressListener.progressChanged(new ProgressEvent(0));
                        return Boolean.valueOf(false);
                    }
                } catch (TransferUtilityException e3) {
                    Log log3 = LOGGER;
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append(str4);
                    stringBuilder5.append(e3);
                    stringBuilder5.append(str3);
                    log3.error(stringBuilder5.toString());
                }
                if (RetryUtils.isInterrupted(th)) {
                    log = LOGGER;
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Transfer is interrupted. ");
                    stringBuilder3.append(th);
                    log.info(stringBuilder3.toString());
                    downloadTask.updater.updateState(downloadTask.download.id, TransferState.FAILED);
                    return Boolean.valueOf(false);
                }
                log = LOGGER;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Failed to download: ");
                stringBuilder3.append(downloadTask.download.id);
                stringBuilder3.append(" due to ");
                stringBuilder3.append(th.getMessage());
                log.debug(stringBuilder3.toString());
                downloadTask.updater.throwError(downloadTask.download.id, th);
                downloadTask.updater.updateState(downloadTask.download.id, TransferState.FAILED);
                return Boolean.valueOf(false);
            }
        }
    }

    private void saveToFile(InputStream inputStream, File file) {
        StringBuilder stringBuilder;
        String stringBuilder2;
        StringBuilder stringBuilder3;
        String str = "got exception";
        File parentFile = file.getParentFile();
        if (!(parentFile == null || parentFile.exists())) {
            parentFile.mkdirs();
        }
        OutputStream outputStream = null;
        try {
            OutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, file.length() > 0));
            try {
                file = new byte[16384];
                while (true) {
                    int read = inputStream.read(file);
                    if (read != -1) {
                        bufferedOutputStream.write(file, 0, read);
                    } else {
                        try {
                            break;
                        } catch (File file2) {
                            LOGGER.warn(str, file2);
                        }
                    }
                }
                bufferedOutputStream.close();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (InputStream inputStream2) {
                        LOGGER.warn(str, inputStream2);
                    }
                }
            } catch (SocketTimeoutException e) {
                file2 = e;
                outputStream = bufferedOutputStream;
                stringBuilder = new StringBuilder();
                stringBuilder.append("SocketTimeoutException: Unable to retrieve contents over network: ");
                stringBuilder.append(file2.getMessage());
                stringBuilder2 = stringBuilder.toString();
                LOGGER.error(stringBuilder2);
                throw new AmazonClientException(stringBuilder2, file2);
            } catch (IOException e2) {
                file2 = e2;
                outputStream = bufferedOutputStream;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Unable to store object contents to disk: ");
                stringBuilder3.append(file2.getMessage());
                throw new AmazonClientException(stringBuilder3.toString(), file2);
            } catch (Throwable th) {
                file2 = th;
                outputStream = bufferedOutputStream;
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable e3) {
                        LOGGER.warn(str, e3);
                    }
                }
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (InputStream inputStream22) {
                        LOGGER.warn(str, inputStream22);
                    }
                }
                throw file2;
            }
        } catch (SocketTimeoutException e4) {
            file2 = e4;
            stringBuilder = new StringBuilder();
            stringBuilder.append("SocketTimeoutException: Unable to retrieve contents over network: ");
            stringBuilder.append(file2.getMessage());
            stringBuilder2 = stringBuilder.toString();
            LOGGER.error(stringBuilder2);
            throw new AmazonClientException(stringBuilder2, file2);
        } catch (IOException e5) {
            file2 = e5;
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Unable to store object contents to disk: ");
            stringBuilder3.append(file2.getMessage());
            throw new AmazonClientException(stringBuilder3.toString(), file2);
        } catch (Throwable th2) {
            file2 = th2;
            if (outputStream != null) {
                outputStream.close();
            }
            if (inputStream22 != null) {
                inputStream22.close();
            }
            throw file2;
        }
    }
}
