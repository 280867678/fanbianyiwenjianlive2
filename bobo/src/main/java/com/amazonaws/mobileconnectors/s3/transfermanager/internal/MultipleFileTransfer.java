package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class MultipleFileTransfer<T extends Transfer> extends AbstractTransfer {
    private AtomicBoolean subTransferStarted = new AtomicBoolean(false);
    protected final Collection<? extends T> subTransfers;

    MultipleFileTransfer(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, Collection<? extends T> collection) {
        super(str, transferProgress, progressListenerChain);
        this.subTransfers = collection;
    }

    public void collateFinalState() {
        Iterator<? extends T> it2 = this.subTransfers.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            Transfer transfer = (Transfer) it2.next();
            if (transfer.getState() == Transfer.TransferState.Failed) {
                setState(Transfer.TransferState.Failed);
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

    @Override // com.amazonaws.mobileconnectors.s3.transfermanager.internal.AbstractTransfer
    public void setState(Transfer.TransferState transferState) {
        super.setState(transferState);
        int i = AnonymousClass1.$SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[transferState.ordinal()];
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

    /* access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState = new int[Transfer.TransferState.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0035 */
        static {
            $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[Transfer.TransferState.Waiting.ordinal()] = 1;
            $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[Transfer.TransferState.InProgress.ordinal()] = 2;
            $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[Transfer.TransferState.Completed.ordinal()] = 3;
            $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[Transfer.TransferState.Canceled.ordinal()] = 4;
            $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[Transfer.TransferState.Failed.ordinal()] = 5;
        }
    }
}
