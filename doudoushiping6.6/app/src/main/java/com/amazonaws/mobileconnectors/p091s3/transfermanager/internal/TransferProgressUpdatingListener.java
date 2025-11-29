package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferProgress;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferProgressUpdatingListener */
/* loaded from: classes2.dex */
public class TransferProgressUpdatingListener implements ProgressListener {

    /* renamed from: a */
    private final TransferProgress f7468a;

    public TransferProgressUpdatingListener(TransferProgress transferProgress) {
        this.f7468a = transferProgress;
    }

    @Override // com.amazonaws.event.ProgressListener
    public void progressChanged(ProgressEvent progressEvent) {
        long a = progressEvent.m66039a();
        if (a != 0) {
            this.f7468a.m64920a(a);
        }
    }
}
