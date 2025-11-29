package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class MultipleFileTransfer<T extends Transfer> extends AbstractTransfer {
    private AtomicBoolean subTransferStarted = new AtomicBoolean(null);
    protected final Collection<? extends T> subTransfers;

    /* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState = new int[TransferState.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState = r0;
            r0 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState.Waiting;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState.InProgress;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState.Completed;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState.Canceled;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState.Failed;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer.1.<clinit>():void");
        }
    }

    MultipleFileTransfer(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, Collection<? extends T> collection) {
        super(str, transferProgress, progressListenerChain);
        this.subTransfers = collection;
    }

    public void collateFinalState() {
        Object obj = null;
        for (Transfer transfer : this.subTransfers) {
            TransferState state = transfer.getState();
            TransferState transferState = TransferState.Failed;
            if (state == transferState) {
                setState(transferState);
                return;
            } else if (transfer.getState() == TransferState.Canceled) {
                obj = 1;
            }
        }
        if (obj != null) {
            setState(TransferState.Canceled);
        } else {
            setState(TransferState.Completed);
        }
    }

    public void setState(TransferState transferState) {
        super.setState(transferState);
        transferState = AnonymousClass1.$SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[transferState.ordinal()];
        if (transferState == 1) {
            fireProgressEvent(1);
        } else if (transferState != 2) {
            if (transferState == 3) {
                fireProgressEvent(4);
            } else if (transferState == 4) {
                fireProgressEvent(16);
            } else if (transferState == 5) {
                fireProgressEvent(8);
            }
        } else if (this.subTransferStarted.compareAndSet(false, true) != null) {
            fireProgressEvent(2);
        }
    }
}
