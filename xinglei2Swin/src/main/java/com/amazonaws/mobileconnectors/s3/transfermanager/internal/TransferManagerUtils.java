package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.mobileconnectors.s3.transfermanager.PauseStatus;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManagerConfiguration;
import com.amazonaws.services.s3.model.CopyObjectRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import java.io.File;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

public class TransferManagerUtils {
    public static ThreadPoolExecutor createDefaultExecutorService() {
        return (ThreadPoolExecutor) Executors.newFixedThreadPool(10, new ThreadFactory() {
            private int threadCount = 1;

            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                runnable = new StringBuilder();
                runnable.append("s3-transfer-manager-worker-");
                int i = this.threadCount;
                this.threadCount = i + 1;
                runnable.append(i);
                thread.setName(runnable.toString());
                return thread;
            }
        });
    }

    public static boolean isUploadParallelizable(PutObjectRequest putObjectRequest, boolean z) {
        boolean z2 = false;
        if (z) {
            return false;
        }
        if (getRequestFile(putObjectRequest) != null) {
            z2 = true;
        }
        return z2;
    }

    public static long getContentLength(PutObjectRequest putObjectRequest) {
        File requestFile = getRequestFile(putObjectRequest);
        if (requestFile != null) {
            return requestFile.length();
        }
        return (putObjectRequest.getInputStream() == null || putObjectRequest.getMetadata().getContentLength() <= 0) ? -1 : putObjectRequest.getMetadata().getContentLength();
    }

    public static long calculateOptimalPartSize(PutObjectRequest putObjectRequest, TransferManagerConfiguration transferManagerConfiguration) {
        double contentLength = (double) getContentLength(putObjectRequest);
        Double.isNaN(contentLength);
        return (long) Math.max(Math.ceil(contentLength / 10000.0d), (double) transferManagerConfiguration.getMinimumUploadPartSize());
    }

    public static boolean shouldUseMultipartUpload(PutObjectRequest putObjectRequest, TransferManagerConfiguration transferManagerConfiguration) {
        return getContentLength(putObjectRequest) > transferManagerConfiguration.getMultipartUploadThreshold() ? true : null;
    }

    public static File getRequestFile(PutObjectRequest putObjectRequest) {
        return putObjectRequest.getFile() != null ? putObjectRequest.getFile() : null;
    }

    public static long calculateOptimalPartSizeForCopy(CopyObjectRequest copyObjectRequest, TransferManagerConfiguration transferManagerConfiguration, long j) {
        j = (double) j;
        Double.isNaN(j);
        return (long) Math.max(Math.ceil(j / 4666723172467343360L), (double) transferManagerConfiguration.getMultipartCopyPartSize());
    }

    public static PauseStatus determinePauseStatus(TransferState transferState, boolean z) {
        if (z) {
            if (transferState == TransferState.Waiting) {
                return PauseStatus.CANCELLED_BEFORE_START;
            }
            if (transferState == TransferState.InProgress) {
                return PauseStatus.CANCELLED;
            }
        }
        if (transferState == TransferState.Waiting) {
            return PauseStatus.NOT_STARTED;
        }
        return PauseStatus.NO_EFFECT;
    }
}
