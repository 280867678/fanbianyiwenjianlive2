package e.a.r.a.a;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtilityException;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.ObjectTagging;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.SSEAwsKeyManagementParams;
import com.amazonaws.services.s3.model.Tag;
import com.amazonaws.services.s3.model.UploadPartRequest;
import e.a.o.c;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: UploadTask.java */
/* loaded from: classes.dex */
public class m implements Callable<Boolean> {

    /* renamed from: h  reason: collision with root package name */
    public static final c f7721h = LogFactory.a(m.class);

    /* renamed from: i  reason: collision with root package name */
    public static final Map<String, CannedAccessControlList> f7722i = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final e.a.u.a.a f7723b;

    /* renamed from: c  reason: collision with root package name */
    public final h f7724c;

    /* renamed from: d  reason: collision with root package name */
    public final d f7725d;

    /* renamed from: e  reason: collision with root package name */
    public final TransferStatusUpdater f7726e;

    /* renamed from: f  reason: collision with root package name */
    public Map<Integer, a> f7727f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public List<UploadPartRequest> f7728g;

    /* compiled from: UploadTask.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public Future<Boolean> f7729a;

        /* renamed from: b  reason: collision with root package name */
        public long f7730b;

        /* renamed from: c  reason: collision with root package name */
        public TransferState f7731c;

        public a(m mVar) {
        }
    }

    /* compiled from: UploadTask.java */
    /* loaded from: classes.dex */
    public class b implements e.a.k.b {

        /* renamed from: a  reason: collision with root package name */
        public long f7732a;

        public b(h hVar) {
            this.f7732a = hVar.f7691g;
        }

        public synchronized void a(int i2, long j) {
            a aVar = m.this.f7727f.get(Integer.valueOf(i2));
            if (aVar == null) {
                m.f7721h.b("Update received for unknown part. Ignoring.");
                return;
            }
            aVar.f7730b = j;
            long j2 = 0;
            for (Map.Entry<Integer, a> entry : m.this.f7727f.entrySet()) {
                j2 += entry.getValue().f7730b;
            }
            if (j2 > this.f7732a) {
                m.this.f7726e.a(m.this.f7724c.f7685a, j2, m.this.f7724c.f7690f, true);
                this.f7732a = j2;
            }
        }

        @Override // e.a.k.b
        public void a(e.a.k.a aVar) {
        }
    }

    static {
        CannedAccessControlList[] values;
        for (CannedAccessControlList cannedAccessControlList : CannedAccessControlList.values()) {
            f7722i.put(cannedAccessControlList.toString(), cannedAccessControlList);
        }
    }

    public m(h hVar, e.a.u.a.a aVar, d dVar, TransferStatusUpdater transferStatusUpdater) {
        this.f7724c = hVar;
        this.f7723b = aVar;
        this.f7725d = dVar;
        this.f7726e = transferStatusUpdater;
    }

    public final Boolean a() throws ExecutionException {
        long j;
        String str = this.f7724c.n;
        if (str == null || str.isEmpty()) {
            PutObjectRequest a2 = a(this.f7724c);
            k.a(a2);
            try {
                this.f7724c.n = a(a2);
                d dVar = this.f7725d;
                h hVar = this.f7724c;
                dVar.c(hVar.f7685a, hVar.n);
                j = 0;
            } catch (AmazonClientException e2) {
                f7721h.c("Error initiating multipart upload: " + this.f7724c.f7685a + " due to " + e2.getMessage(), e2);
                this.f7726e.a(this.f7724c.f7685a, e2);
                this.f7726e.a(this.f7724c.f7685a, TransferState.FAILED);
                return false;
            }
        } else {
            long f2 = this.f7725d.f(this.f7724c.f7685a);
            if (f2 > 0) {
                f7721h.b(String.format("Resume transfer %d from %d bytes", Integer.valueOf(this.f7724c.f7685a), Long.valueOf(f2)));
            }
            j = f2;
        }
        b bVar = new b(this.f7724c);
        TransferStatusUpdater transferStatusUpdater = this.f7726e;
        h hVar2 = this.f7724c;
        transferStatusUpdater.a(hVar2.f7685a, j, hVar2.f7690f, false);
        d dVar2 = this.f7725d;
        h hVar3 = this.f7724c;
        this.f7728g = dVar2.a(hVar3.f7685a, hVar3.n);
        f7721h.b("Multipart upload " + this.f7724c.f7685a + " in " + this.f7728g.size() + " parts.");
        for (UploadPartRequest uploadPartRequest : this.f7728g) {
            k.a(uploadPartRequest);
            a aVar = new a(this);
            aVar.f7730b = 0L;
            aVar.f7731c = TransferState.WAITING;
            this.f7727f.put(Integer.valueOf(uploadPartRequest.getPartNumber()), aVar);
            aVar.f7729a = j.a(new l(aVar, bVar, uploadPartRequest, this.f7723b, this.f7725d));
        }
        try {
            boolean z = true;
            for (a aVar2 : this.f7727f.values()) {
                z &= aVar2.f7729a.get().booleanValue();
            }
            if (!z) {
                try {
                    if (TransferNetworkLossHandler.d() != null && !TransferNetworkLossHandler.d().a()) {
                        f7721h.b("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                        this.f7726e.a(this.f7724c.f7685a, TransferState.WAITING_FOR_NETWORK);
                        return false;
                    }
                } catch (TransferUtilityException e3) {
                    f7721h.d("TransferUtilityException: [" + e3 + "]");
                }
            }
            f7721h.b("Completing the multi-part upload transfer for " + this.f7724c.f7685a);
            try {
                b(this.f7724c.f7685a, this.f7724c.k, this.f7724c.l, this.f7724c.n);
                this.f7726e.a(this.f7724c.f7685a, this.f7724c.f7690f, this.f7724c.f7690f, true);
                this.f7726e.a(this.f7724c.f7685a, TransferState.COMPLETED);
                return true;
            } catch (AmazonClientException e4) {
                f7721h.c("Failed to complete multipart: " + this.f7724c.f7685a + " due to " + e4.getMessage(), e4);
                h hVar4 = this.f7724c;
                a(hVar4.f7685a, hVar4.k, hVar4.l, hVar4.n);
                this.f7726e.a(this.f7724c.f7685a, e4);
                this.f7726e.a(this.f7724c.f7685a, TransferState.FAILED);
                return false;
            }
        } catch (Exception e5) {
            f7721h.d("Upload resulted in an exception. " + e5);
            for (a aVar3 : this.f7727f.values()) {
                aVar3.f7729a.cancel(true);
            }
            if (TransferState.PENDING_CANCEL.equals(this.f7724c.j)) {
                this.f7726e.a(this.f7724c.f7685a, TransferState.CANCELED);
                f7721h.b("Transfer is " + TransferState.CANCELED);
                return false;
            } else if (TransferState.PENDING_PAUSE.equals(this.f7724c.j)) {
                this.f7726e.a(this.f7724c.f7685a, TransferState.PAUSED);
                f7721h.b("Transfer is " + TransferState.PAUSED);
                return false;
            } else {
                for (a aVar4 : this.f7727f.values()) {
                    if (TransferState.WAITING_FOR_NETWORK.equals(aVar4.f7731c)) {
                        f7721h.b("Individual part is WAITING_FOR_NETWORK.");
                        this.f7726e.a(this.f7724c.f7685a, TransferState.WAITING_FOR_NETWORK);
                        return false;
                    }
                }
                try {
                    if (TransferNetworkLossHandler.d() != null && !TransferNetworkLossHandler.d().a()) {
                        f7721h.b("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                        this.f7726e.a(this.f7724c.f7685a, TransferState.WAITING_FOR_NETWORK);
                        return false;
                    }
                } catch (TransferUtilityException e6) {
                    f7721h.d("TransferUtilityException: [" + e6 + "]");
                }
                if (e.a.t.c.a(e5)) {
                    f7721h.b("Transfer is interrupted. " + e5);
                    this.f7726e.a(this.f7724c.f7685a, TransferState.FAILED);
                    return false;
                }
                f7721h.c("Error encountered during multi-part upload: " + this.f7724c.f7685a + " due to " + e5.getMessage(), e5);
                this.f7726e.a(this.f7724c.f7685a, e5);
                this.f7726e.a(this.f7724c.f7685a, TransferState.FAILED);
                return false;
            }
        }
    }

    public final Boolean b() {
        PutObjectRequest a2 = a(this.f7724c);
        e.a.k.b b2 = this.f7726e.b(this.f7724c.f7685a);
        long length = a2.getFile().length();
        k.b(a2);
        a2.setGeneralProgressListener(b2);
        try {
            this.f7723b.a(a2);
            this.f7726e.a(this.f7724c.f7685a, length, length, true);
            this.f7726e.a(this.f7724c.f7685a, TransferState.COMPLETED);
            return true;
        } catch (Exception e2) {
            if (TransferState.PENDING_CANCEL.equals(this.f7724c.j)) {
                this.f7726e.a(this.f7724c.f7685a, TransferState.CANCELED);
                c cVar = f7721h;
                cVar.b("Transfer is " + TransferState.CANCELED);
                return false;
            } else if (TransferState.PENDING_PAUSE.equals(this.f7724c.j)) {
                this.f7726e.a(this.f7724c.f7685a, TransferState.PAUSED);
                c cVar2 = f7721h;
                cVar2.b("Transfer is " + TransferState.PAUSED);
                new e.a.k.a(0L).a(32);
                b2.a(new e.a.k.a(0L));
                return false;
            } else {
                try {
                    if (TransferNetworkLossHandler.d() != null && !TransferNetworkLossHandler.d().a()) {
                        c cVar3 = f7721h;
                        cVar3.b("Thread:[" + Thread.currentThread().getId() + "]: Network wasn't available.");
                        this.f7726e.a(this.f7724c.f7685a, TransferState.WAITING_FOR_NETWORK);
                        f7721h.a("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                        new e.a.k.a(0L).a(32);
                        b2.a(new e.a.k.a(0L));
                        return false;
                    }
                } catch (TransferUtilityException e3) {
                    c cVar4 = f7721h;
                    cVar4.d("TransferUtilityException: [" + e3 + "]");
                }
                if (e.a.t.c.a(e2)) {
                    c cVar5 = f7721h;
                    cVar5.b("Transfer is interrupted. " + e2);
                    this.f7726e.a(this.f7724c.f7685a, TransferState.FAILED);
                    return false;
                }
                c cVar6 = f7721h;
                cVar6.a("Failed to upload: " + this.f7724c.f7685a + " due to " + e2.getMessage());
                this.f7726e.a(this.f7724c.f7685a, e2);
                this.f7726e.a(this.f7724c.f7685a, TransferState.FAILED);
                return false;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Boolean call() throws Exception {
        try {
            if (TransferNetworkLossHandler.d() != null && !TransferNetworkLossHandler.d().a()) {
                f7721h.b("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                this.f7726e.a(this.f7724c.f7685a, TransferState.WAITING_FOR_NETWORK);
                return false;
            }
        } catch (TransferUtilityException e2) {
            c cVar = f7721h;
            cVar.d("TransferUtilityException: [" + e2 + "]");
        }
        this.f7726e.a(this.f7724c.f7685a, TransferState.IN_PROGRESS);
        h hVar = this.f7724c;
        if (hVar.f7687c == 1 && hVar.f7689e == 0) {
            return a();
        }
        if (this.f7724c.f7687c == 0) {
            return b();
        }
        return false;
    }

    public final void b(int i2, String str, String str2, String str3) throws AmazonClientException, AmazonServiceException {
        CompleteMultipartUploadRequest completeMultipartUploadRequest = new CompleteMultipartUploadRequest(str, str2, str3, this.f7725d.g(i2));
        k.a(completeMultipartUploadRequest);
        this.f7723b.a(completeMultipartUploadRequest);
    }

    public final void a(int i2, String str, String str2, String str3) {
        f7721h.b("Aborting the multipart since complete multipart failed.");
        try {
            this.f7723b.a(new AbortMultipartUploadRequest(str, str2, str3));
            c cVar = f7721h;
            cVar.a("Successfully aborted multipart upload: " + i2);
        } catch (AmazonClientException e2) {
            c cVar2 = f7721h;
            cVar2.a("Failed to abort the multipart upload: " + i2, e2);
        }
    }

    public final String a(PutObjectRequest putObjectRequest) {
        InitiateMultipartUploadRequest withTagging = new InitiateMultipartUploadRequest(putObjectRequest.getBucketName(), putObjectRequest.getKey()).withCannedACL(putObjectRequest.getCannedAcl()).withObjectMetadata(putObjectRequest.getMetadata()).withSSEAwsKeyManagementParams(putObjectRequest.getSSEAwsKeyManagementParams()).withTagging(putObjectRequest.getTagging());
        k.a(withTagging);
        return this.f7723b.a(withTagging).a();
    }

    public final PutObjectRequest a(h hVar) {
        File file = new File(hVar.m);
        PutObjectRequest putObjectRequest = new PutObjectRequest(hVar.k, hVar.l, file);
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentLength(file.length());
        String str = hVar.s;
        if (str != null) {
            objectMetadata.setCacheControl(str);
        }
        String str2 = hVar.q;
        if (str2 != null) {
            objectMetadata.setContentDisposition(str2);
        }
        String str3 = hVar.r;
        if (str3 != null) {
            objectMetadata.setContentEncoding(str3);
        }
        String str4 = hVar.p;
        if (str4 != null) {
            objectMetadata.setContentType(str4);
        } else {
            objectMetadata.setContentType(e.a.u.a.g.a.a().a(file));
        }
        String str5 = hVar.t;
        if (str5 != null) {
            putObjectRequest.setStorageClass(str5);
        }
        String str6 = hVar.v;
        if (str6 != null) {
            objectMetadata.setExpirationTimeRuleId(str6);
        }
        String str7 = hVar.w;
        if (str7 != null) {
            objectMetadata.setHttpExpiresDate(new Date(Long.valueOf(str7).longValue()));
        }
        String str8 = hVar.x;
        if (str8 != null) {
            objectMetadata.setSSEAlgorithm(str8);
        }
        Map<String, String> map = hVar.u;
        if (map != null) {
            objectMetadata.setUserMetadata(map);
            String str9 = hVar.u.get("x-amz-tagging");
            if (str9 != null) {
                try {
                    String[] split = str9.split("&");
                    ArrayList arrayList = new ArrayList();
                    for (String str10 : split) {
                        String[] split2 = str10.split("=");
                        arrayList.add(new Tag(split2[0], split2[1]));
                    }
                    putObjectRequest.setTagging(new ObjectTagging(arrayList));
                } catch (Exception e2) {
                    f7721h.c("Error in passing the object tags as request headers.", e2);
                }
            }
            String str11 = hVar.u.get("x-amz-website-redirect-location");
            if (str11 != null) {
                putObjectRequest.setRedirectLocation(str11);
            }
            String str12 = hVar.u.get("x-amz-request-payer");
            if (str12 != null) {
                putObjectRequest.setRequesterPays("requester".equals(str12));
            }
        }
        String str13 = hVar.z;
        if (str13 != null) {
            objectMetadata.setContentMD5(str13);
        }
        String str14 = hVar.y;
        if (str14 != null) {
            putObjectRequest.setSSEAwsKeyManagementParams(new SSEAwsKeyManagementParams(str14));
        }
        putObjectRequest.setMetadata(objectMetadata);
        putObjectRequest.setCannedAcl(a(hVar.A));
        return putObjectRequest;
    }

    public static CannedAccessControlList a(String str) {
        if (str == null) {
            return null;
        }
        return f7722i.get(str);
    }
}
