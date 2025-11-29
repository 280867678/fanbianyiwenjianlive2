package com.amazonaws.mobileconnectors.p091s3.transferutility;

import com.amazonaws.AmazonClientException;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.retry.RetryUtils;
import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.S3Object;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.DownloadTask */
/* loaded from: classes2.dex */
public class DownloadTask implements Callable<Boolean> {

    /* renamed from: a */
    private static final Log f7518a = LogFactory.m65837a(DownloadTask.class);

    /* renamed from: b */
    private static final int f7519b = 16384;

    /* renamed from: c */
    private final AmazonS3 f7520c;

    /* renamed from: d */
    private final TransferRecord f7521d;

    /* renamed from: e */
    private final TransferStatusUpdater f7522e;

    public DownloadTask(TransferRecord transferRecord, AmazonS3 amazonS3, TransferStatusUpdater transferStatusUpdater) {
        this.f7521d = transferRecord;
        this.f7520c = amazonS3;
        this.f7522e = transferStatusUpdater;
    }

    /* renamed from: a */
    public Boolean call() {
        try {
            if (TransferNetworkLossHandler.m64719a() != null && !TransferNetworkLossHandler.m64719a().m64716b()) {
                Log log = f7518a;
                log.mo65847c("Thread:[" + Thread.currentThread().getId() + "]: Network wasn't available.");
                this.f7522e.m64680a(this.f7521d.f7577a, TransferState.WAITING_FOR_NETWORK);
                return false;
            }
        } catch (TransferUtilityException e) {
            Log log2 = f7518a;
            log2.mo65841e("TransferUtilityException: [" + e + "]");
        }
        this.f7522e.m64680a(this.f7521d.f7577a, TransferState.IN_PROGRESS);
        ProgressListener d = this.f7522e.m64671d(this.f7521d.f7577a);
        try {
            GetObjectRequest getObjectRequest = new GetObjectRequest(this.f7521d.f7592p, this.f7521d.f7593q);
            TransferUtility.m64656a(getObjectRequest);
            File file = new File(this.f7521d.f7595s);
            long length = file.length();
            if (length > 0) {
                f7518a.mo65850b(String.format("Resume transfer %d from %d bytes", Integer.valueOf(this.f7521d.f7577a), Long.valueOf(length)));
                getObjectRequest.setRange(length, -1L);
            }
            getObjectRequest.setGeneralProgressListener(d);
            S3Object a = this.f7520c.mo63279a(getObjectRequest);
            if (a == null) {
                this.f7522e.m64679a(this.f7521d.f7577a, new IllegalStateException("AmazonS3.getObject returns null"));
                this.f7522e.m64680a(this.f7521d.f7577a, TransferState.FAILED);
                return false;
            }
            long instanceLength = a.getObjectMetadata().getInstanceLength();
            this.f7522e.m64682a(this.f7521d.f7577a, length, instanceLength, true);
            m64772a(a.getObjectContent(), file);
            this.f7522e.m64682a(this.f7521d.f7577a, instanceLength, instanceLength, true);
            this.f7522e.m64680a(this.f7521d.f7577a, TransferState.COMPLETED);
            return true;
        } catch (Exception e2) {
            if (TransferState.PENDING_CANCEL.equals(this.f7521d.f7591o)) {
                this.f7522e.m64680a(this.f7521d.f7577a, TransferState.CANCELED);
                Log log3 = f7518a;
                log3.mo65847c("Transfer is " + TransferState.CANCELED);
                return false;
            } else if (TransferState.PENDING_PAUSE.equals(this.f7521d.f7591o)) {
                this.f7522e.m64680a(this.f7521d.f7577a, TransferState.PAUSED);
                Log log4 = f7518a;
                log4.mo65847c("Transfer is " + TransferState.PAUSED);
                new ProgressEvent(0L).m66038a(32);
                d.progressChanged(new ProgressEvent(0L));
                return false;
            } else {
                try {
                    if (TransferNetworkLossHandler.m64719a() != null && !TransferNetworkLossHandler.m64719a().m64716b()) {
                        Log log5 = f7518a;
                        log5.mo65847c("Thread:[" + Thread.currentThread().getId() + "]: Network wasn't available.");
                        this.f7522e.m64680a(this.f7521d.f7577a, TransferState.WAITING_FOR_NETWORK);
                        f7518a.mo65850b("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                        new ProgressEvent(0L).m66038a(32);
                        d.progressChanged(new ProgressEvent(0L));
                        return false;
                    }
                } catch (TransferUtilityException e3) {
                    Log log6 = f7518a;
                    log6.mo65841e("TransferUtilityException: [" + e3 + "]");
                }
                if (RetryUtils.m64554a(e2)) {
                    Log log7 = f7518a;
                    log7.mo65847c("Transfer is interrupted. " + e2);
                    this.f7522e.m64680a(this.f7521d.f7577a, TransferState.FAILED);
                    return false;
                }
                Log log8 = f7518a;
                log8.mo65850b("Failed to download: " + this.f7521d.f7577a + " due to " + e2.getMessage());
                this.f7522e.m64679a(this.f7521d.f7577a, e2);
                this.f7522e.m64680a(this.f7521d.f7577a, TransferState.FAILED);
                return false;
            }
        }
    }

    /* renamed from: a */
    private void m64772a(InputStream inputStream, File file) {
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
                            f7518a.mo65843d("got exception", e3);
                        }
                    }
                }
                bufferedOutputStream.close();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        f7518a.mo65843d("got exception", e4);
                    }
                }
            } catch (SocketTimeoutException e5) {
                e = e5;
                String str = "SocketTimeoutException: Unable to retrieve contents over network: " + e.getMessage();
                f7518a.mo65841e(str);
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
                        f7518a.mo65843d("got exception", e7);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e8) {
                        f7518a.mo65843d("got exception", e8);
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
}
