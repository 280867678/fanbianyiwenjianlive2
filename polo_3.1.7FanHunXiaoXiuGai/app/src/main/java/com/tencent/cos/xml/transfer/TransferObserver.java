package com.tencent.cos.xml.transfer;

/* loaded from: classes2.dex */
public class TransferObserver {
    public final String transferId;
    public TransferListener transferListener;
    public TransferState transferState;

    public TransferObserver(String str) {
        this.transferId = str;
    }

    public String getTransferId() {
        return this.transferId;
    }

    public TransferListener getTransferListener() {
        return this.transferListener;
    }

    public TransferState getTransferState() {
        return this.transferState;
    }

    public void setTransferListener(TransferListener transferListener) {
        this.transferListener = transferListener;
    }

    public void setTransferState(TransferState transferState) {
        this.transferState = transferState;
    }
}
