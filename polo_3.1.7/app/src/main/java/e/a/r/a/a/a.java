package e.a.r.a.a;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtilityException;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import e.a.k.b;
import e.a.o.c;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.concurrent.Callable;

/* compiled from: DownloadTask.java */
/* loaded from: classes.dex */
public class a implements Callable<Boolean> {

    /* renamed from: e  reason: collision with root package name */
    public static final c f7658e = LogFactory.a(a.class);

    /* renamed from: b  reason: collision with root package name */
    public final e.a.u.a.a f7659b;

    /* renamed from: c  reason: collision with root package name */
    public final h f7660c;

    /* renamed from: d  reason: collision with root package name */
    public final TransferStatusUpdater f7661d;

    public a(h hVar, e.a.u.a.a aVar, TransferStatusUpdater transferStatusUpdater) {
        this.f7660c = hVar;
        this.f7659b = aVar;
        this.f7661d = transferStatusUpdater;
    }

    public final void a(InputStream inputStream, File file) {
        Throwable th;
        SocketTimeoutException e2;
        IOException e3;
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
                        } catch (IOException e4) {
                            f7658e.b("got exception", e4);
                        }
                    }
                }
                bufferedOutputStream.close();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e5) {
                        f7658e.b("got exception", e5);
                    }
                }
            } catch (SocketTimeoutException e6) {
                e2 = e6;
                String str = "SocketTimeoutException: Unable to retrieve contents over network: " + e2.getMessage();
                f7658e.d(str);
                throw new AmazonClientException(str, e2);
            } catch (IOException e7) {
                e3 = e7;
                throw new AmazonClientException("Unable to store object contents to disk: " + e3.getMessage(), e3);
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream2 = bufferedOutputStream;
                if (bufferedOutputStream2 != null) {
                    try {
                        bufferedOutputStream2.close();
                    } catch (IOException e8) {
                        f7658e.b("got exception", e8);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e9) {
                        f7658e.b("got exception", e9);
                    }
                }
                throw th;
            }
        } catch (SocketTimeoutException e10) {
            e2 = e10;
        } catch (IOException e11) {
            e3 = e11;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Boolean call() {
        try {
            if (TransferNetworkLossHandler.d() != null && !TransferNetworkLossHandler.d().a()) {
                c cVar = f7658e;
                cVar.b("Thread:[" + Thread.currentThread().getId() + "]: Network wasn't available.");
                this.f7661d.a(this.f7660c.f7685a, TransferState.WAITING_FOR_NETWORK);
                return false;
            }
        } catch (TransferUtilityException e2) {
            c cVar2 = f7658e;
            cVar2.d("TransferUtilityException: [" + e2 + "]");
        }
        this.f7661d.a(this.f7660c.f7685a, TransferState.IN_PROGRESS);
        b b2 = this.f7661d.b(this.f7660c.f7685a);
        try {
            GetObjectRequest getObjectRequest = new GetObjectRequest(this.f7660c.k, this.f7660c.l);
            k.b(getObjectRequest);
            File file = new File(this.f7660c.m);
            long length = file.length();
            if (length > 0) {
                f7658e.a(String.format("Resume transfer %d from %d bytes", Integer.valueOf(this.f7660c.f7685a), Long.valueOf(length)));
                getObjectRequest.setRange(length, -1L);
            }
            getObjectRequest.setGeneralProgressListener(b2);
            S3Object a2 = this.f7659b.a(getObjectRequest);
            if (a2 == null) {
                this.f7661d.a(this.f7660c.f7685a, new IllegalStateException("AmazonS3.getObject returns null"));
                this.f7661d.a(this.f7660c.f7685a, TransferState.FAILED);
                return false;
            }
            long instanceLength = a2.getObjectMetadata().getInstanceLength();
            this.f7661d.a(this.f7660c.f7685a, length, instanceLength, true);
            a(a2.getObjectContent(), file);
            this.f7661d.a(this.f7660c.f7685a, instanceLength, instanceLength, true);
            this.f7661d.a(this.f7660c.f7685a, TransferState.COMPLETED);
            return true;
        } catch (Exception e3) {
            if (TransferState.PENDING_CANCEL.equals(this.f7660c.j)) {
                this.f7661d.a(this.f7660c.f7685a, TransferState.CANCELED);
                c cVar3 = f7658e;
                cVar3.b("Transfer is " + TransferState.CANCELED);
                return false;
            } else if (TransferState.PENDING_PAUSE.equals(this.f7660c.j)) {
                this.f7661d.a(this.f7660c.f7685a, TransferState.PAUSED);
                c cVar4 = f7658e;
                cVar4.b("Transfer is " + TransferState.PAUSED);
                new e.a.k.a(0L).a(32);
                b2.a(new e.a.k.a(0L));
                return false;
            } else {
                try {
                    if (TransferNetworkLossHandler.d() != null && !TransferNetworkLossHandler.d().a()) {
                        c cVar5 = f7658e;
                        cVar5.b("Thread:[" + Thread.currentThread().getId() + "]: Network wasn't available.");
                        this.f7661d.a(this.f7660c.f7685a, TransferState.WAITING_FOR_NETWORK);
                        f7658e.a("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                        new e.a.k.a(0L).a(32);
                        b2.a(new e.a.k.a(0L));
                        return false;
                    }
                } catch (TransferUtilityException e4) {
                    c cVar6 = f7658e;
                    cVar6.d("TransferUtilityException: [" + e4 + "]");
                }
                if (e.a.t.c.a(e3)) {
                    c cVar7 = f7658e;
                    cVar7.b("Transfer is interrupted. " + e3);
                    this.f7661d.a(this.f7660c.f7685a, TransferState.FAILED);
                    return false;
                }
                c cVar8 = f7658e;
                cVar8.a("Failed to download: " + this.f7660c.f7685a + " due to " + e3.getMessage());
                this.f7661d.a(this.f7660c.f7685a, e3);
                this.f7661d.a(this.f7660c.f7685a, TransferState.FAILED);
                return false;
            }
        }
    }
}
