package com.amazonaws.mobileconnectors.p024s3.transfermanager.internal;

import com.amazonaws.mobileconnectors.p024s3.transfermanager.Transfer;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferStateChangeListener */
/* loaded from: classes.dex */
public interface TransferStateChangeListener {
    void transferStateChanged(Transfer transfer, Transfer.TransferState transferState);
}
