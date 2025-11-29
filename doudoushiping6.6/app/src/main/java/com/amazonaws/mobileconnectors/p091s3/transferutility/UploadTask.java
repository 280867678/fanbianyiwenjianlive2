package com.amazonaws.mobileconnectors.p091s3.transferutility;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.retry.RetryUtils;
import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CannedAccessControlList;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.ObjectTagging;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.SSEAwsKeyManagementParams;
import com.amazonaws.services.p092s3.model.Tag;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.services.p092s3.util.Mimetypes;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.UploadTask */
/* loaded from: classes2.dex */
public class UploadTask implements Callable<Boolean> {

    /* renamed from: c */
    private static final String f7718c = "&";

    /* renamed from: d */
    private static final String f7719d = "=";

    /* renamed from: e */
    private static final String f7720e = "requester";

    /* renamed from: a */
    Map<Integer, UploadPartTaskMetadata> f7722a = new HashMap();

    /* renamed from: f */
    private final AmazonS3 f7723f;

    /* renamed from: g */
    private final TransferRecord f7724g;

    /* renamed from: h */
    private final TransferDBUtil f7725h;

    /* renamed from: i */
    private final TransferStatusUpdater f7726i;

    /* renamed from: j */
    private List<UploadPartRequest> f7727j;

    /* renamed from: b */
    private static final Log f7717b = LogFactory.m65837a(UploadTask.class);

    /* renamed from: k */
    private static final Map<String, CannedAccessControlList> f7721k = new HashMap();

    static {
        CannedAccessControlList[] values;
        for (CannedAccessControlList cannedAccessControlList : CannedAccessControlList.values()) {
            f7721k.put(cannedAccessControlList.toString(), cannedAccessControlList);
        }
    }

    public UploadTask(TransferRecord transferRecord, AmazonS3 amazonS3, TransferDBUtil transferDBUtil, TransferStatusUpdater transferStatusUpdater) {
        this.f7724g = transferRecord;
        this.f7723f = amazonS3;
        this.f7725h = transferDBUtil;
        this.f7726i = transferStatusUpdater;
    }

    /* renamed from: a */
    public Boolean call() throws Exception {
        try {
            if (TransferNetworkLossHandler.m64719a() != null && !TransferNetworkLossHandler.m64719a().m64716b()) {
                f7717b.mo65847c("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                this.f7726i.m64680a(this.f7724g.f7577a, TransferState.WAITING_FOR_NETWORK);
                return false;
            }
        } catch (TransferUtilityException e) {
            Log log = f7717b;
            log.mo65841e("TransferUtilityException: [" + e + "]");
        }
        this.f7726i.m64680a(this.f7724g.f7577a, TransferState.IN_PROGRESS);
        if (this.f7724g.f7580d == 1 && this.f7724g.f7583g == 0) {
            return m64603c();
        }
        if (this.f7724g.f7580d == 0) {
            return m64602d();
        }
        return false;
    }

    /* renamed from: c */
    private Boolean m64603c() throws ExecutionException {
        long j;
        if (this.f7724g.f7596t == null || this.f7724g.f7596t.isEmpty()) {
            PutObjectRequest a = m64610a(this.f7724g);
            TransferUtility.m64635b(a);
            try {
                this.f7724g.f7596t = m64608a(a);
                this.f7725h.m64752a(this.f7724g.f7577a, this.f7724g.f7596t);
                j = 0;
            } catch (AmazonClientException e) {
                f7717b.mo65840e("Error initiating multipart upload: " + this.f7724g.f7577a + " due to " + e.getMessage(), e);
                this.f7726i.m64679a(this.f7724g.f7577a, e);
                this.f7726i.m64680a(this.f7724g.f7577a, TransferState.FAILED);
                return false;
            }
        } else {
            long b = this.f7725h.m64737b(this.f7724g.f7577a);
            if (b > 0) {
                f7717b.mo65847c(String.format("Resume transfer %d from %d bytes", Integer.valueOf(this.f7724g.f7577a), Long.valueOf(b)));
            }
            j = b;
        }
        UploadTaskProgressListener uploadTaskProgressListener = new UploadTaskProgressListener(this.f7724g);
        this.f7726i.m64682a(this.f7724g.f7577a, j, this.f7724g.f7584h, false);
        this.f7727j = this.f7725h.m64729c(this.f7724g.f7577a, this.f7724g.f7596t);
        f7717b.mo65847c("Multipart upload " + this.f7724g.f7577a + " in " + this.f7727j.size() + " parts.");
        for (UploadPartRequest uploadPartRequest : this.f7727j) {
            TransferUtility.m64635b(uploadPartRequest);
            UploadPartTaskMetadata uploadPartTaskMetadata = new UploadPartTaskMetadata();
            uploadPartTaskMetadata.f7728a = uploadPartRequest;
            uploadPartTaskMetadata.f7730c = 0L;
            uploadPartTaskMetadata.f7731d = TransferState.WAITING;
            this.f7722a.put(Integer.valueOf(uploadPartRequest.getPartNumber()), uploadPartTaskMetadata);
            uploadPartTaskMetadata.f7729b = TransferThreadPool.m64661a(new UploadPartTask(uploadPartTaskMetadata, uploadTaskProgressListener, uploadPartRequest, this.f7723f, this.f7725h));
        }
        try {
            boolean z = true;
            for (UploadPartTaskMetadata uploadPartTaskMetadata2 : this.f7722a.values()) {
                z &= uploadPartTaskMetadata2.f7729b.get().booleanValue();
            }
            if (!z) {
                try {
                    if (TransferNetworkLossHandler.m64719a() != null && !TransferNetworkLossHandler.m64719a().m64716b()) {
                        f7717b.mo65847c("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                        this.f7726i.m64680a(this.f7724g.f7577a, TransferState.WAITING_FOR_NETWORK);
                        return false;
                    }
                } catch (TransferUtilityException e2) {
                    f7717b.mo65841e("TransferUtilityException: [" + e2 + "]");
                }
            }
            f7717b.mo65847c("Completing the multi-part upload transfer for " + this.f7724g.f7577a);
            try {
                m64611a(this.f7724g.f7577a, this.f7724g.f7592p, this.f7724g.f7593q, this.f7724g.f7596t);
                this.f7726i.m64682a(this.f7724g.f7577a, this.f7724g.f7584h, this.f7724g.f7584h, true);
                this.f7726i.m64680a(this.f7724g.f7577a, TransferState.COMPLETED);
                return true;
            } catch (AmazonClientException e3) {
                f7717b.mo65840e("Failed to complete multipart: " + this.f7724g.f7577a + " due to " + e3.getMessage(), e3);
                m64605b(this.f7724g.f7577a, this.f7724g.f7592p, this.f7724g.f7593q, this.f7724g.f7596t);
                this.f7726i.m64679a(this.f7724g.f7577a, e3);
                this.f7726i.m64680a(this.f7724g.f7577a, TransferState.FAILED);
                return false;
            }
        } catch (Exception e4) {
            f7717b.mo65841e("Upload resulted in an exception. " + e4);
            for (UploadPartTaskMetadata uploadPartTaskMetadata3 : this.f7722a.values()) {
                uploadPartTaskMetadata3.f7729b.cancel(true);
            }
            if (TransferState.PENDING_CANCEL.equals(this.f7724g.f7591o)) {
                this.f7726i.m64680a(this.f7724g.f7577a, TransferState.CANCELED);
                f7717b.mo65847c("Transfer is " + TransferState.CANCELED);
                return false;
            } else if (TransferState.PENDING_PAUSE.equals(this.f7724g.f7591o)) {
                this.f7726i.m64680a(this.f7724g.f7577a, TransferState.PAUSED);
                f7717b.mo65847c("Transfer is " + TransferState.PAUSED);
                return false;
            } else {
                for (UploadPartTaskMetadata uploadPartTaskMetadata4 : this.f7722a.values()) {
                    if (TransferState.WAITING_FOR_NETWORK.equals(uploadPartTaskMetadata4.f7731d)) {
                        f7717b.mo65847c("Individual part is WAITING_FOR_NETWORK.");
                        this.f7726i.m64680a(this.f7724g.f7577a, TransferState.WAITING_FOR_NETWORK);
                        return false;
                    }
                }
                try {
                    if (TransferNetworkLossHandler.m64719a() != null && !TransferNetworkLossHandler.m64719a().m64716b()) {
                        f7717b.mo65847c("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                        this.f7726i.m64680a(this.f7724g.f7577a, TransferState.WAITING_FOR_NETWORK);
                        return false;
                    }
                } catch (TransferUtilityException e5) {
                    f7717b.mo65841e("TransferUtilityException: [" + e5 + "]");
                }
                if (RetryUtils.m64554a(e4)) {
                    f7717b.mo65847c("Transfer is interrupted. " + e4);
                    this.f7726i.m64680a(this.f7724g.f7577a, TransferState.FAILED);
                    return false;
                }
                f7717b.mo65840e("Error encountered during multi-part upload: " + this.f7724g.f7577a + " due to " + e4.getMessage(), e4);
                this.f7726i.m64679a(this.f7724g.f7577a, e4);
                this.f7726i.m64680a(this.f7724g.f7577a, TransferState.FAILED);
                return false;
            }
        }
    }

    /* renamed from: d */
    private Boolean m64602d() {
        PutObjectRequest a = m64610a(this.f7724g);
        ProgressListener d = this.f7726i.m64671d(this.f7724g.f7577a);
        long length = a.getFile().length();
        TransferUtility.m64656a(a);
        a.setGeneralProgressListener(d);
        try {
            this.f7723f.mo63276a(a);
            this.f7726i.m64682a(this.f7724g.f7577a, length, length, true);
            this.f7726i.m64680a(this.f7724g.f7577a, TransferState.COMPLETED);
            return true;
        } catch (Exception e) {
            if (TransferState.PENDING_CANCEL.equals(this.f7724g.f7591o)) {
                this.f7726i.m64680a(this.f7724g.f7577a, TransferState.CANCELED);
                Log log = f7717b;
                log.mo65847c("Transfer is " + TransferState.CANCELED);
                return false;
            } else if (TransferState.PENDING_PAUSE.equals(this.f7724g.f7591o)) {
                this.f7726i.m64680a(this.f7724g.f7577a, TransferState.PAUSED);
                Log log2 = f7717b;
                log2.mo65847c("Transfer is " + TransferState.PAUSED);
                new ProgressEvent(0L).m66038a(32);
                d.progressChanged(new ProgressEvent(0L));
                return false;
            } else {
                try {
                    if (TransferNetworkLossHandler.m64719a() != null && !TransferNetworkLossHandler.m64719a().m64716b()) {
                        Log log3 = f7717b;
                        log3.mo65847c("Thread:[" + Thread.currentThread().getId() + "]: Network wasn't available.");
                        this.f7726i.m64680a(this.f7724g.f7577a, TransferState.WAITING_FOR_NETWORK);
                        f7717b.mo65850b("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                        new ProgressEvent(0L).m66038a(32);
                        d.progressChanged(new ProgressEvent(0L));
                        return false;
                    }
                } catch (TransferUtilityException e2) {
                    Log log4 = f7717b;
                    log4.mo65841e("TransferUtilityException: [" + e2 + "]");
                }
                if (RetryUtils.m64554a(e)) {
                    Log log5 = f7717b;
                    log5.mo65847c("Transfer is interrupted. " + e);
                    this.f7726i.m64680a(this.f7724g.f7577a, TransferState.FAILED);
                    return false;
                }
                Log log6 = f7717b;
                log6.mo65850b("Failed to upload: " + this.f7724g.f7577a + " due to " + e.getMessage());
                this.f7726i.m64679a(this.f7724g.f7577a, e);
                this.f7726i.m64680a(this.f7724g.f7577a, TransferState.FAILED);
                return false;
            }
        }
    }

    /* renamed from: a */
    private void m64611a(int i, String str, String str2, String str3) throws AmazonClientException, AmazonServiceException {
        CompleteMultipartUploadRequest completeMultipartUploadRequest = new CompleteMultipartUploadRequest(str, str2, str3, this.f7725h.m64726d(i));
        TransferUtility.m64635b(completeMultipartUploadRequest);
        this.f7723f.mo63281a(completeMultipartUploadRequest);
    }

    /* renamed from: b */
    private void m64605b(int i, String str, String str2, String str3) {
        f7717b.mo65847c("Aborting the multipart since complete multipart failed.");
        try {
            this.f7723f.mo63282a(new AbortMultipartUploadRequest(str, str2, str3));
            Log log = f7717b;
            log.mo65850b("Successfully aborted multipart upload: " + i);
        } catch (AmazonClientException e) {
            Log log2 = f7717b;
            log2.mo65849b("Failed to abort the multipart upload: " + i, e);
        }
    }

    /* renamed from: a */
    private String m64608a(PutObjectRequest putObjectRequest) {
        InitiateMultipartUploadRequest withTagging = new InitiateMultipartUploadRequest(putObjectRequest.getBucketName(), putObjectRequest.getKey()).withCannedACL(putObjectRequest.getCannedAcl()).withObjectMetadata(putObjectRequest.getMetadata()).withSSEAwsKeyManagementParams(putObjectRequest.getSSEAwsKeyManagementParams()).withTagging(putObjectRequest.getTagging());
        TransferUtility.m64635b(withTagging);
        return this.f7723f.mo63277a(withTagging).m62877c();
    }

    /* renamed from: a */
    private PutObjectRequest m64610a(TransferRecord transferRecord) {
        File file = new File(transferRecord.f7595s);
        PutObjectRequest putObjectRequest = new PutObjectRequest(transferRecord.f7592p, transferRecord.f7593q, file);
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentLength(file.length());
        if (transferRecord.f7602z != null) {
            objectMetadata.setCacheControl(transferRecord.f7602z);
        }
        if (transferRecord.f7600x != null) {
            objectMetadata.setContentDisposition(transferRecord.f7600x);
        }
        if (transferRecord.f7601y != null) {
            objectMetadata.setContentEncoding(transferRecord.f7601y);
        }
        if (transferRecord.f7598v != null) {
            objectMetadata.setContentType(transferRecord.f7598v);
        } else {
            objectMetadata.setContentType(Mimetypes.m62157a().m62156a(file));
        }
        if (transferRecord.f7566B != null) {
            putObjectRequest.setStorageClass(transferRecord.f7566B);
        }
        if (transferRecord.f7568D != null) {
            objectMetadata.setExpirationTimeRuleId(transferRecord.f7568D);
        }
        if (transferRecord.f7569E != null) {
            objectMetadata.setHttpExpiresDate(new Date(Long.valueOf(transferRecord.f7569E).longValue()));
        }
        if (transferRecord.f7570F != null) {
            objectMetadata.setSSEAlgorithm(transferRecord.f7570F);
        }
        if (transferRecord.f7567C != null) {
            objectMetadata.setUserMetadata(transferRecord.f7567C);
            String str = transferRecord.f7567C.get(Headers.f8275an);
            if (str != null) {
                try {
                    String[] split = str.split("&");
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : split) {
                        String[] split2 = str2.split(f7719d);
                        arrayList.add(new Tag(split2[0], split2[1]));
                    }
                    putObjectRequest.setTagging(new ObjectTagging(arrayList));
                } catch (Exception e) {
                    f7717b.mo65840e("Error in passing the object tags as request headers.", e);
                }
            }
            String str3 = transferRecord.f7567C.get(Headers.f8262aa);
            if (str3 != null) {
                putObjectRequest.setRedirectLocation(str3);
            }
            String str4 = transferRecord.f7567C.get(Headers.f8267af);
            if (str4 != null) {
                putObjectRequest.setRequesterPays("requester".equals(str4));
            }
        }
        if (transferRecord.f7572H != null) {
            objectMetadata.setContentMD5(transferRecord.f7572H);
        }
        if (transferRecord.f7571G != null) {
            putObjectRequest.setSSEAwsKeyManagementParams(new SSEAwsKeyManagementParams(transferRecord.f7571G));
        }
        putObjectRequest.setMetadata(objectMetadata);
        putObjectRequest.setCannedAcl(m64607a(transferRecord.f7573I));
        return putObjectRequest;
    }

    /* renamed from: a */
    private static CannedAccessControlList m64607a(String str) {
        if (str == null) {
            return null;
        }
        return f7721k.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.UploadTask$UploadTaskProgressListener */
    /* loaded from: classes2.dex */
    public class UploadTaskProgressListener implements ProgressListener {

        /* renamed from: b */
        private long f7734b;

        @Override // com.amazonaws.event.ProgressListener
        public void progressChanged(ProgressEvent progressEvent) {
        }

        UploadTaskProgressListener(TransferRecord transferRecord) {
            this.f7734b = transferRecord.f7585i;
        }

        /* renamed from: a */
        public synchronized void m64601a(int i, long j) {
            UploadPartTaskMetadata uploadPartTaskMetadata = UploadTask.this.f7722a.get(Integer.valueOf(i));
            if (uploadPartTaskMetadata == null) {
                UploadTask.f7717b.mo65847c("Update received for unknown part. Ignoring.");
                return;
            }
            uploadPartTaskMetadata.f7730c = j;
            long j2 = 0;
            for (Map.Entry<Integer, UploadPartTaskMetadata> entry : UploadTask.this.f7722a.entrySet()) {
                j2 += entry.getValue().f7730c;
            }
            if (j2 > this.f7734b) {
                UploadTask.this.f7726i.m64682a(UploadTask.this.f7724g.f7577a, j2, UploadTask.this.f7724g.f7584h, true);
                this.f7734b = j2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.UploadTask$UploadPartTaskMetadata */
    /* loaded from: classes2.dex */
    public class UploadPartTaskMetadata {

        /* renamed from: a */
        UploadPartRequest f7728a;

        /* renamed from: b */
        Future<Boolean> f7729b;

        /* renamed from: c */
        long f7730c;

        /* renamed from: d */
        TransferState f7731d;

        UploadPartTaskMetadata() {
        }
    }
}
