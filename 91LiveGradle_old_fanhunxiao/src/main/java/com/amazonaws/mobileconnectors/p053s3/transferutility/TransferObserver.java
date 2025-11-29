package com.amazonaws.mobileconnectors.p053s3.transferutility;

import android.database.Cursor;
import java.io.File;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferObserver */
public class TransferObserver {
    private String bucket;
    private long bytesTotal;
    private long bytesTransferred;
    private String filePath;

    /* renamed from: id */
    private final int f1187id;
    private String key;
    private TransferStatusListener statusListener;
    private TransferListener transferListener;
    private TransferState transferState;

    TransferObserver(int i, TransferDBUtil transferDBUtil, String str, String str2, File file) {
        this.f1187id = i;
        this.bucket = str;
        this.key = str2;
        this.filePath = file.getAbsolutePath();
        this.bytesTotal = file.length();
        this.transferState = TransferState.WAITING;
    }

    TransferObserver(int i, TransferDBUtil transferDBUtil, String str, String str2, File file, TransferListener transferListener2) {
        this(i, transferDBUtil, str, str2, file);
        setTransferListener(transferListener2);
    }

    TransferObserver(int i, TransferDBUtil transferDBUtil) {
        this.f1187id = i;
    }

    /* access modifiers changed from: protected */
    public void updateFromDB(Cursor cursor) {
        this.bucket = cursor.getString(cursor.getColumnIndexOrThrow("bucket_name"));
        this.key = cursor.getString(cursor.getColumnIndexOrThrow("key"));
        this.bytesTotal = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_total"));
        this.bytesTransferred = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_current"));
        this.transferState = TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow("state")));
        this.filePath = cursor.getString(cursor.getColumnIndexOrThrow("file"));
    }

    public void setTransferListener(TransferListener transferListener2) {
        if (transferListener2 != null) {
            synchronized (this) {
                cleanTransferListener();
                this.statusListener = new TransferStatusListener();
                TransferStatusUpdater.registerListener(this.f1187id, this.statusListener);
                this.transferListener = transferListener2;
                TransferStatusUpdater.registerListener(this.f1187id, this.transferListener);
            }
        }
    }

    public int getId() {
        return this.f1187id;
    }

    public void cleanTransferListener() {
        synchronized (this) {
            if (this.transferListener != null) {
                TransferStatusUpdater.unregisterListener(this.f1187id, this.transferListener);
                this.transferListener = null;
            }
            if (this.statusListener != null) {
                TransferStatusUpdater.unregisterListener(this.f1187id, this.statusListener);
                this.statusListener = null;
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferObserver$TransferStatusListener */
    public class TransferStatusListener implements TransferListener {
        @Override // com.amazonaws.mobileconnectors.p053s3.transferutility.TransferListener
        public void onError(int i, Exception exc) {
        }

        private TransferStatusListener() {
        }

        @Override // com.amazonaws.mobileconnectors.p053s3.transferutility.TransferListener
        public void onStateChanged(int i, TransferState transferState) {
            TransferObserver.this.transferState = transferState;
        }

        @Override // com.amazonaws.mobileconnectors.p053s3.transferutility.TransferListener
        public void onProgressChanged(int i, long j, long j2) {
            TransferObserver.this.bytesTransferred = j;
            TransferObserver.this.bytesTotal = j2;
        }
    }

    public String toString() {
        return "TransferObserver{id=" + this.f1187id + ", bucket='" + this.bucket + '\'' + ", key='" + this.key + '\'' + ", bytesTotal=" + this.bytesTotal + ", bytesTransferred=" + this.bytesTransferred + ", transferState=" + this.transferState + ", filePath='" + this.filePath + '\'' + '}';
    }
}
