package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.DefaultAWSCredentialsProviderChain;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.event.ProgressListenerChain.ProgressEventFilter;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyCallable;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyImpl;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyMonitor;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.DownloadImpl;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.DownloadMonitor;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileDownloadImpl;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransferMonitor;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileUploadImpl;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.S3ProgressListener;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.S3ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferManagerUtils;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferMonitor;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferProgressUpdatingListener;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferStateChangeListener;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadCallable;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadImpl;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadMonitor;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.AmazonS3EncryptionClient;
import com.amazonaws.services.s3.internal.ServiceUtils;
import com.amazonaws.services.s3.internal.ServiceUtils.RetryableS3DownloadTask;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.CopyObjectRequest;
import com.amazonaws.services.s3.model.GetObjectMetadataRequest;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.ListMultipartUploadsRequest;
import com.amazonaws.services.s3.model.ListObjectsRequest;
import com.amazonaws.services.s3.model.MultipartUpload;
import com.amazonaws.services.s3.model.MultipartUploadListing;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectSummary;
import com.amazonaws.services.s3.util.Mimetypes;
import com.amazonaws.util.VersionInfoUtils;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@Deprecated
public class TransferManager {
    private static final String DEFAULT_DELIMITER = "/";
    private static final String USER_AGENT;
    private static final String USER_AGENT_MULTIPART;
    private static final ThreadFactory daemonThreadFactory = new ThreadFactory() {
        final AtomicInteger threadCount = new AtomicInteger(0);

        public Thread newThread(Runnable runnable) {
            int incrementAndGet = this.threadCount.incrementAndGet();
            Thread thread = new Thread(runnable);
            thread.setDaemon(true);
            runnable = new StringBuilder();
            runnable.append("S3TransferManagerTimedThread-");
            runnable.append(incrementAndGet);
            thread.setName(runnable.toString());
            return thread;
        }
    };
    private static final Log log;
    private TransferManagerConfiguration configuration;
    private final AmazonS3 s3;
    private final ExecutorService threadPool;
    private final ScheduledExecutorService timedThreadPool;

    static {
        Class cls = TransferManager.class;
        log = LogFactory.getLog(cls);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(cls.getName());
        stringBuilder.append("/");
        stringBuilder.append(VersionInfoUtils.getVersion());
        USER_AGENT = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(cls.getName());
        stringBuilder.append("_multipart/");
        stringBuilder.append(VersionInfoUtils.getVersion());
        USER_AGENT_MULTIPART = stringBuilder.toString();
    }

    public TransferManager() {
        this(new AmazonS3Client(new DefaultAWSCredentialsProviderChain()));
    }

    public TransferManager(AWSCredentialsProvider aWSCredentialsProvider) {
        this(new AmazonS3Client(aWSCredentialsProvider));
    }

    public TransferManager(AWSCredentials aWSCredentials) {
        this(new AmazonS3Client(aWSCredentials));
    }

    public TransferManager(AmazonS3 amazonS3) {
        this(amazonS3, TransferManagerUtils.createDefaultExecutorService());
    }

    public TransferManager(AmazonS3 amazonS3, ExecutorService executorService) {
        this.timedThreadPool = new ScheduledThreadPoolExecutor(1, daemonThreadFactory);
        this.s3 = amazonS3;
        this.threadPool = executorService;
        this.configuration = new TransferManagerConfiguration();
    }

    public void setConfiguration(TransferManagerConfiguration transferManagerConfiguration) {
        this.configuration = transferManagerConfiguration;
    }

    public TransferManagerConfiguration getConfiguration() {
        return this.configuration;
    }

    public AmazonS3 getAmazonS3Client() {
        return this.s3;
    }

    public Upload upload(String str, String str2, InputStream inputStream, ObjectMetadata objectMetadata) throws AmazonServiceException, AmazonClientException {
        return upload(new PutObjectRequest(str, str2, inputStream, objectMetadata));
    }

    public Upload upload(String str, String str2, File file) throws AmazonServiceException, AmazonClientException {
        return upload(new PutObjectRequest(str, str2, file));
    }

    public Upload upload(PutObjectRequest putObjectRequest) throws AmazonServiceException, AmazonClientException {
        return doUpload(putObjectRequest, null, null, null);
    }

    public Upload upload(PutObjectRequest putObjectRequest, S3ProgressListener s3ProgressListener) throws AmazonServiceException, AmazonClientException {
        return doUpload(putObjectRequest, null, s3ProgressListener, null);
    }

    private Upload doUpload(PutObjectRequest putObjectRequest, TransferStateChangeListener transferStateChangeListener, S3ProgressListener s3ProgressListener, PersistableUpload persistableUpload) throws AmazonServiceException, AmazonClientException {
        TransferManager transferManager = this;
        PutObjectRequest putObjectRequest2 = putObjectRequest;
        appendSingleObjectUserAgent(putObjectRequest);
        String multipartUploadId = persistableUpload != null ? persistableUpload.getMultipartUploadId() : null;
        if (putObjectRequest.getMetadata() == null) {
            putObjectRequest.setMetadata(new ObjectMetadata());
        }
        ObjectMetadata metadata = putObjectRequest.getMetadata();
        File requestFile = TransferManagerUtils.getRequestFile(putObjectRequest);
        if (requestFile != null) {
            metadata.setContentLength(requestFile.length());
            if (metadata.getContentType() == null) {
                metadata.setContentType(Mimetypes.getInstance().getMimetype(requestFile));
            }
        } else if (multipartUploadId != null) {
            throw new IllegalArgumentException("Unable to resume the upload. No file specified.");
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Uploading to ");
        stringBuilder.append(putObjectRequest.getBucketName());
        stringBuilder.append("/");
        stringBuilder.append(putObjectRequest.getKey());
        String stringBuilder2 = stringBuilder.toString();
        TransferProgress transferProgress = new TransferProgress();
        transferProgress.setTotalBytesToTransfer(TransferManagerUtils.getContentLength(putObjectRequest));
        ProgressListenerChain s3ProgressListenerChain = new S3ProgressListenerChain(new TransferProgressUpdatingListener(transferProgress), putObjectRequest.getGeneralProgressListener(), s3ProgressListener);
        putObjectRequest.setGeneralProgressListener(s3ProgressListenerChain);
        TransferStateChangeListener transferStateChangeListener2 = transferStateChangeListener;
        UploadImpl uploadImpl = new UploadImpl(stringBuilder2, transferProgress, s3ProgressListenerChain, transferStateChangeListener);
        TransferMonitor uploadMonitor = new UploadMonitor(this, uploadImpl, transferManager.threadPool, new UploadCallable(this, transferManager.threadPool, uploadImpl, putObjectRequest, s3ProgressListenerChain, multipartUploadId, transferProgress), putObjectRequest, s3ProgressListenerChain);
        uploadMonitor.setTimedThreadPool(transferManager.timedThreadPool);
        uploadImpl.setMonitor(uploadMonitor);
        return uploadImpl;
    }

    public Download download(String str, String str2, File file) {
        return download(new GetObjectRequest(str, str2), file);
    }

    public Download download(GetObjectRequest getObjectRequest, File file) {
        return doDownload(getObjectRequest, file, null, null, false);
    }

    public Download download(GetObjectRequest getObjectRequest, File file, S3ProgressListener s3ProgressListener) {
        return doDownload(getObjectRequest, file, null, s3ProgressListener, false);
    }

    private Download doDownload(GetObjectRequest getObjectRequest, File file, TransferStateChangeListener transferStateChangeListener, S3ProgressListener s3ProgressListener, boolean z) {
        long j;
        GetObjectRequest getObjectRequest2 = getObjectRequest;
        appendSingleObjectUserAgent(getObjectRequest);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Downloading from ");
        stringBuilder.append(getObjectRequest.getBucketName());
        stringBuilder.append("/");
        stringBuilder.append(getObjectRequest.getKey());
        String stringBuilder2 = stringBuilder.toString();
        TransferProgress transferProgress = new TransferProgress();
        ProgressListenerChain s3ProgressListenerChain = new S3ProgressListenerChain(new TransferProgressUpdatingListener(transferProgress), getObjectRequest.getGeneralProgressListener(), s3ProgressListener);
        getObjectRequest2.setGeneralProgressListener(new ProgressListenerChain(new ProgressEventFilter() {
            public ProgressEvent filter(ProgressEvent progressEvent) {
                if (progressEvent.getEventCode() == 4) {
                    progressEvent.setEventCode(0);
                }
                return progressEvent;
            }
        }, s3ProgressListenerChain));
        GetObjectMetadataRequest getObjectMetadataRequest = new GetObjectMetadataRequest(getObjectRequest.getBucketName(), getObjectRequest.getKey());
        if (getObjectRequest.getSSECustomerKey() != null) {
            getObjectMetadataRequest.setSSECustomerKey(getObjectRequest.getSSECustomerKey());
        }
        ObjectMetadata objectMetadata = r6.s3.getObjectMetadata(getObjectMetadataRequest);
        DownloadImpl downloadImpl = new DownloadImpl(stringBuilder2, transferProgress, s3ProgressListenerChain, null, transferStateChangeListener, getObjectRequest, file);
        long contentLength = objectMetadata.getContentLength() - 1;
        if (getObjectRequest.getRange() == null || getObjectRequest.getRange().length != 2) {
            j = 0;
        } else {
            j = getObjectRequest.getRange()[0];
            contentLength = getObjectRequest.getRange()[1];
        }
        long j2 = (contentLength - j) + 1;
        transferProgress.setTotalBytesToTransfer(j2);
        if (z && file.exists()) {
            long length = file.length();
            j += length;
            getObjectRequest2.setRange(j, contentLength);
            transferProgress.updateProgress(Math.min(length, j2));
            j2 = (contentLength - j) + 1;
        }
        if (j2 >= 0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            downloadImpl.setMonitor(new DownloadMonitor(downloadImpl, submitDownloadTask(getObjectRequest, file, z, countDownLatch, downloadImpl)));
            countDownLatch.countDown();
            return downloadImpl;
        }
        throw new IllegalArgumentException("Unable to determine the range for download operation.");
    }

    private Future<?> submitDownloadTask(GetObjectRequest getObjectRequest, File file, boolean z, CountDownLatch countDownLatch, DownloadImpl downloadImpl) {
        final CountDownLatch countDownLatch2 = countDownLatch;
        final DownloadImpl downloadImpl2 = downloadImpl;
        final File file2 = file;
        final GetObjectRequest getObjectRequest2 = getObjectRequest;
        final boolean z2 = z;
        return this.threadPool.submit(new Callable<Object>() {
            public Object call() throws Exception {
                try {
                    countDownLatch2.await();
                    downloadImpl2.setState(TransferState.InProgress);
                    if (ServiceUtils.retryableDownloadS3ObjectToFile(file2, new RetryableS3DownloadTask() {
                        public S3Object getS3ObjectStream() {
                            S3Object object = TransferManager.this.s3.getObject(getObjectRequest2);
                            downloadImpl2.setS3Object(object);
                            return object;
                        }

                        public boolean needIntegrityCheck() {
                            if (!ServiceUtils.skipMd5CheckPerRequest(getObjectRequest2)) {
                                if (!(TransferManager.this.s3 instanceof AmazonS3EncryptionClient)) {
                                    return true;
                                }
                            }
                            return false;
                        }
                    }, z2) == null) {
                        downloadImpl2.setState(TransferState.Canceled);
                        downloadImpl2.setMonitor(new DownloadMonitor(downloadImpl2, null));
                        return downloadImpl2;
                    }
                    downloadImpl2.setState(TransferState.Completed);
                    return Boolean.valueOf(true);
                } catch (Throwable th) {
                    if (downloadImpl2.getState() != TransferState.Canceled) {
                        downloadImpl2.setState(TransferState.Failed);
                    }
                    if (th instanceof Exception) {
                        Exception exception = (Exception) th;
                    } else {
                        Error error = (Error) th;
                    }
                }
            }
        });
    }

    public MultipleFileDownload downloadDirectory(String str, String str2, File file) {
        String str3;
        if (str2 == null) {
            str2 = "";
        }
        String str4 = str2;
        String<S3ObjectSummary> linkedList = new LinkedList();
        Stack stack = new Stack();
        stack.add(str4);
        long j = 0;
        do {
            String str5 = (String) stack.pop();
            ObjectListing objectListing = null;
            do {
                str3 = "/";
                if (objectListing == null) {
                    objectListing = this.s3.listObjects(new ListObjectsRequest().withBucketName(str).withDelimiter(str3).withPrefix(str5));
                } else {
                    objectListing = this.s3.listNextBatchOfObjects(objectListing);
                }
                for (S3ObjectSummary s3ObjectSummary : objectListing.getObjectSummaries()) {
                    StringBuilder stringBuilder;
                    if (!s3ObjectSummary.getKey().equals(str5)) {
                        List commonPrefixes = objectListing.getCommonPrefixes();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(s3ObjectSummary.getKey());
                        stringBuilder.append(str3);
                        if (!commonPrefixes.contains(stringBuilder.toString())) {
                            linkedList.add(s3ObjectSummary);
                            j += s3ObjectSummary.getSize();
                        }
                    }
                    Log log = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Skipping download for object ");
                    stringBuilder.append(s3ObjectSummary.getKey());
                    stringBuilder.append(" since it is also a virtual directory");
                    log.debug(stringBuilder.toString());
                }
                stack.addAll(objectListing.getCommonPrefixes());
            } while (objectListing.isTruncated());
        } while (!stack.isEmpty());
        ProgressListenerChain progressListenerChain = new ProgressListenerChain(new ProgressListener[0]);
        TransferProgress transferProgress = new TransferProgress();
        transferProgress.setTotalBytesToTransfer(j);
        ProgressListener multipleFileTransferProgressUpdatingListener = new MultipleFileTransferProgressUpdatingListener(transferProgress, progressListenerChain);
        List arrayList = new ArrayList();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Downloading from ");
        stringBuilder2.append(str);
        stringBuilder2.append(str3);
        stringBuilder2.append(str4);
        MultipleFileDownload multipleFileDownloadImpl = new MultipleFileDownloadImpl(stringBuilder2.toString(), transferProgress, progressListenerChain, str4, str, arrayList);
        multipleFileDownloadImpl.setMonitor(new MultipleFileTransferMonitor(multipleFileDownloadImpl, arrayList));
        str = new CountDownLatch(1);
        MultipleFileTransferStateChangeListener multipleFileTransferStateChangeListener = new MultipleFileTransferStateChangeListener(str, multipleFileDownloadImpl);
        for (S3ObjectSummary s3ObjectSummary2 : linkedList) {
            File file2 = new File(file, s3ObjectSummary2.getKey());
            File parentFile = file2.getParentFile();
            if (!parentFile.exists()) {
                if (!parentFile.mkdirs()) {
                    str2 = new StringBuilder();
                    str2.append("Couldn't create parent directories for ");
                    str2.append(file2.getAbsolutePath());
                    throw new RuntimeException(str2.toString());
                }
            }
            arrayList.add((DownloadImpl) doDownload(new GetObjectRequest(s3ObjectSummary2.getBucketName(), s3ObjectSummary2.getKey()).withGeneralProgressListener(multipleFileTransferProgressUpdatingListener), file2, multipleFileTransferStateChangeListener, null, false));
        }
        if (arrayList.isEmpty() != null) {
            multipleFileDownloadImpl.setState(TransferState.Completed);
            return multipleFileDownloadImpl;
        }
        str.countDown();
        return multipleFileDownloadImpl;
    }

    public MultipleFileUpload uploadDirectory(String str, String str2, File file, boolean z) {
        return uploadDirectory(str, str2, file, z, null);
    }

    public MultipleFileUpload uploadDirectory(String str, String str2, File file, boolean z, ObjectMetadataProvider objectMetadataProvider) {
        if (file != null && file.exists() && file.isDirectory()) {
            List linkedList = new LinkedList();
            listFiles(file, linkedList, z);
            return uploadFileList(str, str2, file, linkedList, objectMetadataProvider);
        }
        throw new IllegalArgumentException("Must provide a directory to upload");
    }

    public MultipleFileUpload uploadFileList(String str, String str2, File file, List<File> list) {
        return uploadFileList(str, str2, file, list, null);
    }

    public MultipleFileUpload uploadFileList(String str, String str2, File file, List<File> list, ObjectMetadataProvider objectMetadataProvider) {
        String str3 = str2;
        ObjectMetadataProvider objectMetadataProvider2 = objectMetadataProvider;
        TransferManager transferManager;
        if (file != null && file.exists() && file.isDirectory()) {
            ProgressListenerChain progressListenerChain;
            TransferProgress transferProgress;
            ProgressListener multipleFileTransferProgressUpdatingListener;
            Collection linkedList;
            MultipleFileUploadImpl multipleFileUploadImpl;
            CountDownLatch countDownLatch;
            TransferStateChangeListener multipleFileTransferStateChangeListener;
            int length;
            long j;
            String str4;
            String str5;
            ObjectMetadata objectMetadata;
            StringBuilder stringBuilder;
            String str6 = "/";
            if (str3 != null) {
                if (str2.length() != 0) {
                    if (!str3.endsWith(str6)) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str3);
                        stringBuilder2.append(str6);
                        str3 = stringBuilder2.toString();
                    }
                    progressListenerChain = new ProgressListenerChain(new ProgressListener[0]);
                    transferProgress = new TransferProgress();
                    multipleFileTransferProgressUpdatingListener = new MultipleFileTransferProgressUpdatingListener(transferProgress, progressListenerChain);
                    linkedList = new LinkedList();
                    multipleFileUploadImpl = new MultipleFileUploadImpl("Uploading etc", transferProgress, progressListenerChain, str3, str, linkedList);
                    multipleFileUploadImpl.setMonitor(new MultipleFileTransferMonitor(multipleFileUploadImpl, linkedList));
                    countDownLatch = new CountDownLatch(1);
                    multipleFileTransferStateChangeListener = new MultipleFileTransferStateChangeListener(countDownLatch, multipleFileUploadImpl);
                    if (list != null) {
                        if (list.isEmpty()) {
                            length = file.getAbsolutePath().length();
                            if (!file.getAbsolutePath().endsWith(File.separator)) {
                                length++;
                            }
                            j = 0;
                            for (File file2 : list) {
                                if (file2.isFile()) {
                                    transferManager = this;
                                    str4 = str;
                                    str5 = str6;
                                } else {
                                    j += file2.length();
                                    str4 = file2.getAbsolutePath().substring(length).replaceAll("\\\\", str6);
                                    objectMetadata = new ObjectMetadata();
                                    if (objectMetadataProvider2 != null) {
                                        objectMetadataProvider2.provideObjectMetadata(file2, objectMetadata);
                                    }
                                    str5 = str6;
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(str3);
                                    stringBuilder.append(str4);
                                    linkedList.add((UploadImpl) doUpload(new PutObjectRequest(str, stringBuilder.toString(), file2).withMetadata(objectMetadata).withGeneralProgressListener(multipleFileTransferProgressUpdatingListener), multipleFileTransferStateChangeListener, null, null));
                                }
                                objectMetadataProvider2 = objectMetadataProvider;
                                str6 = str5;
                            }
                            transferManager = this;
                            transferProgress.setTotalBytesToTransfer(j);
                            countDownLatch.countDown();
                            return multipleFileUploadImpl;
                        }
                    }
                    transferManager = this;
                    multipleFileUploadImpl.setState(TransferState.Completed);
                    countDownLatch.countDown();
                    return multipleFileUploadImpl;
                }
            }
            str3 = "";
            progressListenerChain = new ProgressListenerChain(new ProgressListener[0]);
            transferProgress = new TransferProgress();
            multipleFileTransferProgressUpdatingListener = new MultipleFileTransferProgressUpdatingListener(transferProgress, progressListenerChain);
            linkedList = new LinkedList();
            multipleFileUploadImpl = new MultipleFileUploadImpl("Uploading etc", transferProgress, progressListenerChain, str3, str, linkedList);
            multipleFileUploadImpl.setMonitor(new MultipleFileTransferMonitor(multipleFileUploadImpl, linkedList));
            countDownLatch = new CountDownLatch(1);
            multipleFileTransferStateChangeListener = new MultipleFileTransferStateChangeListener(countDownLatch, multipleFileUploadImpl);
            if (list != null) {
                if (list.isEmpty()) {
                    length = file.getAbsolutePath().length();
                    if (file.getAbsolutePath().endsWith(File.separator)) {
                        length++;
                    }
                    j = 0;
                    for (File file22 : list) {
                        if (file22.isFile()) {
                            transferManager = this;
                            str4 = str;
                            str5 = str6;
                        } else {
                            j += file22.length();
                            str4 = file22.getAbsolutePath().substring(length).replaceAll("\\\\", str6);
                            objectMetadata = new ObjectMetadata();
                            if (objectMetadataProvider2 != null) {
                                objectMetadataProvider2.provideObjectMetadata(file22, objectMetadata);
                            }
                            str5 = str6;
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str3);
                            stringBuilder.append(str4);
                            linkedList.add((UploadImpl) doUpload(new PutObjectRequest(str, stringBuilder.toString(), file22).withMetadata(objectMetadata).withGeneralProgressListener(multipleFileTransferProgressUpdatingListener), multipleFileTransferStateChangeListener, null, null));
                        }
                        objectMetadataProvider2 = objectMetadataProvider;
                        str6 = str5;
                    }
                    transferManager = this;
                    transferProgress.setTotalBytesToTransfer(j);
                    countDownLatch.countDown();
                    return multipleFileUploadImpl;
                }
            }
            transferManager = this;
            multipleFileUploadImpl.setState(TransferState.Completed);
            countDownLatch.countDown();
            return multipleFileUploadImpl;
        }
        transferManager = this;
        throw new IllegalArgumentException("Must provide a common base directory for uploaded files");
    }

    private void listFiles(File file, List<File> list, boolean z) {
        file = file.listFiles();
        if (file != null) {
            for (File file2 : file) {
                if (!file2.isDirectory()) {
                    list.add(file2);
                } else if (z) {
                    listFiles(file2, list, z);
                }
            }
        }
    }

    public void abortMultipartUploads(String str, Date date) throws AmazonServiceException, AmazonClientException {
        MultipartUploadListing listMultipartUploads = this.s3.listMultipartUploads((ListMultipartUploadsRequest) appendSingleObjectUserAgent(new ListMultipartUploadsRequest(str)));
        do {
            for (MultipartUpload multipartUpload : listMultipartUploads.getMultipartUploads()) {
                if (multipartUpload.getInitiated().compareTo(date) < 0) {
                    this.s3.abortMultipartUpload((AbortMultipartUploadRequest) appendSingleObjectUserAgent(new AbortMultipartUploadRequest(str, multipartUpload.getKey(), multipartUpload.getUploadId())));
                }
            }
            listMultipartUploads = this.s3.listMultipartUploads((ListMultipartUploadsRequest) appendSingleObjectUserAgent(new ListMultipartUploadsRequest(str).withUploadIdMarker(listMultipartUploads.getNextUploadIdMarker()).withKeyMarker(listMultipartUploads.getNextKeyMarker())));
        } while (listMultipartUploads.isTruncated());
    }

    public void shutdownNow() {
        shutdownNow(true);
    }

    public void shutdownNow(boolean z) {
        this.threadPool.shutdownNow();
        this.timedThreadPool.shutdownNow();
        if (z) {
            z = this.s3;
            if (z instanceof AmazonS3Client) {
                ((AmazonS3Client) z).shutdown();
            }
        }
    }

    private void shutdown() {
        this.threadPool.shutdown();
        this.timedThreadPool.shutdown();
    }

    public static <X extends AmazonWebServiceRequest> X appendSingleObjectUserAgent(X x) {
        x.getRequestClientOptions().appendUserAgent(USER_AGENT);
        return x;
    }

    public static <X extends AmazonWebServiceRequest> X appendMultipartUserAgent(X x) {
        x.getRequestClientOptions().appendUserAgent(USER_AGENT_MULTIPART);
        return x;
    }

    public Copy copy(String str, String str2, String str3, String str4) throws AmazonServiceException, AmazonClientException {
        return copy(new CopyObjectRequest(str, str2, str3, str4));
    }

    public Copy copy(CopyObjectRequest copyObjectRequest) {
        return copy(copyObjectRequest, null);
    }

    public Copy copy(CopyObjectRequest copyObjectRequest, TransferStateChangeListener transferStateChangeListener) throws AmazonServiceException, AmazonClientException {
        appendSingleObjectUserAgent(copyObjectRequest);
        assertParameterNotNull(copyObjectRequest.getSourceBucketName(), "The source bucket name must be specified when a copy request is initiated.");
        assertParameterNotNull(copyObjectRequest.getSourceKey(), "The source object key must be specified when a copy request is initiated.");
        assertParameterNotNull(copyObjectRequest.getDestinationBucketName(), "The destination bucket name must be specified when a copy request is initiated.");
        assertParameterNotNull(copyObjectRequest.getDestinationKey(), "The destination object key must be specified when a copy request is initiated.");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Copying object from ");
        stringBuilder.append(copyObjectRequest.getSourceBucketName());
        String str = "/";
        stringBuilder.append(str);
        stringBuilder.append(copyObjectRequest.getSourceKey());
        stringBuilder.append(" to ");
        stringBuilder.append(copyObjectRequest.getDestinationBucketName());
        stringBuilder.append(str);
        stringBuilder.append(copyObjectRequest.getDestinationKey());
        String stringBuilder2 = stringBuilder.toString();
        ObjectMetadata objectMetadata = this.s3.getObjectMetadata(new GetObjectMetadataRequest(copyObjectRequest.getSourceBucketName(), copyObjectRequest.getSourceKey()).withSSECustomerKey(copyObjectRequest.getSourceSSECustomerKey()));
        TransferProgress transferProgress = new TransferProgress();
        transferProgress.setTotalBytesToTransfer(objectMetadata.getContentLength());
        ProgressListenerChain progressListenerChain = new ProgressListenerChain(new TransferProgressUpdatingListener(transferProgress));
        CopyImpl copyImpl = new CopyImpl(stringBuilder2, transferProgress, progressListenerChain, transferStateChangeListener);
        ProgressListenerChain progressListenerChain2 = progressListenerChain;
        CopyImpl copyImpl2 = copyImpl;
        TransferMonitor copyMonitor = new CopyMonitor(this, copyImpl2, this.threadPool, new CopyCallable(this, this.threadPool, copyImpl, copyObjectRequest, objectMetadata, progressListenerChain2), copyObjectRequest, progressListenerChain2);
        copyMonitor.setTimedThreadPool(this.timedThreadPool);
        copyImpl.setMonitor(copyMonitor);
        return copyImpl;
    }

    public Upload resumeUpload(PersistableUpload persistableUpload) {
        assertParameterNotNull(persistableUpload, "PauseUpload is mandatory to resume a upload.");
        this.configuration.setMinimumUploadPartSize(persistableUpload.getPartSize());
        this.configuration.setMultipartUploadThreshold(persistableUpload.getMutlipartUploadThreshold());
        return doUpload(new PutObjectRequest(persistableUpload.getBucketName(), persistableUpload.getKey(), new File(persistableUpload.getFile())), null, null, persistableUpload);
    }

    public Download resumeDownload(PersistableDownload persistableDownload) {
        assertParameterNotNull(persistableDownload, "PausedDownload is mandatory to resume a download.");
        GetObjectRequest getObjectRequest = new GetObjectRequest(persistableDownload.getBucketName(), persistableDownload.getKey(), persistableDownload.getVersionId());
        if (persistableDownload.getRange() != null && persistableDownload.getRange().length == 2) {
            long[] range = persistableDownload.getRange();
            getObjectRequest.setRange(range[0], range[1]);
        }
        getObjectRequest.setRequesterPays(persistableDownload.isRequesterPays());
        getObjectRequest.setResponseHeaders(persistableDownload.getResponseHeaders());
        return doDownload(getObjectRequest, new File(persistableDownload.getFile()), null, null, true);
    }

    private void assertParameterNotNull(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    protected void finalize() throws Throwable {
        shutdown();
    }
}
