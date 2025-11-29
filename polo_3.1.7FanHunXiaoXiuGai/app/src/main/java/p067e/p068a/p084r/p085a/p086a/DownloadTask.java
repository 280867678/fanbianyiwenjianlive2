package p067e.p068a.p084r.p085a.p086a;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferNetworkLossHandler;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferStatusUpdater;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferUtilityException;
import com.amazonaws.services.p010s3.model.GetObjectRequest;
import com.amazonaws.services.p010s3.model.S3Object;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.concurrent.Callable;
import p067e.p068a.p070k.ProgressEvent;
import p067e.p068a.p070k.ProgressListener;
import p067e.p068a.p075o.Log;
import p067e.p068a.p088t.RetryUtils;
import p067e.p068a.p089u.p090a.AmazonS3;

/* renamed from: e.a.r.a.a.a */
/* loaded from: classes.dex */
public class DownloadTask implements Callable<Boolean> {

    /* renamed from: e */
    public static final Log f11878e = LogFactory.m21444a(DownloadTask.class);

    /* renamed from: b */
    public final AmazonS3 f11879b;

    /* renamed from: c */
    public final TransferRecord f11880c;

    /* renamed from: d */
    public final TransferStatusUpdater f11881d;

    public DownloadTask(TransferRecord hVar, AmazonS3 aVar, TransferStatusUpdater transferStatusUpdater) {
        this.f11880c = hVar;
        this.f11879b = aVar;
        this.f11881d = transferStatusUpdater;
    }

    /* renamed from: a */
    public final void m10762a(InputStream inputStream, File file) {
        Throwable th;
        SocketTimeoutException e;
        IOException e2;
        BufferedOutputStream bufferedOutputStream;
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, file.length() > 0));
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read != -1) {
                        bufferedOutputStream.write(bArr, 0, read);
                    } else {
                        try {
                            break;
                        } catch (IOException e3) {
                            f11878e.mo10788b("got exception", e3);
                        }
                    }
                }
                bufferedOutputStream.close();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        f11878e.mo10788b("got exception", e4);
                    }
                }
            } catch (SocketTimeoutException e5) {
                e = e5;
                String str = "SocketTimeoutException: Unable to retrieve contents over network: " + e.getMessage();
                f11878e.mo10784d(str);
                throw new AmazonClientException(str, e);
            } catch (IOException e6) {
                e2 = e6;
                throw new AmazonClientException("Unable to store object contents to disk: " + e2.getMessage(), e2);
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream2 = bufferedOutputStream;
                if (bufferedOutputStream2 != null) {
                    try {
                        bufferedOutputStream2.close();
                    } catch (IOException e7) {
                        f11878e.mo10788b("got exception", e7);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e8) {
                        f11878e.mo10788b("got exception", e8);
                    }
                }
                throw th;
            }
        } catch (SocketTimeoutException e9) {
            e = e9;
        } catch (IOException e10) {
            e2 = e10;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Boolean call() {
        try {
            if (TransferNetworkLossHandler.m21424d() != null && !TransferNetworkLossHandler.m21424d().m21430a()) {
                Log cVar = f11878e;
                cVar.mo10789b("Thread:[" + Thread.currentThread().getId() + "]: Network wasn't available.");
                this.f11881d.m21420a(this.f11880c.f11910a, TransferState.WAITING_FOR_NETWORK);
                return false;
            }
        } catch (TransferUtilityException e) {
            Log cVar2 = f11878e;
            cVar2.mo10784d("TransferUtilityException: [" + e + "]");
        }
        this.f11881d.m21420a(this.f11880c.f11910a, TransferState.IN_PROGRESS);
        ProgressListener b = this.f11881d.m21414b(this.f11880c.f11910a);
        try {
            GetObjectRequest getObjectRequest = new GetObjectRequest(this.f11880c.f11920k, this.f11880c.f11921l);
            TransferUtility.m10691b(getObjectRequest);
            File file = new File(this.f11880c.f11922m);
            long length = file.length();
            if (length > 0) {
                f11878e.mo10792a(String.format("Resume transfer %d from %d bytes", Integer.valueOf(this.f11880c.f11910a), Long.valueOf(length)));
                getObjectRequest.setRange(length, -1L);
            }
            getObjectRequest.setGeneralProgressListener(b);
            S3Object a = this.f11879b.mo10635a(getObjectRequest);
            if (a == null) {
                this.f11881d.m21418a(this.f11880c.f11910a, new IllegalStateException("AmazonS3.getObject returns null"));
                this.f11881d.m21420a(this.f11880c.f11910a, TransferState.FAILED);
                return false;
            }
            long instanceLength = a.getObjectMetadata().getInstanceLength();
            this.f11881d.m21421a(this.f11880c.f11910a, length, instanceLength, true);
            m10762a(a.getObjectContent(), file);
            this.f11881d.m21421a(this.f11880c.f11910a, instanceLength, instanceLength, true);
            this.f11881d.m21420a(this.f11880c.f11910a, TransferState.COMPLETED);
            return true;
        } catch (Exception e2) {
            if (TransferState.PENDING_CANCEL.equals(this.f11880c.f11919j)) {
                this.f11881d.m21420a(this.f11880c.f11910a, TransferState.CANCELED);
                Log cVar3 = f11878e;
                cVar3.mo10789b("Transfer is " + TransferState.CANCELED);
                return false;
            } else if (TransferState.PENDING_PAUSE.equals(this.f11880c.f11919j)) {
                this.f11881d.m21420a(this.f11880c.f11910a, TransferState.PAUSED);
                Log cVar4 = f11878e;
                cVar4.mo10789b("Transfer is " + TransferState.PAUSED);
                new ProgressEvent(0L).m10892a(32);
                b.mo10564a(new ProgressEvent(0L));
                return false;
            } else {
                try {
                    if (TransferNetworkLossHandler.m21424d() != null && !TransferNetworkLossHandler.m21424d().m21430a()) {
                        Log cVar5 = f11878e;
                        cVar5.mo10789b("Thread:[" + Thread.currentThread().getId() + "]: Network wasn't available.");
                        this.f11881d.m21420a(this.f11880c.f11910a, TransferState.WAITING_FOR_NETWORK);
                        f11878e.mo10792a("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                        new ProgressEvent(0L).m10892a(32);
                        b.mo10564a(new ProgressEvent(0L));
                        return false;
                    }
                } catch (TransferUtilityException e3) {
                    Log cVar6 = f11878e;
                    cVar6.mo10784d("TransferUtilityException: [" + e3 + "]");
                }
                if (RetryUtils.m10639a(e2)) {
                    Log cVar7 = f11878e;
                    cVar7.mo10789b("Transfer is interrupted. " + e2);
                    this.f11881d.m21420a(this.f11880c.f11910a, TransferState.FAILED);
                    return false;
                }
                Log cVar8 = f11878e;
                cVar8.mo10792a("Failed to download: " + this.f11880c.f11910a + " due to " + e2.getMessage());
                this.f11881d.m21418a(this.f11880c.f11910a, e2);
                this.f11881d.m21420a(this.f11880c.f11910a, TransferState.FAILED);
                return false;
            }
        }
    }
}
