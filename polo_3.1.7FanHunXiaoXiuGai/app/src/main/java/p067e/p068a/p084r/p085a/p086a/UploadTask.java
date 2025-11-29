package p067e.p068a.p084r.p085a.p086a;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferNetworkLossHandler;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferStatusUpdater;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferUtilityException;
import com.amazonaws.services.p010s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p010s3.model.CannedAccessControlList;
import com.amazonaws.services.p010s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p010s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p010s3.model.ObjectMetadata;
import com.amazonaws.services.p010s3.model.ObjectTagging;
import com.amazonaws.services.p010s3.model.PutObjectRequest;
import com.amazonaws.services.p010s3.model.SSEAwsKeyManagementParams;
import com.amazonaws.services.p010s3.model.Tag;
import com.amazonaws.services.p010s3.model.UploadPartRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p067e.p068a.p070k.ProgressEvent;
import p067e.p068a.p070k.ProgressListener;
import p067e.p068a.p075o.Log;
import p067e.p068a.p088t.RetryUtils;
import p067e.p068a.p089u.p090a.AmazonS3;
import p067e.p068a.p089u.p090a.p095g.Mimetypes;

/* renamed from: e.a.r.a.a.m */
/* loaded from: classes.dex */
public class UploadTask implements Callable<Boolean> {

    /* renamed from: h */
    public static final Log f11963h = LogFactory.m21444a(UploadTask.class);

    /* renamed from: i */
    public static final Map<String, CannedAccessControlList> f11964i = new HashMap();

    /* renamed from: b */
    public final AmazonS3 f11965b;

    /* renamed from: c */
    public final TransferRecord f11966c;

    /* renamed from: d */
    public final TransferDBUtil f11967d;

    /* renamed from: e */
    public final TransferStatusUpdater f11968e;

    /* renamed from: f */
    public Map<Integer, C3931a> f11969f = new HashMap();

    /* renamed from: g */
    public List<UploadPartRequest> f11970g;

    /* compiled from: UploadTask.java */
    /* renamed from: e.a.r.a.a.m$a */
    /* loaded from: classes.dex */
    public class C3931a {

        /* renamed from: a */
        public Future<Boolean> f11971a;

        /* renamed from: b */
        public long f11972b;

        /* renamed from: c */
        public TransferState f11973c;

        public C3931a(UploadTask mVar) {
        }
    }

    /* compiled from: UploadTask.java */
    /* renamed from: e.a.r.a.a.m$b */
    /* loaded from: classes.dex */
    public class C3932b implements ProgressListener {

        /* renamed from: a */
        public long f11974a;

        public C3932b(TransferRecord hVar) {
            this.f11974a = hVar.f11916g;
        }

        /* renamed from: a */
        public synchronized void m10670a(int i, long j) {
            C3931a aVar = UploadTask.this.f11969f.get(Integer.valueOf(i));
            if (aVar == null) {
                UploadTask.f11963h.mo10789b("Update received for unknown part. Ignoring.");
                return;
            }
            aVar.f11972b = j;
            long j2 = 0;
            for (Map.Entry<Integer, C3931a> entry : UploadTask.this.f11969f.entrySet()) {
                j2 += entry.getValue().f11972b;
            }
            if (j2 > this.f11974a) {
                UploadTask.this.f11968e.m21421a(UploadTask.this.f11966c.f11910a, j2, UploadTask.this.f11966c.f11915f, true);
                this.f11974a = j2;
            }
        }

        @Override // p067e.p068a.p070k.ProgressListener
        /* renamed from: a */
        public void mo10564a(ProgressEvent aVar) {
        }
    }

    static {
        CannedAccessControlList[] values;
        for (CannedAccessControlList cannedAccessControlList : CannedAccessControlList.values()) {
            f11964i.put(cannedAccessControlList.toString(), cannedAccessControlList);
        }
    }

    public UploadTask(TransferRecord hVar, AmazonS3 aVar, TransferDBUtil dVar, TransferStatusUpdater transferStatusUpdater) {
        this.f11966c = hVar;
        this.f11965b = aVar;
        this.f11967d = dVar;
        this.f11968e = transferStatusUpdater;
    }

    /* renamed from: a */
    public final Boolean m10680a() throws ExecutionException {
        long j;
        String str = this.f11966c.f11923n;
        if (str == null || str.isEmpty()) {
            PutObjectRequest a = m10677a(this.f11966c);
            TransferUtility.m10699a(a);
            try {
                this.f11966c.f11923n = m10678a(a);
                TransferDBUtil dVar = this.f11967d;
                TransferRecord hVar = this.f11966c;
                dVar.m10737c(hVar.f11910a, hVar.f11923n);
                j = 0;
            } catch (AmazonClientException e) {
                f11963h.mo10785c("Error initiating multipart upload: " + this.f11966c.f11910a + " due to " + e.getMessage(), e);
                this.f11968e.m21418a(this.f11966c.f11910a, e);
                this.f11968e.m21420a(this.f11966c.f11910a, TransferState.FAILED);
                return false;
            }
        } else {
            long f = this.f11967d.m10734f(this.f11966c.f11910a);
            if (f > 0) {
                f11963h.mo10789b(String.format("Resume transfer %d from %d bytes", Integer.valueOf(this.f11966c.f11910a), Long.valueOf(f)));
            }
            j = f;
        }
        C3932b bVar = new C3932b(this.f11966c);
        TransferStatusUpdater transferStatusUpdater = this.f11968e;
        TransferRecord hVar2 = this.f11966c;
        transferStatusUpdater.m21421a(hVar2.f11910a, j, hVar2.f11915f, false);
        TransferDBUtil dVar2 = this.f11967d;
        TransferRecord hVar3 = this.f11966c;
        this.f11970g = dVar2.m10748a(hVar3.f11910a, hVar3.f11923n);
        f11963h.mo10789b("Multipart upload " + this.f11966c.f11910a + " in " + this.f11970g.size() + " parts.");
        for (UploadPartRequest uploadPartRequest : this.f11970g) {
            TransferUtility.m10699a(uploadPartRequest);
            C3931a aVar = new C3931a(this);
            aVar.f11972b = 0L;
            aVar.f11973c = TransferState.WAITING;
            this.f11969f.put(Integer.valueOf(uploadPartRequest.getPartNumber()), aVar);
            aVar.f11971a = TransferThreadPool.m10703a(new UploadPartTask(aVar, bVar, uploadPartRequest, this.f11965b, this.f11967d));
        }
        try {
            boolean z = true;
            for (C3931a aVar2 : this.f11969f.values()) {
                z &= aVar2.f11971a.get().booleanValue();
            }
            if (!z) {
                try {
                    if (TransferNetworkLossHandler.m21424d() != null && !TransferNetworkLossHandler.m21424d().m21430a()) {
                        f11963h.mo10789b("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                        this.f11968e.m21420a(this.f11966c.f11910a, TransferState.WAITING_FOR_NETWORK);
                        return false;
                    }
                } catch (TransferUtilityException e2) {
                    f11963h.mo10784d("TransferUtilityException: [" + e2 + "]");
                }
            }
            f11963h.mo10789b("Completing the multi-part upload transfer for " + this.f11966c.f11910a);
            try {
                m10673b(this.f11966c.f11910a, this.f11966c.f11920k, this.f11966c.f11921l, this.f11966c.f11923n);
                this.f11968e.m21421a(this.f11966c.f11910a, this.f11966c.f11915f, this.f11966c.f11915f, true);
                this.f11968e.m21420a(this.f11966c.f11910a, TransferState.COMPLETED);
                return true;
            } catch (AmazonClientException e3) {
                f11963h.mo10785c("Failed to complete multipart: " + this.f11966c.f11910a + " due to " + e3.getMessage(), e3);
                TransferRecord hVar4 = this.f11966c;
                m10679a(hVar4.f11910a, hVar4.f11920k, hVar4.f11921l, hVar4.f11923n);
                this.f11968e.m21418a(this.f11966c.f11910a, e3);
                this.f11968e.m21420a(this.f11966c.f11910a, TransferState.FAILED);
                return false;
            }
        } catch (Exception e4) {
            f11963h.mo10784d("Upload resulted in an exception. " + e4);
            for (C3931a aVar3 : this.f11969f.values()) {
                aVar3.f11971a.cancel(true);
            }
            if (TransferState.PENDING_CANCEL.equals(this.f11966c.f11919j)) {
                this.f11968e.m21420a(this.f11966c.f11910a, TransferState.CANCELED);
                f11963h.mo10789b("Transfer is " + TransferState.CANCELED);
                return false;
            } else if (TransferState.PENDING_PAUSE.equals(this.f11966c.f11919j)) {
                this.f11968e.m21420a(this.f11966c.f11910a, TransferState.PAUSED);
                f11963h.mo10789b("Transfer is " + TransferState.PAUSED);
                return false;
            } else {
                for (C3931a aVar4 : this.f11969f.values()) {
                    if (TransferState.WAITING_FOR_NETWORK.equals(aVar4.f11973c)) {
                        f11963h.mo10789b("Individual part is WAITING_FOR_NETWORK.");
                        this.f11968e.m21420a(this.f11966c.f11910a, TransferState.WAITING_FOR_NETWORK);
                        return false;
                    }
                }
                try {
                    if (TransferNetworkLossHandler.m21424d() != null && !TransferNetworkLossHandler.m21424d().m21430a()) {
                        f11963h.mo10789b("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                        this.f11968e.m21420a(this.f11966c.f11910a, TransferState.WAITING_FOR_NETWORK);
                        return false;
                    }
                } catch (TransferUtilityException e5) {
                    f11963h.mo10784d("TransferUtilityException: [" + e5 + "]");
                }
                if (RetryUtils.m10639a(e4)) {
                    f11963h.mo10789b("Transfer is interrupted. " + e4);
                    this.f11968e.m21420a(this.f11966c.f11910a, TransferState.FAILED);
                    return false;
                }
                f11963h.mo10785c("Error encountered during multi-part upload: " + this.f11966c.f11910a + " due to " + e4.getMessage(), e4);
                this.f11968e.m21418a(this.f11966c.f11910a, e4);
                this.f11968e.m21420a(this.f11966c.f11910a, TransferState.FAILED);
                return false;
            }
        }
    }

    /* renamed from: b */
    public final Boolean m10674b() {
        PutObjectRequest a = m10677a(this.f11966c);
        ProgressListener b = this.f11968e.m21414b(this.f11966c.f11910a);
        long length = a.getFile().length();
        TransferUtility.m10691b(a);
        a.setGeneralProgressListener(b);
        try {
            this.f11965b.mo10633a(a);
            this.f11968e.m21421a(this.f11966c.f11910a, length, length, true);
            this.f11968e.m21420a(this.f11966c.f11910a, TransferState.COMPLETED);
            return true;
        } catch (Exception e) {
            if (TransferState.PENDING_CANCEL.equals(this.f11966c.f11919j)) {
                this.f11968e.m21420a(this.f11966c.f11910a, TransferState.CANCELED);
                Log cVar = f11963h;
                cVar.mo10789b("Transfer is " + TransferState.CANCELED);
                return false;
            } else if (TransferState.PENDING_PAUSE.equals(this.f11966c.f11919j)) {
                this.f11968e.m21420a(this.f11966c.f11910a, TransferState.PAUSED);
                Log cVar2 = f11963h;
                cVar2.mo10789b("Transfer is " + TransferState.PAUSED);
                new ProgressEvent(0L).m10892a(32);
                b.mo10564a(new ProgressEvent(0L));
                return false;
            } else {
                try {
                    if (TransferNetworkLossHandler.m21424d() != null && !TransferNetworkLossHandler.m21424d().m21430a()) {
                        Log cVar3 = f11963h;
                        cVar3.mo10789b("Thread:[" + Thread.currentThread().getId() + "]: Network wasn't available.");
                        this.f11968e.m21420a(this.f11966c.f11910a, TransferState.WAITING_FOR_NETWORK);
                        f11963h.mo10792a("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                        new ProgressEvent(0L).m10892a(32);
                        b.mo10564a(new ProgressEvent(0L));
                        return false;
                    }
                } catch (TransferUtilityException e2) {
                    Log cVar4 = f11963h;
                    cVar4.mo10784d("TransferUtilityException: [" + e2 + "]");
                }
                if (RetryUtils.m10639a(e)) {
                    Log cVar5 = f11963h;
                    cVar5.mo10789b("Transfer is interrupted. " + e);
                    this.f11968e.m21420a(this.f11966c.f11910a, TransferState.FAILED);
                    return false;
                }
                Log cVar6 = f11963h;
                cVar6.mo10792a("Failed to upload: " + this.f11966c.f11910a + " due to " + e.getMessage());
                this.f11968e.m21418a(this.f11966c.f11910a, e);
                this.f11968e.m21420a(this.f11966c.f11910a, TransferState.FAILED);
                return false;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Boolean call() throws Exception {
        try {
            if (TransferNetworkLossHandler.m21424d() != null && !TransferNetworkLossHandler.m21424d().m21430a()) {
                f11963h.mo10789b("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                this.f11968e.m21420a(this.f11966c.f11910a, TransferState.WAITING_FOR_NETWORK);
                return false;
            }
        } catch (TransferUtilityException e) {
            Log cVar = f11963h;
            cVar.mo10784d("TransferUtilityException: [" + e + "]");
        }
        this.f11968e.m21420a(this.f11966c.f11910a, TransferState.IN_PROGRESS);
        TransferRecord hVar = this.f11966c;
        if (hVar.f11912c == 1 && hVar.f11914e == 0) {
            return m10680a();
        }
        if (this.f11966c.f11912c == 0) {
            return m10674b();
        }
        return false;
    }

    /* renamed from: b */
    public final void m10673b(int i, String str, String str2, String str3) throws AmazonClientException, AmazonServiceException {
        CompleteMultipartUploadRequest completeMultipartUploadRequest = new CompleteMultipartUploadRequest(str, str2, str3, this.f11967d.m10733g(i));
        TransferUtility.m10699a(completeMultipartUploadRequest);
        this.f11965b.mo10636a(completeMultipartUploadRequest);
    }

    /* renamed from: a */
    public final void m10679a(int i, String str, String str2, String str3) {
        f11963h.mo10789b("Aborting the multipart since complete multipart failed.");
        try {
            this.f11965b.mo10637a(new AbortMultipartUploadRequest(str, str2, str3));
            Log cVar = f11963h;
            cVar.mo10792a("Successfully aborted multipart upload: " + i);
        } catch (AmazonClientException e) {
            Log cVar2 = f11963h;
            cVar2.mo10791a("Failed to abort the multipart upload: " + i, e);
        }
    }

    /* renamed from: a */
    public final String m10678a(PutObjectRequest putObjectRequest) {
        InitiateMultipartUploadRequest withTagging = new InitiateMultipartUploadRequest(putObjectRequest.getBucketName(), putObjectRequest.getKey()).withCannedACL(putObjectRequest.getCannedAcl()).withObjectMetadata(putObjectRequest.getMetadata()).withSSEAwsKeyManagementParams(putObjectRequest.getSSEAwsKeyManagementParams()).withTagging(putObjectRequest.getTagging());
        TransferUtility.m10699a(withTagging);
        return this.f11965b.mo10634a(withTagging).m10567a();
    }

    /* renamed from: a */
    public final PutObjectRequest m10677a(TransferRecord hVar) {
        File file = new File(hVar.f11922m);
        PutObjectRequest putObjectRequest = new PutObjectRequest(hVar.f11920k, hVar.f11921l, file);
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentLength(file.length());
        String str = hVar.f11928s;
        if (str != null) {
            objectMetadata.setCacheControl(str);
        }
        String str2 = hVar.f11926q;
        if (str2 != null) {
            objectMetadata.setContentDisposition(str2);
        }
        String str3 = hVar.f11927r;
        if (str3 != null) {
            objectMetadata.setContentEncoding(str3);
        }
        String str4 = hVar.f11925p;
        if (str4 != null) {
            objectMetadata.setContentType(str4);
        } else {
            objectMetadata.setContentType(Mimetypes.m10527a().m10526a(file));
        }
        String str5 = hVar.f11929t;
        if (str5 != null) {
            putObjectRequest.setStorageClass(str5);
        }
        String str6 = hVar.f11931v;
        if (str6 != null) {
            objectMetadata.setExpirationTimeRuleId(str6);
        }
        String str7 = hVar.f11932w;
        if (str7 != null) {
            objectMetadata.setHttpExpiresDate(new Date(Long.valueOf(str7).longValue()));
        }
        String str8 = hVar.f11933x;
        if (str8 != null) {
            objectMetadata.setSSEAlgorithm(str8);
        }
        Map<String, String> map = hVar.f11930u;
        if (map != null) {
            objectMetadata.setUserMetadata(map);
            String str9 = hVar.f11930u.get("x-amz-tagging");
            if (str9 != null) {
                try {
                    String[] split = str9.split("&");
                    ArrayList arrayList = new ArrayList();
                    for (String str10 : split) {
                        String[] split2 = str10.split("=");
                        arrayList.add(new Tag(split2[0], split2[1]));
                    }
                    putObjectRequest.setTagging(new ObjectTagging(arrayList));
                } catch (Exception e) {
                    f11963h.mo10785c("Error in passing the object tags as request headers.", e);
                }
            }
            String str11 = hVar.f11930u.get("x-amz-website-redirect-location");
            if (str11 != null) {
                putObjectRequest.setRedirectLocation(str11);
            }
            String str12 = hVar.f11930u.get("x-amz-request-payer");
            if (str12 != null) {
                putObjectRequest.setRequesterPays("requester".equals(str12));
            }
        }
        String str13 = hVar.f11935z;
        if (str13 != null) {
            objectMetadata.setContentMD5(str13);
        }
        String str14 = hVar.f11934y;
        if (str14 != null) {
            putObjectRequest.setSSEAwsKeyManagementParams(new SSEAwsKeyManagementParams(str14));
        }
        putObjectRequest.setMetadata(objectMetadata);
        putObjectRequest.setCannedAcl(m10675a(hVar.f11906A));
        return putObjectRequest;
    }

    /* renamed from: a */
    public static CannedAccessControlList m10675a(String str) {
        if (str == null) {
            return null;
        }
        return f11964i.get(str);
    }
}
