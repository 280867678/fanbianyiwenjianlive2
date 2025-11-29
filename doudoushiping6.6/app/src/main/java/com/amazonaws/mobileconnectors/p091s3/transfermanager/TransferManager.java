package com.amazonaws.mobileconnectors.p091s3.transfermanager;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.DefaultAWSCredentialsProviderChain;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.CopyCallable;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.CopyImpl;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.CopyMonitor;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.DownloadImpl;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.DownloadMonitor;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.MultipleFileDownloadImpl;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.MultipleFileTransferMonitor;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.MultipleFileUploadImpl;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.S3ProgressListener;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.S3ProgressListenerChain;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferManagerUtils;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferProgressUpdatingListener;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferStateChangeListener;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.UploadCallable;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.UploadImpl;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.UploadMonitor;
import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.AmazonS3Client;
import com.amazonaws.services.p092s3.AmazonS3EncryptionClient;
import com.amazonaws.services.p092s3.internal.ServiceUtils;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CopyObjectRequest;
import com.amazonaws.services.p092s3.model.GetObjectMetadataRequest;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.ListMultipartUploadsRequest;
import com.amazonaws.services.p092s3.model.ListObjectsRequest;
import com.amazonaws.services.p092s3.model.MultipartUpload;
import com.amazonaws.services.p092s3.model.MultipartUploadListing;
import com.amazonaws.services.p092s3.model.ObjectListing;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.S3ObjectSummary;
import com.amazonaws.services.p092s3.util.Mimetypes;
import com.amazonaws.util.VersionInfoUtils;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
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
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager */
/* loaded from: classes2.dex */
public class TransferManager {

    /* renamed from: h */
    private static final String f7387h = "/";

    /* renamed from: a */
    private final AmazonS3 f7389a;

    /* renamed from: b */
    private TransferManagerConfiguration f7390b;

    /* renamed from: c */
    private final ExecutorService f7391c;

    /* renamed from: d */
    private final ScheduledExecutorService f7392d;

    /* renamed from: e */
    private static final Log f7384e = LogFactory.m65837a(TransferManager.class);

    /* renamed from: f */
    private static final String f7385f = TransferManager.class.getName() + "/" + VersionInfoUtils.m61844a();

    /* renamed from: g */
    private static final String f7386g = TransferManager.class.getName() + "_multipart/" + VersionInfoUtils.m61844a();

    /* renamed from: i */
    private static final ThreadFactory f7388i = new ThreadFactory() { // from class: com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager.3

        /* renamed from: a */
        final AtomicInteger f7401a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            int incrementAndGet = this.f7401a.incrementAndGet();
            Thread thread = new Thread(runnable);
            thread.setDaemon(true);
            thread.setName("S3TransferManagerTimedThread-" + incrementAndGet);
            return thread;
        }
    };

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
        this(amazonS3, TransferManagerUtils.m64846a());
    }

    public TransferManager(AmazonS3 amazonS3, ExecutorService executorService) {
        this.f7392d = new ScheduledThreadPoolExecutor(1, f7388i);
        this.f7389a = amazonS3;
        this.f7391c = executorService;
        this.f7390b = new TransferManagerConfiguration();
    }

    /* renamed from: a */
    public void m64957a(TransferManagerConfiguration transferManagerConfiguration) {
        this.f7390b = transferManagerConfiguration;
    }

    /* renamed from: a */
    public TransferManagerConfiguration m64962a() {
        return this.f7390b;
    }

    /* renamed from: b */
    public AmazonS3 m64936b() {
        return this.f7389a;
    }

    /* renamed from: a */
    public Upload m64940a(String str, String str2, InputStream inputStream, ObjectMetadata objectMetadata) throws AmazonServiceException, AmazonClientException {
        return m64950a(new PutObjectRequest(str, str2, inputStream, objectMetadata));
    }

    /* renamed from: a */
    public Upload m64945a(String str, String str2, File file) throws AmazonServiceException, AmazonClientException {
        return m64950a(new PutObjectRequest(str, str2, file));
    }

    /* renamed from: a */
    public Upload m64950a(PutObjectRequest putObjectRequest) throws AmazonServiceException, AmazonClientException {
        return m64948a(putObjectRequest, (TransferStateChangeListener) null, (S3ProgressListener) null, (PersistableUpload) null);
    }

    /* renamed from: a */
    public Upload m64949a(PutObjectRequest putObjectRequest, S3ProgressListener s3ProgressListener) throws AmazonServiceException, AmazonClientException {
        return m64948a(putObjectRequest, (TransferStateChangeListener) null, s3ProgressListener, (PersistableUpload) null);
    }

    /* renamed from: a */
    private Upload m64948a(PutObjectRequest putObjectRequest, TransferStateChangeListener transferStateChangeListener, S3ProgressListener s3ProgressListener, PersistableUpload persistableUpload) throws AmazonServiceException, AmazonClientException {
        m64961a(putObjectRequest);
        String c = persistableUpload != null ? persistableUpload.m64968c() : null;
        if (putObjectRequest.getMetadata() == null) {
            putObjectRequest.setMetadata(new ObjectMetadata());
        }
        ObjectMetadata metadata = putObjectRequest.getMetadata();
        File b = TransferManagerUtils.m64840b(putObjectRequest);
        if (b != null) {
            metadata.setContentLength(b.length());
            if (metadata.getContentType() == null) {
                metadata.setContentType(Mimetypes.m62157a().m62156a(b));
            }
        } else if (c != null) {
            throw new IllegalArgumentException("Unable to resume the upload. No file specified.");
        }
        TransferProgress transferProgress = new TransferProgress();
        transferProgress.m64918b(TransferManagerUtils.m64843a(putObjectRequest));
        S3ProgressListenerChain s3ProgressListenerChain = new S3ProgressListenerChain(new TransferProgressUpdatingListener(transferProgress), putObjectRequest.getGeneralProgressListener(), s3ProgressListener);
        putObjectRequest.setGeneralProgressListener(s3ProgressListenerChain);
        UploadImpl uploadImpl = new UploadImpl("Uploading to " + putObjectRequest.getBucketName() + "/" + putObjectRequest.getKey(), transferProgress, s3ProgressListenerChain, transferStateChangeListener);
        UploadMonitor uploadMonitor = new UploadMonitor(this, uploadImpl, this.f7391c, new UploadCallable(this, this.f7391c, uploadImpl, putObjectRequest, s3ProgressListenerChain, c, transferProgress), putObjectRequest, s3ProgressListenerChain);
        uploadMonitor.m64810a(this.f7392d);
        uploadImpl.m64912a(uploadMonitor);
        return uploadImpl;
    }

    /* renamed from: b */
    public Download m64934b(String str, String str2, File file) {
        return m64954a(new GetObjectRequest(str, str2), file);
    }

    /* renamed from: a */
    public Download m64954a(GetObjectRequest getObjectRequest, File file) {
        return m64952a(getObjectRequest, file, (TransferStateChangeListener) null, (S3ProgressListener) null, false);
    }

    /* renamed from: a */
    public Download m64953a(GetObjectRequest getObjectRequest, File file, S3ProgressListener s3ProgressListener) {
        return m64952a(getObjectRequest, file, (TransferStateChangeListener) null, s3ProgressListener, false);
    }

    /* renamed from: a */
    private Download m64952a(GetObjectRequest getObjectRequest, File file, TransferStateChangeListener transferStateChangeListener, S3ProgressListener s3ProgressListener, boolean z) {
        long j;
        m64961a(getObjectRequest);
        String str = "Downloading from " + getObjectRequest.getBucketName() + "/" + getObjectRequest.getKey();
        TransferProgress transferProgress = new TransferProgress();
        S3ProgressListenerChain s3ProgressListenerChain = new S3ProgressListenerChain(new TransferProgressUpdatingListener(transferProgress), getObjectRequest.getGeneralProgressListener(), s3ProgressListener);
        getObjectRequest.setGeneralProgressListener(new ProgressListenerChain(new ProgressListenerChain.ProgressEventFilter() { // from class: com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager.1
            @Override // com.amazonaws.event.ProgressListenerChain.ProgressEventFilter
            /* renamed from: a */
            public ProgressEvent mo64930a(ProgressEvent progressEvent) {
                if (progressEvent.m66036b() == 4) {
                    progressEvent.m66038a(0);
                }
                return progressEvent;
            }
        }, s3ProgressListenerChain));
        GetObjectMetadataRequest getObjectMetadataRequest = new GetObjectMetadataRequest(getObjectRequest.getBucketName(), getObjectRequest.getKey());
        if (getObjectRequest.getSSECustomerKey() != null) {
            getObjectMetadataRequest.setSSECustomerKey(getObjectRequest.getSSECustomerKey());
        }
        ObjectMetadata a = this.f7389a.mo63547a(getObjectMetadataRequest);
        DownloadImpl downloadImpl = new DownloadImpl(str, transferProgress, s3ProgressListenerChain, null, transferStateChangeListener, getObjectRequest, file);
        long contentLength = a.getContentLength() - 1;
        if (getObjectRequest.getRange() == null || getObjectRequest.getRange().length != 2) {
            j = 0;
        } else {
            j = getObjectRequest.getRange()[0];
            contentLength = getObjectRequest.getRange()[1];
        }
        long j2 = (contentLength - j) + 1;
        transferProgress.m64918b(j2);
        if (z && file.exists()) {
            long length = file.length();
            long j3 = j + length;
            getObjectRequest.setRange(j3, contentLength);
            transferProgress.m64920a(Math.min(length, j2));
            j2 = (contentLength - j3) + 1;
        }
        if (j2 >= 0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            downloadImpl.m64912a(new DownloadMonitor(downloadImpl, m64951a(getObjectRequest, file, z, countDownLatch, downloadImpl)));
            countDownLatch.countDown();
            return downloadImpl;
        }
        throw new IllegalArgumentException("Unable to determine the range for download operation.");
    }

    /* renamed from: a */
    private Future<?> m64951a(final GetObjectRequest getObjectRequest, final File file, final boolean z, final CountDownLatch countDownLatch, final DownloadImpl downloadImpl) {
        return this.f7391c.submit(new Callable<Object>() { // from class: com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager.2
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                try {
                    countDownLatch.await();
                    downloadImpl.mo64856a(Transfer.TransferState.InProgress);
                    if (ServiceUtils.m63248a(file, new ServiceUtils.RetryableS3DownloadTask() { // from class: com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager.2.1
                        @Override // com.amazonaws.services.p092s3.internal.ServiceUtils.RetryableS3DownloadTask
                        /* renamed from: a */
                        public S3Object mo63239a() {
                            S3Object a = TransferManager.this.f7389a.mo63279a(getObjectRequest);
                            downloadImpl.m64865a(a);
                            return a;
                        }

                        @Override // com.amazonaws.services.p092s3.internal.ServiceUtils.RetryableS3DownloadTask
                        /* renamed from: b */
                        public boolean mo63238b() {
                            return !ServiceUtils.m63255a(getObjectRequest) && !(TransferManager.this.f7389a instanceof AmazonS3EncryptionClient);
                        }
                    }, z) == null) {
                        downloadImpl.mo64856a(Transfer.TransferState.Canceled);
                        downloadImpl.m64912a(new DownloadMonitor(downloadImpl, null));
                        return downloadImpl;
                    }
                    downloadImpl.mo64856a(Transfer.TransferState.Completed);
                    return true;
                } catch (Throwable th) {
                    if (downloadImpl.mo64900j() != Transfer.TransferState.Canceled) {
                        downloadImpl.mo64856a(Transfer.TransferState.Failed);
                    }
                    if (th instanceof Exception) {
                        throw ((Exception) th);
                    }
                    throw ((Error) th);
                }
            }
        });
    }

    /* renamed from: c */
    public MultipleFileDownload m64932c(String str, String str2, File file) {
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        LinkedList<S3ObjectSummary> linkedList = new LinkedList();
        Stack stack = new Stack();
        stack.add(str3);
        long j = 0;
        do {
            String str4 = (String) stack.pop();
            ObjectListing objectListing = null;
            do {
                if (objectListing == null) {
                    objectListing = this.f7389a.mo63535a(new ListObjectsRequest().m62842b(str).m62830h("/").m62837d(str4));
                } else {
                    objectListing = this.f7389a.mo63531a(objectListing);
                }
                for (S3ObjectSummary s3ObjectSummary : objectListing.getObjectSummaries()) {
                    if (!s3ObjectSummary.m62524b().equals(str4)) {
                        List<String> commonPrefixes = objectListing.getCommonPrefixes();
                        if (!commonPrefixes.contains(s3ObjectSummary.m62524b() + "/")) {
                            linkedList.add(s3ObjectSummary);
                            j += s3ObjectSummary.m62520d();
                        }
                    }
                    Log log = f7384e;
                    log.mo65850b("Skipping download for object " + s3ObjectSummary.m62524b() + " since it is also a virtual directory");
                }
                stack.addAll(objectListing.getCommonPrefixes());
            } while (objectListing.isTruncated());
        } while (!stack.isEmpty());
        ProgressListenerChain progressListenerChain = new ProgressListenerChain(new ProgressListener[0]);
        TransferProgress transferProgress = new TransferProgress();
        transferProgress.m64918b(j);
        MultipleFileTransferProgressUpdatingListener multipleFileTransferProgressUpdatingListener = new MultipleFileTransferProgressUpdatingListener(transferProgress, progressListenerChain);
        ArrayList arrayList = new ArrayList();
        MultipleFileDownloadImpl multipleFileDownloadImpl = new MultipleFileDownloadImpl("Downloading from " + str + "/" + str3, transferProgress, progressListenerChain, str3, str, arrayList);
        multipleFileDownloadImpl.m64912a(new MultipleFileTransferMonitor(multipleFileDownloadImpl, arrayList));
        CountDownLatch countDownLatch = new CountDownLatch(1);
        MultipleFileTransferStateChangeListener multipleFileTransferStateChangeListener = new MultipleFileTransferStateChangeListener(countDownLatch, multipleFileDownloadImpl);
        for (S3ObjectSummary s3ObjectSummary2 : linkedList) {
            File file2 = new File(file, s3ObjectSummary2.m62524b());
            File parentFile = file2.getParentFile();
            if (parentFile.exists() || parentFile.mkdirs()) {
                arrayList.add((DownloadImpl) m64952a(new GetObjectRequest(s3ObjectSummary2.m62529a(), s3ObjectSummary2.m62524b()).withGeneralProgressListener((ProgressListener) multipleFileTransferProgressUpdatingListener), file2, (TransferStateChangeListener) multipleFileTransferStateChangeListener, (S3ProgressListener) null, false));
            } else {
                throw new RuntimeException("Couldn't create parent directories for " + file2.getAbsolutePath());
            }
        }
        if (arrayList.isEmpty()) {
            multipleFileDownloadImpl.mo64856a(Transfer.TransferState.Completed);
            return multipleFileDownloadImpl;
        }
        countDownLatch.countDown();
        return multipleFileDownloadImpl;
    }

    /* renamed from: a */
    public MultipleFileUpload m64942a(String str, String str2, File file, boolean z) {
        return m64941a(str, str2, file, z, (ObjectMetadataProvider) null);
    }

    /* renamed from: a */
    public MultipleFileUpload m64941a(String str, String str2, File file, boolean z, ObjectMetadataProvider objectMetadataProvider) {
        if (file == null || !file.exists() || !file.isDirectory()) {
            throw new IllegalArgumentException("Must provide a directory to upload");
        }
        LinkedList linkedList = new LinkedList();
        m64947a(file, linkedList, z);
        return m64943a(str, str2, file, linkedList, objectMetadataProvider);
    }

    /* renamed from: a */
    public MultipleFileUpload m64944a(String str, String str2, File file, List<File> list) {
        return m64943a(str, str2, file, list, (ObjectMetadataProvider) null);
    }

    /* renamed from: a */
    public MultipleFileUpload m64943a(String str, String str2, File file, List<File> list, ObjectMetadataProvider objectMetadataProvider) {
        String str3;
        String str4 = str2;
        ObjectMetadataProvider objectMetadataProvider2 = objectMetadataProvider;
        if (file == null || !file.exists() || !file.isDirectory()) {
            throw new IllegalArgumentException("Must provide a common base directory for uploaded files");
        }
        String str5 = "/";
        if (str4 == null || str2.length() == 0) {
            str4 = "";
        } else if (!str4.endsWith(str5)) {
            str4 = str4 + str5;
        }
        ProgressListenerChain progressListenerChain = new ProgressListenerChain(new ProgressListener[0]);
        TransferProgress transferProgress = new TransferProgress();
        MultipleFileTransferProgressUpdatingListener multipleFileTransferProgressUpdatingListener = new MultipleFileTransferProgressUpdatingListener(transferProgress, progressListenerChain);
        LinkedList linkedList = new LinkedList();
        MultipleFileUploadImpl multipleFileUploadImpl = new MultipleFileUploadImpl("Uploading etc", transferProgress, progressListenerChain, str4, str, linkedList);
        multipleFileUploadImpl.m64912a(new MultipleFileTransferMonitor(multipleFileUploadImpl, linkedList));
        CountDownLatch countDownLatch = new CountDownLatch(1);
        MultipleFileTransferStateChangeListener multipleFileTransferStateChangeListener = new MultipleFileTransferStateChangeListener(countDownLatch, multipleFileUploadImpl);
        if (list == null || list.isEmpty()) {
            multipleFileUploadImpl.mo64856a(Transfer.TransferState.Completed);
        } else {
            int length = file.getAbsolutePath().length();
            if (!file.getAbsolutePath().endsWith(File.separator)) {
                length++;
            }
            long j = 0;
            for (File file2 : list) {
                if (file2.isFile()) {
                    j += file2.length();
                    String replaceAll = file2.getAbsolutePath().substring(length).replaceAll("\\\\", str5);
                    ObjectMetadata objectMetadata = new ObjectMetadata();
                    if (objectMetadataProvider2 != null) {
                        objectMetadataProvider2.m64984a(file2, objectMetadata);
                    }
                    str3 = str5;
                    linkedList.add((UploadImpl) m64948a(new PutObjectRequest(str, str4 + replaceAll, file2).withMetadata(objectMetadata).withGeneralProgressListener((ProgressListener) multipleFileTransferProgressUpdatingListener), multipleFileTransferStateChangeListener, (S3ProgressListener) null, (PersistableUpload) null));
                } else {
                    str3 = str5;
                }
                objectMetadataProvider2 = objectMetadataProvider;
                str5 = str3;
            }
            transferProgress.m64918b(j);
        }
        countDownLatch.countDown();
        return multipleFileUploadImpl;
    }

    /* renamed from: a */
    private void m64947a(File file, List<File> list, boolean z) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (!file2.isDirectory()) {
                    list.add(file2);
                } else if (z) {
                    m64947a(file2, list, z);
                }
            }
        }
    }

    /* renamed from: a */
    public void m64938a(String str, Date date) throws AmazonServiceException, AmazonClientException {
        MultipartUploadListing a = this.f7389a.mo63538a((ListMultipartUploadsRequest) m64961a(new ListMultipartUploadsRequest(str)));
        do {
            for (MultipartUpload multipartUpload : a.m62689i()) {
                if (multipartUpload.m62710f().compareTo(date) < 0) {
                    this.f7389a.mo63282a((AbortMultipartUploadRequest) m64961a(new AbortMultipartUploadRequest(str, multipartUpload.m62721a(), multipartUpload.m62717b())));
                }
            }
            a = this.f7389a.mo63538a((ListMultipartUploadsRequest) m64961a(new ListMultipartUploadsRequest(str).m62856f(a.m62697e()).m62860d(a.m62699d())));
        } while (a.m62691h());
    }

    /* renamed from: c */
    public void m64933c() {
        m64937a(true);
    }

    /* renamed from: a */
    public void m64937a(boolean z) {
        this.f7391c.shutdownNow();
        this.f7392d.shutdownNow();
        if (z) {
            AmazonS3 amazonS3 = this.f7389a;
            if (amazonS3 instanceof AmazonS3Client) {
                ((AmazonS3Client) amazonS3).mo63388e();
            }
        }
    }

    /* renamed from: d */
    private void m64931d() {
        this.f7391c.shutdown();
        this.f7392d.shutdown();
    }

    /* renamed from: a */
    public static <X extends AmazonWebServiceRequest> X m64961a(X x) {
        x.getRequestClientOptions().m66307b(f7385f);
        return x;
    }

    /* renamed from: b */
    public static <X extends AmazonWebServiceRequest> X m64935b(X x) {
        x.getRequestClientOptions().m66307b(f7386g);
        return x;
    }

    /* renamed from: a */
    public Copy m64939a(String str, String str2, String str3, String str4) throws AmazonServiceException, AmazonClientException {
        return m64956a(new CopyObjectRequest(str, str2, str3, str4));
    }

    /* renamed from: a */
    public Copy m64956a(CopyObjectRequest copyObjectRequest) {
        return m64955a(copyObjectRequest, (TransferStateChangeListener) null);
    }

    /* renamed from: a */
    public Copy m64955a(CopyObjectRequest copyObjectRequest, TransferStateChangeListener transferStateChangeListener) throws AmazonServiceException, AmazonClientException {
        m64961a(copyObjectRequest);
        m64946a(copyObjectRequest.getSourceBucketName(), "The source bucket name must be specified when a copy request is initiated.");
        m64946a(copyObjectRequest.getSourceKey(), "The source object key must be specified when a copy request is initiated.");
        m64946a(copyObjectRequest.getDestinationBucketName(), "The destination bucket name must be specified when a copy request is initiated.");
        m64946a(copyObjectRequest.getDestinationKey(), "The destination object key must be specified when a copy request is initiated.");
        ObjectMetadata a = this.f7389a.mo63547a(new GetObjectMetadataRequest(copyObjectRequest.getSourceBucketName(), copyObjectRequest.getSourceKey()).withSSECustomerKey(copyObjectRequest.getSourceSSECustomerKey()));
        TransferProgress transferProgress = new TransferProgress();
        transferProgress.m64918b(a.getContentLength());
        ProgressListenerChain progressListenerChain = new ProgressListenerChain(new TransferProgressUpdatingListener(transferProgress));
        CopyImpl copyImpl = new CopyImpl("Copying object from " + copyObjectRequest.getSourceBucketName() + "/" + copyObjectRequest.getSourceKey() + " to " + copyObjectRequest.getDestinationBucketName() + "/" + copyObjectRequest.getDestinationKey(), transferProgress, progressListenerChain, transferStateChangeListener);
        CopyMonitor copyMonitor = new CopyMonitor(this, copyImpl, this.f7391c, new CopyCallable(this, this.f7391c, copyImpl, copyObjectRequest, a, progressListenerChain), copyObjectRequest, progressListenerChain);
        copyMonitor.m64881a(this.f7392d);
        copyImpl.m64912a(copyMonitor);
        return copyImpl;
    }

    /* renamed from: a */
    public Upload m64959a(PersistableUpload persistableUpload) {
        m64946a(persistableUpload, "PauseUpload is mandatory to resume a upload.");
        this.f7390b.m64928a(persistableUpload.m64967d());
        this.f7390b.m64926b(persistableUpload.m64966e());
        return m64948a(new PutObjectRequest(persistableUpload.m64970a(), persistableUpload.m64969b(), new File(persistableUpload.m64965f())), (TransferStateChangeListener) null, (S3ProgressListener) null, persistableUpload);
    }

    /* renamed from: a */
    public Download m64960a(PersistableDownload persistableDownload) {
        m64946a(persistableDownload, "PausedDownload is mandatory to resume a download.");
        GetObjectRequest getObjectRequest = new GetObjectRequest(persistableDownload.m64981a(), persistableDownload.m64980b(), persistableDownload.m64979c());
        if (persistableDownload.m64978d() != null && persistableDownload.m64978d().length == 2) {
            long[] d = persistableDownload.m64978d();
            getObjectRequest.setRange(d[0], d[1]);
        }
        getObjectRequest.setRequesterPays(persistableDownload.m64976f());
        getObjectRequest.setResponseHeaders(persistableDownload.m64977e());
        return m64952a(getObjectRequest, new File(persistableDownload.m64975g()), (TransferStateChangeListener) null, (S3ProgressListener) null, true);
    }

    /* renamed from: a */
    private void m64946a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    protected void finalize() throws Throwable {
        m64931d();
    }
}
