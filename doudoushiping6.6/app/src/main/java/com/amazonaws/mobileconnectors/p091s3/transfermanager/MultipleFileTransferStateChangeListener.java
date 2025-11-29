package com.amazonaws.mobileconnectors.p091s3.transfermanager;

import com.amazonaws.AmazonClientException;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.MultipleFileTransfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferStateChangeListener;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileTransferStateChangeListener */
/* loaded from: classes2.dex */
final class MultipleFileTransferStateChangeListener implements TransferStateChangeListener {

    /* renamed from: a */
    private final CountDownLatch f7361a;

    /* renamed from: b */
    private final MultipleFileTransfer<?> f7362b;

    public MultipleFileTransferStateChangeListener(CountDownLatch countDownLatch, MultipleFileTransfer<?> multipleFileTransfer) {
        this.f7361a = countDownLatch;
        this.f7362b = multipleFileTransfer;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferStateChangeListener
    /* renamed from: a */
    public void mo64838a(Transfer transfer, Transfer.TransferState transferState) {
        try {
            this.f7361a.await();
            synchronized (this.f7362b) {
                if (this.f7362b.mo64900j() != transferState && !this.f7362b.mo64903f()) {
                    if (transferState == Transfer.TransferState.InProgress) {
                        this.f7362b.mo64856a(transferState);
                    } else if (this.f7362b.m64898l().mo64808b()) {
                        this.f7362b.m64855d();
                    } else {
                        this.f7362b.mo64856a(Transfer.TransferState.InProgress);
                    }
                }
            }
        } catch (InterruptedException unused) {
            throw new AmazonClientException("Couldn't wait for all downloads to be queued");
        }
    }
}
