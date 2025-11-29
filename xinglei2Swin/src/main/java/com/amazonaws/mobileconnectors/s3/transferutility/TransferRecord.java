package com.amazonaws.mobileconnectors.s3.transferutility;

import android.database.Cursor;
import android.net.ConnectivityManager;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.util.json.JsonUtils;
import com.google.gson.Gson;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

class TransferRecord {
    private static final Log LOGGER = LogFactory.getLog(TransferRecord.class);
    public String bucketName;
    public long bytesCurrent;
    public long bytesTotal;
    public String cannedAcl;
    public String eTag;
    public String expirationTimeRuleId;
    public String file;
    public long fileOffset;
    private Gson gson = new Gson();
    public String headerCacheControl;
    public String headerContentDisposition;
    public String headerContentEncoding;
    public String headerContentLanguage;
    public String headerContentType;
    public String headerExpire;
    public String headerStorageClass;
    public String httpExpires;
    public int id;
    public int isEncrypted;
    public int isLastPart;
    public int isMultipart;
    public int isRequesterPays;
    public String key;
    public int mainUploadId;
    public String md5;
    public String multipartId;
    public int partNumber;
    public long rangeLast;
    public long rangeStart;
    public long speed;
    public String sseAlgorithm;
    public String sseKMSKey;
    public TransferState state;
    private Future<?> submittedTask;
    public TransferUtilityOptions transferUtilityOptions;
    public TransferType type;
    public Map<String, String> userMetadata;
    public String versionId;

    public TransferRecord(int i) {
        this.id = i;
    }

    public void updateFromDB(Cursor cursor) {
        this.id = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_ID));
        this.mainUploadId = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_MAIN_UPLOAD_ID));
        this.type = TransferType.getType(cursor.getString(cursor.getColumnIndexOrThrow("type")));
        this.state = TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_STATE)));
        this.bucketName = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_BUCKET_NAME));
        this.key = cursor.getString(cursor.getColumnIndexOrThrow("key"));
        this.versionId = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_VERSION_ID));
        this.bytesTotal = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_BYTES_TOTAL));
        this.bytesCurrent = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_BYTES_CURRENT));
        this.speed = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_SPEED));
        this.isRequesterPays = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_IS_REQUESTER_PAYS));
        this.isMultipart = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_IS_MULTIPART));
        this.isLastPart = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_IS_LAST_PART));
        this.isEncrypted = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_IS_ENCRYPTED));
        this.partNumber = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_PART_NUM));
        this.eTag = cursor.getString(cursor.getColumnIndexOrThrow("etag"));
        this.file = cursor.getString(cursor.getColumnIndexOrThrow("file"));
        this.multipartId = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_MULTIPART_ID));
        this.rangeStart = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_DATA_RANGE_START));
        this.rangeLast = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_DATA_RANGE_LAST));
        this.fileOffset = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_FILE_OFFSET));
        this.headerContentType = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_HEADER_CONTENT_TYPE));
        this.headerContentLanguage = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_HEADER_CONTENT_LANGUAGE));
        this.headerContentDisposition = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_HEADER_CONTENT_DISPOSITION));
        this.headerContentEncoding = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_HEADER_CONTENT_ENCODING));
        this.headerCacheControl = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_HEADER_CACHE_CONTROL));
        this.headerExpire = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_HEADER_EXPIRE));
        this.userMetadata = JsonUtils.jsonToMap(cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_USER_METADATA)));
        this.expirationTimeRuleId = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_EXPIRATION_TIME_RULE_ID));
        this.httpExpires = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_HTTP_EXPIRES_DATE));
        this.sseAlgorithm = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_SSE_ALGORITHM));
        this.sseKMSKey = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_SSE_KMS_KEY));
        this.md5 = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_CONTENT_MD5));
        this.cannedAcl = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_CANNED_ACL));
        this.headerStorageClass = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_HEADER_STORAGE_CLASS));
        this.transferUtilityOptions = (TransferUtilityOptions) this.gson.fromJson(cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_TRANSFER_UTILITY_OPTIONS)), TransferUtilityOptions.class);
    }

    public boolean start(AmazonS3 amazonS3, TransferDBUtil transferDBUtil, TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        if (isRunning() || !checkIsReadyToRun() || checkPreferredNetworkAvailability(transferStatusUpdater, connectivityManager) == null) {
            return null;
        }
        if (this.type.equals(TransferType.DOWNLOAD) != null) {
            this.submittedTask = TransferThreadPool.submitTask(new DownloadTask(this, amazonS3, transferStatusUpdater));
        } else {
            this.submittedTask = TransferThreadPool.submitTask(new UploadTask(this, amazonS3, transferDBUtil, transferStatusUpdater));
        }
        return true;
    }

    public boolean pause(AmazonS3 amazonS3, TransferStatusUpdater transferStatusUpdater) {
        if (isFinalState(this.state) != null || TransferState.PAUSED.equals(this.state) != null || TransferState.PENDING_PAUSE.equals(this.state) != null) {
            return null;
        }
        transferStatusUpdater.updateState(this.id, TransferState.PENDING_PAUSE);
        if (isRunning() != null) {
            this.submittedTask.cancel(true);
        }
        return true;
    }

    boolean pauseIfRequiredForNetworkInterruption(AmazonS3 amazonS3, TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        amazonS3 = checkPreferredNetworkAvailability(transferStatusUpdater, connectivityManager);
        transferStatusUpdater = null;
        if (amazonS3 == null && isFinalState(this.state) == null) {
            transferStatusUpdater = true;
            if (isRunning() != null) {
                this.submittedTask.cancel(true);
            }
        }
        return transferStatusUpdater;
    }

    public boolean cancel(final AmazonS3 amazonS3, TransferStatusUpdater transferStatusUpdater) {
        if (isFinalState(this.state)) {
            return null;
        }
        transferStatusUpdater.updateState(this.id, TransferState.PENDING_CANCEL);
        if (isRunning() != null) {
            this.submittedTask.cancel(true);
        }
        if (TransferType.UPLOAD.equals(this.type) != null && this.isMultipart == 1) {
            new Thread(new Runnable() {
                public void run() {
                    try {
                        amazonS3.abortMultipartUpload(new AbortMultipartUploadRequest(TransferRecord.this.bucketName, TransferRecord.this.key, TransferRecord.this.multipartId));
                        Log access$000 = TransferRecord.LOGGER;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Successfully clean up multipart upload: ");
                        stringBuilder.append(TransferRecord.this.id);
                        access$000.debug(stringBuilder.toString());
                    } catch (Throwable e) {
                        Log access$0002 = TransferRecord.LOGGER;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Failed to abort multiplart upload: ");
                        stringBuilder2.append(TransferRecord.this.id);
                        access$0002.debug(stringBuilder2.toString(), e);
                    }
                }
            }).start();
        } else if (TransferType.DOWNLOAD.equals(this.type) != null) {
            new File(this.file).delete();
        }
        return true;
    }

    boolean isRunning() {
        Future future = this.submittedTask;
        return (future == null || future.isDone()) ? false : true;
    }

    void waitTillFinish(long j) throws InterruptedException, ExecutionException, TimeoutException {
        if (isRunning()) {
            this.submittedTask.get(j, TimeUnit.MILLISECONDS);
        }
    }

    private boolean isFinalState(TransferState transferState) {
        if (!(TransferState.COMPLETED.equals(transferState) || TransferState.FAILED.equals(transferState))) {
            if (TransferState.CANCELED.equals(transferState) == null) {
                return null;
            }
        }
        return true;
    }

    private boolean checkIsReadyToRun() {
        return this.partNumber == 0 && !TransferState.COMPLETED.equals(this.state);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append("id:");
        stringBuilder.append(this.id);
        String str = ",";
        stringBuilder.append(str);
        stringBuilder.append("bucketName:");
        stringBuilder.append(this.bucketName);
        stringBuilder.append(str);
        stringBuilder.append("key:");
        stringBuilder.append(this.key);
        stringBuilder.append(str);
        stringBuilder.append("file:");
        stringBuilder.append(this.file);
        stringBuilder.append(str);
        stringBuilder.append("type:");
        stringBuilder.append(this.type);
        stringBuilder.append(str);
        stringBuilder.append("bytesTotal:");
        stringBuilder.append(this.bytesTotal);
        stringBuilder.append(str);
        stringBuilder.append("bytesCurrent:");
        stringBuilder.append(this.bytesCurrent);
        stringBuilder.append(str);
        stringBuilder.append("fileOffset:");
        stringBuilder.append(this.fileOffset);
        stringBuilder.append(str);
        stringBuilder.append("state:");
        stringBuilder.append(this.state);
        stringBuilder.append(str);
        stringBuilder.append("cannedAcl:");
        stringBuilder.append(this.cannedAcl);
        stringBuilder.append(str);
        stringBuilder.append("mainUploadId:");
        stringBuilder.append(this.mainUploadId);
        stringBuilder.append(str);
        stringBuilder.append("isMultipart:");
        stringBuilder.append(this.isMultipart);
        stringBuilder.append(str);
        stringBuilder.append("isLastPart:");
        stringBuilder.append(this.isLastPart);
        stringBuilder.append(str);
        stringBuilder.append("partNumber:");
        stringBuilder.append(this.partNumber);
        stringBuilder.append(str);
        stringBuilder.append("multipartId:");
        stringBuilder.append(this.multipartId);
        stringBuilder.append(str);
        stringBuilder.append("eTag:");
        stringBuilder.append(this.eTag);
        stringBuilder.append(str);
        stringBuilder.append("storageClass:");
        stringBuilder.append(this.headerStorageClass);
        stringBuilder.append(str);
        stringBuilder.append("userMetadata:");
        stringBuilder.append(this.userMetadata.toString());
        stringBuilder.append(str);
        stringBuilder.append("transferUtilityOptions:");
        stringBuilder.append(this.gson.toJson(this.transferUtilityOptions));
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private boolean checkPreferredNetworkAvailability(TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            return true;
        }
        TransferUtilityOptions transferUtilityOptions = this.transferUtilityOptions;
        if (transferUtilityOptions == null || transferUtilityOptions.getTransferNetworkConnectionType().isConnected(connectivityManager) != null) {
            return true;
        }
        connectivityManager = LOGGER;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Network Connection ");
        stringBuilder.append(this.transferUtilityOptions.getTransferNetworkConnectionType());
        stringBuilder.append(" is not available.");
        connectivityManager.info(stringBuilder.toString());
        transferStatusUpdater.updateState(this.id, TransferState.WAITING_FOR_NETWORK);
        return null;
    }
}
