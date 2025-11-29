package p067e.p068a.p084r.p085a.p086a;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferNetworkLossHandler;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferUtilityException;
import com.amazonaws.services.p010s3.model.UploadPartRequest;
import java.util.concurrent.Callable;
import p067e.p068a.p070k.ProgressEvent;
import p067e.p068a.p070k.ProgressListener;
import p067e.p068a.p075o.Log;
import p067e.p068a.p084r.p085a.p086a.UploadTask;
import p067e.p068a.p089u.p090a.AmazonS3;
import p067e.p068a.p089u.p090a.p093f.UploadPartResult;

/* renamed from: e.a.r.a.a.l */
/* loaded from: classes.dex */
public class UploadPartTask implements Callable<Boolean> {

    /* renamed from: g */
    public static final Log f11954g = LogFactory.m21444a(UploadPartTask.class);

    /* renamed from: b */
    public final UploadTask.C3931a f11955b;

    /* renamed from: c */
    public final UploadTask.C3932b f11956c;

    /* renamed from: d */
    public final UploadPartRequest f11957d;

    /* renamed from: e */
    public final AmazonS3 f11958e;

    /* renamed from: f */
    public final TransferDBUtil f11959f;

    /* compiled from: UploadPartTask.java */
    /* renamed from: e.a.r.a.a.l$a */
    /* loaded from: classes.dex */
    public class C3930a implements ProgressListener {

        /* renamed from: a */
        public UploadTask.C3932b f11960a;

        /* renamed from: b */
        public long f11961b;

        public C3930a(UploadTask.C3932b bVar) {
            this.f11960a = bVar;
        }

        @Override // p067e.p068a.p070k.ProgressListener
        /* renamed from: a */
        public void mo10564a(ProgressEvent aVar) {
            if (32 == aVar.m10891b()) {
                UploadPartTask.f11954g.mo10789b("Reset Event triggered. Resetting the bytesCurrent to 0.");
                this.f11961b = 0L;
            } else {
                this.f11961b += aVar.m10893a();
            }
            this.f11960a.m10670a(UploadPartTask.this.f11957d.getPartNumber(), this.f11961b);
        }
    }

    public UploadPartTask(UploadTask.C3931a aVar, UploadTask.C3932b bVar, UploadPartRequest uploadPartRequest, AmazonS3 aVar2, TransferDBUtil dVar) {
        this.f11955b = aVar;
        this.f11956c = bVar;
        this.f11957d = uploadPartRequest;
        this.f11958e = aVar2;
        this.f11959f = dVar;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Boolean call() throws Exception {
        try {
            this.f11955b.f11973c = TransferState.IN_PROGRESS;
            this.f11957d.setGeneralProgressListener(new C3930a(this.f11956c));
            UploadPartResult a = this.f11958e.mo10632a(this.f11957d);
            this.f11955b.f11973c = TransferState.PART_COMPLETED;
            this.f11959f.m10749a(this.f11957d.getId(), TransferState.PART_COMPLETED);
            this.f11959f.m10740b(this.f11957d.getId(), a.getETag());
            return true;
        } catch (Exception e) {
            Log cVar = f11954g;
            cVar.mo10784d("Upload part interrupted: " + e);
            new ProgressEvent(0L).m10892a(32);
            this.f11956c.mo10564a(new ProgressEvent(0L));
            try {
                if (TransferNetworkLossHandler.m21424d() != null && !TransferNetworkLossHandler.m21424d().m21430a()) {
                    Log cVar2 = f11954g;
                    cVar2.mo10789b("Thread: [" + Thread.currentThread().getId() + "]: Network wasn't available.");
                    this.f11955b.f11973c = TransferState.WAITING_FOR_NETWORK;
                    this.f11959f.m10749a(this.f11957d.getId(), TransferState.WAITING_FOR_NETWORK);
                    f11954g.mo10789b("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                    return false;
                }
            } catch (TransferUtilityException e2) {
                Log cVar3 = f11954g;
                cVar3.mo10784d("TransferUtilityException: [" + e2 + "]");
            }
            this.f11955b.f11973c = TransferState.FAILED;
            this.f11959f.m10749a(this.f11957d.getId(), TransferState.FAILED);
            f11954g.mo10785c("Encountered error uploading part ", e);
            throw e;
        }
    }
}
