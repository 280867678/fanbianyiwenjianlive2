package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.mobileconnectors.p091s3.transfermanager.PauseStatus;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferManagerConfiguration;
import com.amazonaws.services.p092s3.model.CopyObjectRequest;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import java.io.File;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferManagerUtils */
/* loaded from: classes2.dex */
public class TransferManagerUtils {
    /* renamed from: a */
    public static ThreadPoolExecutor m64846a() {
        return (ThreadPoolExecutor) Executors.newFixedThreadPool(10, new ThreadFactory() { // from class: com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferManagerUtils.1

            /* renamed from: a */
            private int f7467a = 1;

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                StringBuilder sb = new StringBuilder();
                sb.append("s3-transfer-manager-worker-");
                int i = this.f7467a;
                this.f7467a = i + 1;
                sb.append(i);
                thread.setName(sb.toString());
                return thread;
            }
        });
    }

    /* renamed from: a */
    public static boolean m64841a(PutObjectRequest putObjectRequest, boolean z) {
        return !z && m64840b(putObjectRequest) != null;
    }

    /* renamed from: a */
    public static long m64843a(PutObjectRequest putObjectRequest) {
        File b = m64840b(putObjectRequest);
        if (b != null) {
            return b.length();
        }
        if (putObjectRequest.getInputStream() == null || putObjectRequest.getMetadata().getContentLength() <= 0) {
            return -1L;
        }
        return putObjectRequest.getMetadata().getContentLength();
    }

    /* renamed from: a */
    public static long m64842a(PutObjectRequest putObjectRequest, TransferManagerConfiguration transferManagerConfiguration) {
        double a = m64843a(putObjectRequest);
        Double.isNaN(a);
        return (long) Math.max(Math.ceil(a / 10000.0d), transferManagerConfiguration.m64929a());
    }

    /* renamed from: b */
    public static boolean m64839b(PutObjectRequest putObjectRequest, TransferManagerConfiguration transferManagerConfiguration) {
        return m64843a(putObjectRequest) > transferManagerConfiguration.m64927b();
    }

    /* renamed from: b */
    public static File m64840b(PutObjectRequest putObjectRequest) {
        if (putObjectRequest.getFile() != null) {
            return putObjectRequest.getFile();
        }
        return null;
    }

    /* renamed from: a */
    public static long m64844a(CopyObjectRequest copyObjectRequest, TransferManagerConfiguration transferManagerConfiguration, long j) {
        double d = j;
        Double.isNaN(d);
        return (long) Math.max(Math.ceil(d / 10000.0d), transferManagerConfiguration.m64925c());
    }

    /* renamed from: a */
    public static PauseStatus m64845a(Transfer.TransferState transferState, boolean z) {
        if (z) {
            if (transferState == Transfer.TransferState.Waiting) {
                return PauseStatus.CANCELLED_BEFORE_START;
            }
            if (transferState == Transfer.TransferState.InProgress) {
                return PauseStatus.CANCELLED;
            }
        }
        if (transferState == Transfer.TransferState.Waiting) {
            return PauseStatus.NOT_STARTED;
        }
        return PauseStatus.NO_EFFECT;
    }
}
