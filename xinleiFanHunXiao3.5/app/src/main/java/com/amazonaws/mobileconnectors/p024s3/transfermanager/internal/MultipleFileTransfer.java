package com.amazonaws.mobileconnectors.p024s3.transfermanager.internal;

import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.p024s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p024s3.transfermanager.TransferProgress;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer */
/* loaded from: classes.dex */
public abstract class MultipleFileTransfer<T extends Transfer> extends AbstractTransfer {
    private AtomicBoolean subTransferStarted = new AtomicBoolean(false);
    protected final Collection<? extends T> subTransfers;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultipleFileTransfer(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, Collection<? extends T> collection) {
        super(str, transferProgress, progressListenerChain);
        this.subTransfers = collection;
    }

    public void collateFinalState() {
        Iterator<? extends T> it2 = this.subTransfers.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            Transfer transfer = (Transfer) it2.next();
            Transfer.TransferState state = transfer.getState();
            Transfer.TransferState transferState = Transfer.TransferState.Failed;
            if (state == transferState) {
                setState(transferState);
                return;
            } else if (transfer.getState() == Transfer.TransferState.Canceled) {
                z = true;
            }
        }
        if (z) {
            setState(Transfer.TransferState.Canceled);
        } else {
            setState(Transfer.TransferState.Completed);
        }
    }

    @Override // com.amazonaws.mobileconnectors.p024s3.transfermanager.internal.AbstractTransfer
    public void setState(Transfer.TransferState transferState) {
        super.setState(transferState);
        int i = C13271.f829x1ed3aa65[transferState.ordinal()];
        if (i == 1) {
            fireProgressEvent(1);
        } else if (i != 2) {
            if (i == 3) {
                fireProgressEvent(4);
            } else if (i == 4) {
                fireProgressEvent(16);
            } else if (i == 5) {
                fireProgressEvent(8);
            }
        } else if (this.subTransferStarted.compareAndSet(false, true)) {
            fireProgressEvent(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C13271 {

        /* renamed from: $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState */
        static final /* synthetic */ int[] f829x1ed3aa65 = new int[Transfer.TransferState.values().length];

        static {
            try {
                f829x1ed3aa65[Transfer.TransferState.Waiting.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f829x1ed3aa65[Transfer.TransferState.InProgress.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f829x1ed3aa65[Transfer.TransferState.Completed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f829x1ed3aa65[Transfer.TransferState.Canceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f829x1ed3aa65[Transfer.TransferState.Failed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }
}
