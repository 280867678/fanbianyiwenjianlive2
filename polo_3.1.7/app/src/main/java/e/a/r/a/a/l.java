package e.a.r.a.a;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtilityException;
import com.amazonaws.services.s3.model.UploadPartRequest;
import e.a.k.b;
import e.a.o.c;
import e.a.r.a.a.m;
import e.a.u.a.f.q;
import java.util.concurrent.Callable;

/* compiled from: UploadPartTask.java */
/* loaded from: classes.dex */
public class l implements Callable<Boolean> {

    /* renamed from: g  reason: collision with root package name */
    public static final c f7712g = LogFactory.a(l.class);

    /* renamed from: b  reason: collision with root package name */
    public final m.a f7713b;

    /* renamed from: c  reason: collision with root package name */
    public final m.b f7714c;

    /* renamed from: d  reason: collision with root package name */
    public final UploadPartRequest f7715d;

    /* renamed from: e  reason: collision with root package name */
    public final e.a.u.a.a f7716e;

    /* renamed from: f  reason: collision with root package name */
    public final d f7717f;

    /* compiled from: UploadPartTask.java */
    /* loaded from: classes.dex */
    public class a implements b {

        /* renamed from: a  reason: collision with root package name */
        public m.b f7718a;

        /* renamed from: b  reason: collision with root package name */
        public long f7719b;

        public a(m.b bVar) {
            this.f7718a = bVar;
        }

        @Override // e.a.k.b
        public void a(e.a.k.a aVar) {
            if (32 == aVar.b()) {
                l.f7712g.b("Reset Event triggered. Resetting the bytesCurrent to 0.");
                this.f7719b = 0L;
            } else {
                this.f7719b += aVar.a();
            }
            this.f7718a.a(l.this.f7715d.getPartNumber(), this.f7719b);
        }
    }

    public l(m.a aVar, m.b bVar, UploadPartRequest uploadPartRequest, e.a.u.a.a aVar2, d dVar) {
        this.f7713b = aVar;
        this.f7714c = bVar;
        this.f7715d = uploadPartRequest;
        this.f7716e = aVar2;
        this.f7717f = dVar;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Boolean call() throws Exception {
        try {
            this.f7713b.f7731c = TransferState.IN_PROGRESS;
            this.f7715d.setGeneralProgressListener(new a(this.f7714c));
            q a2 = this.f7716e.a(this.f7715d);
            this.f7713b.f7731c = TransferState.PART_COMPLETED;
            this.f7717f.a(this.f7715d.getId(), TransferState.PART_COMPLETED);
            this.f7717f.b(this.f7715d.getId(), a2.getETag());
            return true;
        } catch (Exception e2) {
            c cVar = f7712g;
            cVar.d("Upload part interrupted: " + e2);
            new e.a.k.a(0L).a(32);
            this.f7714c.a(new e.a.k.a(0L));
            try {
                if (TransferNetworkLossHandler.d() != null && !TransferNetworkLossHandler.d().a()) {
                    c cVar2 = f7712g;
                    cVar2.b("Thread: [" + Thread.currentThread().getId() + "]: Network wasn't available.");
                    this.f7713b.f7731c = TransferState.WAITING_FOR_NETWORK;
                    this.f7717f.a(this.f7715d.getId(), TransferState.WAITING_FOR_NETWORK);
                    f7712g.b("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                    return false;
                }
            } catch (TransferUtilityException e3) {
                c cVar3 = f7712g;
                cVar3.d("TransferUtilityException: [" + e3 + "]");
            }
            this.f7713b.f7731c = TransferState.FAILED;
            this.f7717f.a(this.f7715d.getId(), TransferState.FAILED);
            f7712g.c("Encountered error uploading part ", e2);
            throw e2;
        }
    }
}
