package com.amazonaws.mobileconnectors.p053s3.transferutility;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.RequestClientOptions;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.services.p054s3.AmazonS3;
import com.amazonaws.services.p054s3.model.CannedAccessControlList;
import com.amazonaws.services.p054s3.model.ObjectMetadata;
import com.amazonaws.util.VersionInfoUtils;
import java.io.File;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility */
public class TransferUtility {
    private static final Object LOCK = new Object();
    private static final Log LOGGER = LogFactory.getLog(TransferUtility.class);
    private static String userAgentFromConfig = "";
    final ConnectivityManager connManager;
    private TransferDBUtil dbUtil;

    /* renamed from: s3 */
    private final AmazonS3 f1189s3;
    private final TransferUtilityOptions transferUtilityOptions;
    private TransferStatusUpdater updater;

    private static String getUserAgentFromConfig() {
        synchronized (LOCK) {
            if (userAgentFromConfig != null) {
                if (!userAgentFromConfig.trim().isEmpty()) {
                    return userAgentFromConfig.trim() + "/";
                }
            }
            return "";
        }
    }

    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility$Builder */
    public static class Builder {
        private Context appContext;
        private AWSConfiguration awsConfig;
        private String defaultBucket;

        /* renamed from: s3 */
        private AmazonS3 f1190s3;
        private TransferUtilityOptions transferUtilityOptions;

        protected Builder() {
        }

        public Builder s3Client(AmazonS3 amazonS3) {
            this.f1190s3 = amazonS3;
            return this;
        }

        public Builder context(Context context) {
            this.appContext = context.getApplicationContext();
            return this;
        }

        public TransferUtility build() {
            if (this.f1190s3 == null) {
                throw new IllegalArgumentException("AmazonS3 client is required please set using .s3Client(yourClient)");
            } else if (this.appContext != null) {
                AWSConfiguration aWSConfiguration = this.awsConfig;
                if (aWSConfiguration == null) {
                    if (this.transferUtilityOptions == null) {
                        this.transferUtilityOptions = new TransferUtilityOptions();
                    }
                    return new TransferUtility(this.f1190s3, this.appContext, this.defaultBucket, this.transferUtilityOptions);
                }
                try {
                    aWSConfiguration.optJsonObject("S3TransferUtility");
                    throw null;
                } catch (Exception e) {
                    throw new IllegalArgumentException("Failed to read S3TransferUtility please check your setup or awsconfiguration.json file", e);
                }
            } else {
                throw new IllegalArgumentException("Context is required please set using .context(applicationContext)");
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private TransferUtility(AmazonS3 amazonS3, Context context, String str, TransferUtilityOptions transferUtilityOptions2) {
        this.f1189s3 = amazonS3;
        this.transferUtilityOptions = transferUtilityOptions2;
        this.dbUtil = new TransferDBUtil(context.getApplicationContext());
        this.updater = TransferStatusUpdater.getInstance(context.getApplicationContext());
        TransferThreadPool.init(this.transferUtilityOptions.getTransferThreadPoolSize());
        this.connManager = (ConnectivityManager) context.getSystemService("connectivity");
    }

    public TransferObserver upload(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        return upload(str, str2, file, objectMetadata, cannedAccessControlList, null);
    }

    public TransferObserver upload(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferListener transferListener) {
        int i;
        if (file == null || file.isDirectory() || !file.exists()) {
            throw new IllegalArgumentException("Invalid file: " + file);
        }
        if (shouldUploadInMultipart(file)) {
            i = createMultipartUploadRecords(str, str2, file, objectMetadata, cannedAccessControlList);
        } else {
            i = Integer.parseInt(this.dbUtil.insertSingleTransferRecord(TransferType.UPLOAD, str, str2, file, objectMetadata, cannedAccessControlList, this.transferUtilityOptions).getLastPathSegment());
        }
        TransferObserver transferObserver = new TransferObserver(i, this.dbUtil, str, str2, file, transferListener);
        submitTransferJob("add_transfer", i);
        return transferObserver;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0029  */
    public TransferObserver getTransferById(int i) {
        Throwable th;
        Cursor cursor;
        try {
            cursor = this.dbUtil.queryTransferById(i);
            try {
                if (cursor.moveToNext()) {
                    TransferObserver transferObserver = new TransferObserver(i, this.dbUtil);
                    transferObserver.updateFromDB(cursor);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return transferObserver;
                }
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            if (cursor != null) {
            }
            throw th;
        }
    }

    private int createMultipartUploadRecords(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        long length = file.length();
        double d = (double) length;
        long max = (long) Math.max(Math.ceil(d / 10000.0d), 5242880.0d);
        int ceil = ((int) Math.ceil(d / ((double) max))) + 1;
        ContentValues[] contentValuesArr = new ContentValues[ceil];
        contentValuesArr[0] = this.dbUtil.generateContentValuesForMultiPartUpload(str, str2, file, 0, 0, "", file.length(), 0, objectMetadata, cannedAccessControlList, this.transferUtilityOptions);
        long j = length;
        long j2 = 0;
        int i = 1;
        for (int i2 = 1; i2 < ceil; i2++) {
            long min = Math.min(max, j);
            j -= max;
            contentValuesArr[i2] = this.dbUtil.generateContentValuesForMultiPartUpload(str, str2, file, j2, i, "", min, j <= 0 ? 1 : 0, objectMetadata, cannedAccessControlList, this.transferUtilityOptions);
            j2 += max;
            i++;
        }
        return this.dbUtil.bulkInsertTransferRecords(contentValuesArr);
    }

    public boolean pause(int i) {
        submitTransferJob("pause_transfer", i);
        return true;
    }

    public TransferObserver resume(int i) {
        submitTransferJob("resume_transfer", i);
        return getTransferById(i);
    }

    public boolean cancel(int i) {
        submitTransferJob("cancel_transfer", i);
        return true;
    }

    public boolean deleteTransferRecord(int i) {
        cancel(i);
        return this.dbUtil.deleteTransferRecords(i) > 0;
    }

    private synchronized void submitTransferJob(String str, int i) {
        S3ClientReference.put(Integer.valueOf(i), this.f1189s3);
        TransferRecord transfer = this.updater.getTransfer(i);
        if (transfer == null) {
            transfer = this.dbUtil.getTransferById(i);
            if (transfer == null) {
                Log log = LOGGER;
                log.error("Cannot find transfer with id: " + i);
                return;
            }
            this.updater.addTransfer(transfer);
        } else if ("add_transfer".equals(str)) {
            Log log2 = LOGGER;
            log2.warn("Transfer has already been added: " + i);
            return;
        }
        if ("add_transfer".equals(str) || "resume_transfer".equals(str)) {
            transfer.start(this.f1189s3, this.dbUtil, this.updater, this.connManager);
        } else if ("pause_transfer".equals(str)) {
            transfer.pause(this.f1189s3, this.updater);
        } else if ("cancel_transfer".equals(str)) {
            transfer.cancel(this.f1189s3, this.updater);
        } else {
            Log log3 = LOGGER;
            log3.error("Unknown action: " + str);
        }
    }

    private boolean shouldUploadInMultipart(File file) {
        return file != null && file.length() > 5242880;
    }

    static <X extends AmazonWebServiceRequest> X appendTransferServiceUserAgentString(X x) {
        RequestClientOptions requestClientOptions = x.getRequestClientOptions();
        requestClientOptions.appendUserAgent("TransferService/" + getUserAgentFromConfig() + VersionInfoUtils.getVersion());
        return x;
    }

    static <X extends AmazonWebServiceRequest> X appendMultipartTransferServiceUserAgentString(X x) {
        RequestClientOptions requestClientOptions = x.getRequestClientOptions();
        requestClientOptions.appendUserAgent("TransferService_multipart/" + getUserAgentFromConfig() + VersionInfoUtils.getVersion());
        return x;
    }
}
