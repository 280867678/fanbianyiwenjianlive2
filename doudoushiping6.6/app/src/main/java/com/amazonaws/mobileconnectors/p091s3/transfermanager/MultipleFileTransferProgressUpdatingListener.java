package com.amazonaws.mobileconnectors.p091s3.transfermanager;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferProgressUpdatingListener;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileTransferProgressUpdatingListener */
/* loaded from: classes2.dex */
final class MultipleFileTransferProgressUpdatingListener extends TransferProgressUpdatingListener {

    /* renamed from: a */
    private final ProgressListenerChain f7360a;

    public MultipleFileTransferProgressUpdatingListener(TransferProgress transferProgress, ProgressListenerChain progressListenerChain) {
        super(transferProgress);
        this.f7360a = progressListenerChain;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferProgressUpdatingListener, com.amazonaws.event.ProgressListener
    public void progressChanged(ProgressEvent progressEvent) {
        super.progressChanged(progressEvent);
        this.f7360a.progressChanged(progressEvent);
    }
}
