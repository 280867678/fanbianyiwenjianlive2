package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.event.ProgressListener;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.PersistableTransfer;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.S3ProgressListenerChain */
/* loaded from: classes2.dex */
public class S3ProgressListenerChain extends ProgressListenerChain implements S3ProgressListener {
    public S3ProgressListenerChain(ProgressListener... progressListenerArr) {
        super(progressListenerArr);
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.S3ProgressListener
    /* renamed from: a */
    public void mo64848a(PersistableTransfer persistableTransfer) {
        for (ProgressListener progressListener : m66028a()) {
            if (progressListener instanceof S3ProgressListener) {
                ((S3ProgressListener) progressListener).mo64848a(persistableTransfer);
            }
        }
    }
}
