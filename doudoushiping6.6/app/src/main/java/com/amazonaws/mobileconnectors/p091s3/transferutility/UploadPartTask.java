package com.amazonaws.mobileconnectors.p091s3.transferutility;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p091s3.transferutility.UploadTask;
import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.services.p092s3.model.UploadPartResult;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.UploadPartTask */
/* loaded from: classes2.dex */
public class UploadPartTask implements Callable<Boolean> {

    /* renamed from: a */
    private static final Log f7708a = LogFactory.m65837a(UploadPartTask.class);

    /* renamed from: b */
    private final UploadTask.UploadPartTaskMetadata f7709b;

    /* renamed from: c */
    private final UploadTask.UploadTaskProgressListener f7710c;

    /* renamed from: d */
    private final UploadPartRequest f7711d;

    /* renamed from: e */
    private final AmazonS3 f7712e;

    /* renamed from: f */
    private final TransferDBUtil f7713f;

    public UploadPartTask(UploadTask.UploadPartTaskMetadata uploadPartTaskMetadata, UploadTask.UploadTaskProgressListener uploadTaskProgressListener, UploadPartRequest uploadPartRequest, AmazonS3 amazonS3, TransferDBUtil transferDBUtil) {
        this.f7709b = uploadPartTaskMetadata;
        this.f7710c = uploadTaskProgressListener;
        this.f7711d = uploadPartRequest;
        this.f7712e = amazonS3;
        this.f7713f = transferDBUtil;
    }

    /* renamed from: a */
    public Boolean call() throws Exception {
        try {
            this.f7709b.f7731d = TransferState.IN_PROGRESS;
            this.f7711d.setGeneralProgressListener(new UploadPartTaskProgressListener(this.f7710c));
            UploadPartResult a = this.f7712e.mo63275a(this.f7711d);
            this.f7709b.f7731d = TransferState.PART_COMPLETED;
            this.f7713f.m64753a(this.f7711d.getId(), TransferState.PART_COMPLETED);
            this.f7713f.m64734b(this.f7711d.getId(), a.m62404b());
            return true;
        } catch (Exception e) {
            Log log = f7708a;
            log.mo65841e("Upload part interrupted: " + e);
            new ProgressEvent(0L).m66038a(32);
            this.f7710c.progressChanged(new ProgressEvent(0L));
            try {
                if (TransferNetworkLossHandler.m64719a() != null && !TransferNetworkLossHandler.m64719a().m64716b()) {
                    Log log2 = f7708a;
                    log2.mo65847c("Thread: [" + Thread.currentThread().getId() + "]: Network wasn't available.");
                    this.f7709b.f7731d = TransferState.WAITING_FOR_NETWORK;
                    this.f7713f.m64753a(this.f7711d.getId(), TransferState.WAITING_FOR_NETWORK);
                    f7708a.mo65847c("Network Connection Interrupted: Moving the TransferState to WAITING_FOR_NETWORK");
                    return false;
                }
            } catch (TransferUtilityException e2) {
                Log log3 = f7708a;
                log3.mo65841e("TransferUtilityException: [" + e2 + "]");
            }
            this.f7709b.f7731d = TransferState.FAILED;
            this.f7713f.m64753a(this.f7711d.getId(), TransferState.FAILED);
            f7708a.mo65840e("Encountered error uploading part ", e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.UploadPartTask$UploadPartTaskProgressListener */
    /* loaded from: classes2.dex */
    public class UploadPartTaskProgressListener implements ProgressListener {

        /* renamed from: b */
        private UploadTask.UploadTaskProgressListener f7715b;

        /* renamed from: c */
        private long f7716c;

        public UploadPartTaskProgressListener(UploadTask.UploadTaskProgressListener uploadTaskProgressListener) {
            this.f7715b = uploadTaskProgressListener;
        }

        @Override // com.amazonaws.event.ProgressListener
        public void progressChanged(ProgressEvent progressEvent) {
            if (32 == progressEvent.m66036b()) {
                UploadPartTask.f7708a.mo65847c("Reset Event triggered. Resetting the bytesCurrent to 0.");
                this.f7716c = 0L;
            } else {
                this.f7716c += progressEvent.m66039a();
            }
            this.f7715b.m64601a(UploadPartTask.this.f7711d.getPartNumber(), this.f7716c);
        }
    }
}
