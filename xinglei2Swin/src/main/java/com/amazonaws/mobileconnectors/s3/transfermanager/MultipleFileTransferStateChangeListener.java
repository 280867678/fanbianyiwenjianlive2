package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferStateChangeListener;
import java.util.concurrent.CountDownLatch;

final class MultipleFileTransferStateChangeListener implements TransferStateChangeListener {
    private final CountDownLatch latch;
    private final MultipleFileTransfer<?> multipleFileTransfer;

    public MultipleFileTransferStateChangeListener(CountDownLatch countDownLatch, MultipleFileTransfer<?> multipleFileTransfer) {
        this.latch = countDownLatch;
        this.multipleFileTransfer = multipleFileTransfer;
    }

    public void transferStateChanged(com.amazonaws.mobileconnectors.s3.transfermanager.Transfer r2, com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r1 = this;
        r2 = r1.latch;	 Catch:{ InterruptedException -> 0x0043 }
        r2.await();	 Catch:{ InterruptedException -> 0x0043 }
        r2 = r1.multipleFileTransfer;
        monitor-enter(r2);
        r0 = r1.multipleFileTransfer;	 Catch:{ all -> 0x0040 }
        r0 = r0.getState();	 Catch:{ all -> 0x0040 }
        if (r0 == r3) goto L_0x003e;	 Catch:{ all -> 0x0040 }
    L_0x0010:
        r0 = r1.multipleFileTransfer;	 Catch:{ all -> 0x0040 }
        r0 = r0.isDone();	 Catch:{ all -> 0x0040 }
        if (r0 == 0) goto L_0x0019;	 Catch:{ all -> 0x0040 }
    L_0x0018:
        goto L_0x003e;	 Catch:{ all -> 0x0040 }
    L_0x0019:
        r0 = com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState.InProgress;	 Catch:{ all -> 0x0040 }
        if (r3 != r0) goto L_0x0023;	 Catch:{ all -> 0x0040 }
    L_0x001d:
        r0 = r1.multipleFileTransfer;	 Catch:{ all -> 0x0040 }
        r0.setState(r3);	 Catch:{ all -> 0x0040 }
        goto L_0x003c;	 Catch:{ all -> 0x0040 }
    L_0x0023:
        r3 = r1.multipleFileTransfer;	 Catch:{ all -> 0x0040 }
        r3 = r3.getMonitor();	 Catch:{ all -> 0x0040 }
        r3 = r3.isDone();	 Catch:{ all -> 0x0040 }
        if (r3 == 0) goto L_0x0035;	 Catch:{ all -> 0x0040 }
    L_0x002f:
        r3 = r1.multipleFileTransfer;	 Catch:{ all -> 0x0040 }
        r3.collateFinalState();	 Catch:{ all -> 0x0040 }
        goto L_0x003c;	 Catch:{ all -> 0x0040 }
    L_0x0035:
        r3 = r1.multipleFileTransfer;	 Catch:{ all -> 0x0040 }
        r0 = com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState.InProgress;	 Catch:{ all -> 0x0040 }
        r3.setState(r0);	 Catch:{ all -> 0x0040 }
    L_0x003c:
        monitor-exit(r2);	 Catch:{ all -> 0x0040 }
        return;	 Catch:{ all -> 0x0040 }
    L_0x003e:
        monitor-exit(r2);	 Catch:{ all -> 0x0040 }
        return;	 Catch:{ all -> 0x0040 }
    L_0x0040:
        r3 = move-exception;	 Catch:{ all -> 0x0040 }
        monitor-exit(r2);	 Catch:{ all -> 0x0040 }
        throw r3;
    L_0x0043:
        r2 = new com.amazonaws.AmazonClientException;
        r3 = "Couldn't wait for all downloads to be queued";
        r2.<init>(r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileTransferStateChangeListener.transferStateChanged(com.amazonaws.mobileconnectors.s3.transfermanager.Transfer, com.amazonaws.mobileconnectors.s3.transfermanager.Transfer$TransferState):void");
    }
}
