package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.Download;
import com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileDownload;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import java.io.IOException;
import java.util.Collection;

public class MultipleFileDownloadImpl extends MultipleFileTransfer<Download> implements MultipleFileDownload {
    private final String bucketName;
    private final String keyPrefix;

    public MultipleFileDownloadImpl(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, String str2, String str3, Collection<? extends Download> collection) {
        super(str, transferProgress, progressListenerChain, collection);
        this.keyPrefix = str2;
        this.bucketName = str3;
    }

    public String getKeyPrefix() {
        return this.keyPrefix;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public void waitForCompletion() throws AmazonClientException, AmazonServiceException, InterruptedException {
        if (!this.subTransfers.isEmpty()) {
            super.waitForCompletion();
        }
    }

    public void abort() throws IOException {
        for (DownloadImpl abortWithoutNotifyingStateChangeListener : this.subTransfers) {
            abortWithoutNotifyingStateChangeListener.abortWithoutNotifyingStateChangeListener();
        }
        for (DownloadImpl abortWithoutNotifyingStateChangeListener2 : this.subTransfers) {
            abortWithoutNotifyingStateChangeListener2.notifyStateChangeListeners(TransferState.Canceled);
        }
    }
}
