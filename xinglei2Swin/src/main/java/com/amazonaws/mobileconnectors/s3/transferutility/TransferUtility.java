package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.RequestClientOptions;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.regions.Region;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.S3ClientOptions;
import com.amazonaws.services.s3.internal.Constants;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.util.VersionInfoUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class TransferUtility {
    private static final Object LOCK = new Object();
    private static final Log LOGGER = LogFactory.getLog(TransferUtility.class);
    static final int MINIMUM_UPLOAD_PART_SIZE = 5242880;
    private static final String TRANSFER_ADD = "add_transfer";
    private static final String TRANSFER_CANCEL = "cancel_transfer";
    private static final String TRANSFER_PAUSE = "pause_transfer";
    private static final String TRANSFER_RESUME = "resume_transfer";
    private static String userAgentFromConfig = "";
    final ConnectivityManager connManager;
    private TransferDBUtil dbUtil;
    private final String defaultBucket;
    private final AmazonS3 s3;
    private final TransferUtilityOptions transferUtilityOptions;
    private TransferStatusUpdater updater;

    public static class Builder {
        private Context appContext;
        private AWSConfiguration awsConfig;
        private String defaultBucket;
        private AmazonS3 s3;
        private TransferUtilityOptions transferUtilityOptions;

        protected Builder() {
        }

        public Builder s3Client(AmazonS3 amazonS3) {
            this.s3 = amazonS3;
            return this;
        }

        public Builder context(Context context) {
            this.appContext = context.getApplicationContext();
            return this;
        }

        public Builder defaultBucket(String str) {
            this.defaultBucket = str;
            return this;
        }

        public Builder awsConfiguration(AWSConfiguration aWSConfiguration) {
            this.awsConfig = aWSConfiguration;
            return this;
        }

        public Builder transferUtilityOptions(TransferUtilityOptions transferUtilityOptions) {
            this.transferUtilityOptions = transferUtilityOptions;
            return this;
        }

        public TransferUtility build() {
            String str = Constants.LOCAL_TESTING_FLAG_NAME;
            if (this.s3 == null) {
                throw new IllegalArgumentException("AmazonS3 client is required please set using .s3Client(yourClient)");
            } else if (this.appContext != null) {
                AWSConfiguration aWSConfiguration = this.awsConfig;
                if (aWSConfiguration != null) {
                    try {
                        JSONObject optJsonObject = aWSConfiguration.optJsonObject("S3TransferUtility");
                        this.s3.setRegion(Region.getRegion(optJsonObject.getString("Region")));
                        this.defaultBucket = optJsonObject.getString("Bucket");
                        if (optJsonObject.has(str) ? optJsonObject.getBoolean(str) : false) {
                            this.s3.setEndpoint(Constants.LOCAL_TESTING_ENDPOINT);
                            this.s3.setS3ClientOptions(S3ClientOptions.builder().setPathStyleAccess(true).skipContentMd5Check(true).build());
                        }
                        TransferUtility.setUserAgentFromConfig(this.awsConfig.getUserAgent());
                    } catch (Throwable e) {
                        throw new IllegalArgumentException("Failed to read S3TransferUtility please check your setup or awsconfiguration.json file", e);
                    }
                }
                if (this.transferUtilityOptions == null) {
                    this.transferUtilityOptions = new TransferUtilityOptions();
                }
                return new TransferUtility(this.s3, this.appContext, this.defaultBucket, this.transferUtilityOptions);
            } else {
                throw new IllegalArgumentException("Context is required please set using .context(applicationContext)");
            }
        }
    }

    private static void setUserAgentFromConfig(String str) {
        synchronized (LOCK) {
            userAgentFromConfig = str;
        }
    }

    private static String getUserAgentFromConfig() {
        synchronized (LOCK) {
            String stringBuilder;
            if (userAgentFromConfig != null) {
                if (!userAgentFromConfig.trim().isEmpty()) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(userAgentFromConfig.trim());
                    stringBuilder2.append("/");
                    stringBuilder = stringBuilder2.toString();
                    return stringBuilder;
                }
            }
            stringBuilder = "";
            return stringBuilder;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private TransferUtility(AmazonS3 amazonS3, Context context, String str, TransferUtilityOptions transferUtilityOptions) {
        this.s3 = amazonS3;
        this.defaultBucket = str;
        this.transferUtilityOptions = transferUtilityOptions;
        this.dbUtil = new TransferDBUtil(context.getApplicationContext());
        this.updater = TransferStatusUpdater.getInstance(context.getApplicationContext());
        TransferThreadPool.init(this.transferUtilityOptions.getTransferThreadPoolSize());
        this.connManager = (ConnectivityManager) context.getSystemService("connectivity");
    }

    @Deprecated
    public TransferUtility(AmazonS3 amazonS3, Context context) {
        this.s3 = amazonS3;
        this.defaultBucket = null;
        this.transferUtilityOptions = new TransferUtilityOptions();
        this.dbUtil = new TransferDBUtil(context.getApplicationContext());
        this.updater = TransferStatusUpdater.getInstance(context.getApplicationContext());
        TransferThreadPool.init(this.transferUtilityOptions.getTransferThreadPoolSize());
        this.connManager = (ConnectivityManager) context.getSystemService("connectivity");
    }

    private String getDefaultBucketOrThrow() {
        String str = this.defaultBucket;
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("TransferUtility has not been configured with a default bucket. Please use the corresponding method that specifies bucket name or configure the default bucket name in construction of the object. See TransferUtility.builder().defaultBucket() or TransferUtility.builder().awsConfiguration()");
    }

    public TransferObserver download(String str, String str2, File file) {
        return download(str, str2, file, null);
    }

    public TransferObserver download(String str, File file) {
        return download(getDefaultBucketOrThrow(), str, file, null);
    }

    public TransferObserver download(String str, String str2, File file, TransferListener transferListener) {
        if (file == null || file.isDirectory()) {
            str2 = new StringBuilder();
            str2.append("Invalid file: ");
            str2.append(file);
            throw new IllegalArgumentException(str2.toString());
        }
        int parseInt = Integer.parseInt(this.dbUtil.insertSingleTransferRecord(TransferType.DOWNLOAD, str, str2, file, this.transferUtilityOptions).getLastPathSegment());
        if (file.isFile()) {
            Log log = LOGGER;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Overwrite existing file: ");
            stringBuilder.append(file);
            log.warn(stringBuilder.toString());
            file.delete();
        }
        TransferObserver transferObserver = new TransferObserver(parseInt, this.dbUtil, str, str2, file, transferListener);
        submitTransferJob(TRANSFER_ADD, parseInt);
        return transferObserver;
    }

    public TransferObserver download(String str, File file, TransferListener transferListener) {
        return download(getDefaultBucketOrThrow(), str, file, transferListener);
    }

    public TransferObserver upload(String str, String str2, File file) {
        return upload(str, str2, file, new ObjectMetadata());
    }

    public TransferObserver upload(String str, File file) {
        return upload(getDefaultBucketOrThrow(), str, file, new ObjectMetadata());
    }

    public TransferObserver upload(String str, String str2, File file, CannedAccessControlList cannedAccessControlList) {
        return upload(str, str2, file, new ObjectMetadata(), cannedAccessControlList);
    }

    public TransferObserver upload(String str, File file, CannedAccessControlList cannedAccessControlList) {
        return upload(getDefaultBucketOrThrow(), str, file, new ObjectMetadata(), cannedAccessControlList);
    }

    public TransferObserver upload(String str, String str2, File file, ObjectMetadata objectMetadata) {
        return upload(str, str2, file, objectMetadata, null);
    }

    public TransferObserver upload(String str, File file, ObjectMetadata objectMetadata) {
        return upload(getDefaultBucketOrThrow(), str, file, objectMetadata, null);
    }

    public TransferObserver upload(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        return upload(str, str2, file, objectMetadata, cannedAccessControlList, null);
    }

    public TransferObserver upload(String str, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        return upload(getDefaultBucketOrThrow(), str, file, objectMetadata, cannedAccessControlList, null);
    }

    public TransferObserver upload(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferListener transferListener) {
        if (file == null || file.isDirectory() || !file.exists()) {
            str2 = new StringBuilder();
            str2.append("Invalid file: ");
            str2.append(file);
            throw new IllegalArgumentException(str2.toString());
        }
        if (shouldUploadInMultipart(file)) {
            objectMetadata = createMultipartUploadRecords(str, str2, file, objectMetadata, cannedAccessControlList);
        } else {
            objectMetadata = Integer.parseInt(this.dbUtil.insertSingleTransferRecord(TransferType.UPLOAD, str, str2, file, objectMetadata, cannedAccessControlList, this.transferUtilityOptions).getLastPathSegment());
        }
        CannedAccessControlList transferObserver = new TransferObserver(objectMetadata, this.dbUtil, str, str2, file, transferListener);
        submitTransferJob(TRANSFER_ADD, objectMetadata);
        return transferObserver;
    }

    public TransferObserver upload(String str, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferListener transferListener) {
        return upload(getDefaultBucketOrThrow(), str, file, objectMetadata, cannedAccessControlList, transferListener);
    }

    public TransferObserver getTransferById(int i) {
        Cursor queryTransferById;
        try {
            queryTransferById = this.dbUtil.queryTransferById(i);
            try {
                if (queryTransferById.moveToNext()) {
                    TransferObserver transferObserver = new TransferObserver(i, this.dbUtil);
                    transferObserver.updateFromDB(queryTransferById);
                    if (queryTransferById != null) {
                        queryTransferById.close();
                    }
                    return transferObserver;
                }
                if (queryTransferById != null) {
                    queryTransferById.close();
                }
                return null;
            } catch (Throwable th) {
                i = th;
                if (queryTransferById != null) {
                    queryTransferById.close();
                }
                throw i;
            }
        } catch (Throwable th2) {
            i = th2;
            queryTransferById = null;
            if (queryTransferById != null) {
                queryTransferById.close();
            }
            throw i;
        }
    }

    public List<TransferObserver> getTransfersWithType(TransferType transferType) {
        List<TransferObserver> arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.dbUtil.queryAllTransfersWithType(transferType);
            while (cursor.moveToNext() != null) {
                TransferObserver transferObserver = new TransferObserver(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_ID)), this.dbUtil);
                transferObserver.updateFromDB(cursor);
                arrayList.add(transferObserver);
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public List<TransferObserver> getTransfersWithTypeAndState(TransferType transferType, TransferState transferState) {
        return getTransfersWithTypeAndStates(transferType, new TransferState[]{transferState});
    }

    public List<TransferObserver> getTransfersWithTypeAndStates(TransferType transferType, TransferState[] transferStateArr) {
        List<TransferObserver> arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.dbUtil.queryTransfersWithTypeAndStates(transferType, transferStateArr);
            while (cursor.moveToNext() != null) {
                if (cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_PART_NUM)) == null) {
                    transferStateArr = new TransferObserver(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_ID)), this.dbUtil);
                    transferStateArr.updateFromDB(cursor);
                    arrayList.add(transferStateArr);
                }
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    private List<Integer> getTransferIdsWithTypeAndStates(TransferType transferType, TransferState[] transferStateArr) {
        List<Integer> arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.dbUtil.queryTransfersWithTypeAndStates(transferType, transferStateArr);
            while (cursor.moveToNext() != null) {
                if (cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_PART_NUM)) == null) {
                    arrayList.add(Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_ID))));
                }
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    private int createMultipartUploadRecords(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        long length = file.length();
        double d = (double) length;
        Double.isNaN(d);
        long max = (long) Math.max(Math.ceil(d / 10000.0d), 5242880.0d);
        double d2 = (double) max;
        Double.isNaN(d);
        Double.isNaN(d2);
        int ceil = ((int) Math.ceil(d / d2)) + 1;
        ContentValues[] contentValuesArr = new ContentValues[ceil];
        contentValuesArr[0] = this.dbUtil.generateContentValuesForMultiPartUpload(str, str2, file, 0, 0, "", file.length(), 0, objectMetadata, cannedAccessControlList, this.transferUtilityOptions);
        long j = length;
        long j2 = 0;
        int i = 1;
        for (int i2 = 1; i2 < ceil; i2++) {
            long min = Math.min(max, j);
            j -= max;
            contentValuesArr[i2] = r0.dbUtil.generateContentValuesForMultiPartUpload(str, str2, file, j2, i, "", min, j <= 0 ? 1 : 0, objectMetadata, cannedAccessControlList, r0.transferUtilityOptions);
            j2 += max;
            i++;
        }
        return r0.dbUtil.bulkInsertTransferRecords(contentValuesArr);
    }

    public boolean pause(int i) {
        submitTransferJob(TRANSFER_PAUSE, i);
        return true;
    }

    public void pauseAllWithType(TransferType transferType) {
        Cursor cursor = null;
        try {
            cursor = this.dbUtil.queryAllTransfersWithType(transferType);
            while (cursor.moveToNext() != null) {
                pause(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_ID)));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public TransferObserver resume(int i) {
        submitTransferJob(TRANSFER_RESUME, i);
        return getTransferById(i);
    }

    public List<TransferObserver> resumeAllWithType(TransferType transferType) {
        List<TransferObserver> arrayList = new ArrayList();
        for (Integer intValue : getTransferIdsWithTypeAndStates(transferType, new TransferState[]{TransferState.PAUSED, TransferState.FAILED, TransferState.CANCELED})) {
            arrayList.add(resume(intValue.intValue()));
        }
        return arrayList;
    }

    public boolean cancel(int i) {
        submitTransferJob(TRANSFER_CANCEL, i);
        return true;
    }

    public void cancelAllWithType(TransferType transferType) {
        Cursor cursor = null;
        try {
            cursor = this.dbUtil.queryAllTransfersWithType(transferType);
            while (cursor.moveToNext() != null) {
                cancel(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_ID)));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public boolean deleteTransferRecord(int i) {
        cancel(i);
        return this.dbUtil.deleteTransferRecords(i) > 0;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void submitTransferJob(java.lang.String r4, int r5) {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = java.lang.Integer.valueOf(r5);	 Catch:{ all -> 0x00ad }
        r1 = r3.s3;	 Catch:{ all -> 0x00ad }
        com.amazonaws.mobileconnectors.s3.transferutility.S3ClientReference.put(r0, r1);	 Catch:{ all -> 0x00ad }
        r0 = r3.updater;	 Catch:{ all -> 0x00ad }
        r0 = r0.getTransfer(r5);	 Catch:{ all -> 0x00ad }
        if (r0 != 0) goto L_0x0038;
    L_0x0012:
        r0 = r3.dbUtil;	 Catch:{ all -> 0x00ad }
        r0 = r0.getTransferById(r5);	 Catch:{ all -> 0x00ad }
        if (r0 != 0) goto L_0x0032;
    L_0x001a:
        r4 = LOGGER;	 Catch:{ all -> 0x00ad }
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00ad }
        r0.<init>();	 Catch:{ all -> 0x00ad }
        r1 = "Cannot find transfer with id: ";
        r0.append(r1);	 Catch:{ all -> 0x00ad }
        r0.append(r5);	 Catch:{ all -> 0x00ad }
        r5 = r0.toString();	 Catch:{ all -> 0x00ad }
        r4.error(r5);	 Catch:{ all -> 0x00ad }
        monitor-exit(r3);
        return;
    L_0x0032:
        r5 = r3.updater;	 Catch:{ all -> 0x00ad }
        r5.addTransfer(r0);	 Catch:{ all -> 0x00ad }
        goto L_0x0058;
    L_0x0038:
        r1 = "add_transfer";
        r1 = r1.equals(r4);	 Catch:{ all -> 0x00ad }
        if (r1 == 0) goto L_0x0058;
    L_0x0040:
        r4 = LOGGER;	 Catch:{ all -> 0x00ad }
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00ad }
        r0.<init>();	 Catch:{ all -> 0x00ad }
        r1 = "Transfer has already been added: ";
        r0.append(r1);	 Catch:{ all -> 0x00ad }
        r0.append(r5);	 Catch:{ all -> 0x00ad }
        r5 = r0.toString();	 Catch:{ all -> 0x00ad }
        r4.warn(r5);	 Catch:{ all -> 0x00ad }
        monitor-exit(r3);
        return;
    L_0x0058:
        r5 = "add_transfer";
        r5 = r5.equals(r4);	 Catch:{ all -> 0x00ad }
        if (r5 != 0) goto L_0x00a0;
    L_0x0060:
        r5 = "resume_transfer";
        r5 = r5.equals(r4);	 Catch:{ all -> 0x00ad }
        if (r5 == 0) goto L_0x0069;
    L_0x0068:
        goto L_0x00a0;
    L_0x0069:
        r5 = "pause_transfer";
        r5 = r5.equals(r4);	 Catch:{ all -> 0x00ad }
        if (r5 == 0) goto L_0x0079;
    L_0x0071:
        r4 = r3.s3;	 Catch:{ all -> 0x00ad }
        r5 = r3.updater;	 Catch:{ all -> 0x00ad }
        r0.pause(r4, r5);	 Catch:{ all -> 0x00ad }
        goto L_0x00ab;
    L_0x0079:
        r5 = "cancel_transfer";
        r5 = r5.equals(r4);	 Catch:{ all -> 0x00ad }
        if (r5 == 0) goto L_0x0089;
    L_0x0081:
        r4 = r3.s3;	 Catch:{ all -> 0x00ad }
        r5 = r3.updater;	 Catch:{ all -> 0x00ad }
        r0.cancel(r4, r5);	 Catch:{ all -> 0x00ad }
        goto L_0x00ab;
    L_0x0089:
        r5 = LOGGER;	 Catch:{ all -> 0x00ad }
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00ad }
        r0.<init>();	 Catch:{ all -> 0x00ad }
        r1 = "Unknown action: ";
        r0.append(r1);	 Catch:{ all -> 0x00ad }
        r0.append(r4);	 Catch:{ all -> 0x00ad }
        r4 = r0.toString();	 Catch:{ all -> 0x00ad }
        r5.error(r4);	 Catch:{ all -> 0x00ad }
        goto L_0x00ab;
    L_0x00a0:
        r4 = r3.s3;	 Catch:{ all -> 0x00ad }
        r5 = r3.dbUtil;	 Catch:{ all -> 0x00ad }
        r1 = r3.updater;	 Catch:{ all -> 0x00ad }
        r2 = r3.connManager;	 Catch:{ all -> 0x00ad }
        r0.start(r4, r5, r1, r2);	 Catch:{ all -> 0x00ad }
    L_0x00ab:
        monitor-exit(r3);
        return;
    L_0x00ad:
        r4 = move-exception;
        monitor-exit(r3);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility.submitTransferJob(java.lang.String, int):void");
    }

    private boolean shouldUploadInMultipart(File file) {
        return (file == null || file.length() <= 5242880) ? null : true;
    }

    static <X extends AmazonWebServiceRequest> X appendTransferServiceUserAgentString(X x) {
        RequestClientOptions requestClientOptions = x.getRequestClientOptions();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TransferService/");
        stringBuilder.append(getUserAgentFromConfig());
        stringBuilder.append(VersionInfoUtils.getVersion());
        requestClientOptions.appendUserAgent(stringBuilder.toString());
        return x;
    }

    static <X extends AmazonWebServiceRequest> X appendMultipartTransferServiceUserAgentString(X x) {
        RequestClientOptions requestClientOptions = x.getRequestClientOptions();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TransferService_multipart/");
        stringBuilder.append(getUserAgentFromConfig());
        stringBuilder.append(VersionInfoUtils.getVersion());
        requestClientOptions.appendUserAgent(stringBuilder.toString());
        return x;
    }

    TransferDBUtil getDbUtil() {
        return this.dbUtil;
    }
}
