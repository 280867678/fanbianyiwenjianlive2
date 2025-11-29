package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;

@Deprecated
public final class TransferProgress {
    private static final Log log = LogFactory.getLog(TransferProgress.class);
    protected volatile long bytesTransferred = 0;
    protected volatile long totalBytesToTransfer = -1;

    @Deprecated
    public long getBytesTransfered() {
        return getBytesTransferred();
    }

    public long getBytesTransferred() {
        return this.bytesTransferred;
    }

    public long getTotalBytesToTransfer() {
        return this.totalBytesToTransfer;
    }

    @Deprecated
    public synchronized double getPercentTransfered() {
        return getPercentTransferred();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized double getPercentTransferred() {
        /*
        r5 = this;
        monitor-enter(r5);
        r0 = r5.getBytesTransferred();	 Catch:{ all -> 0x002b }
        r2 = 0;
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 >= 0) goto L_0x000f;
    L_0x000b:
        r0 = 0;
        monitor-exit(r5);
        return r0;
    L_0x000f:
        r0 = r5.totalBytesToTransfer;	 Catch:{ all -> 0x002b }
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 >= 0) goto L_0x0018;
    L_0x0015:
        r0 = -4616189618054758400; // 0xbff0000000000000 float:0.0 double:-1.0;
        goto L_0x0029;
    L_0x0018:
        r0 = r5.bytesTransferred;	 Catch:{ all -> 0x002b }
        r0 = (double) r0;	 Catch:{ all -> 0x002b }
        r2 = r5.totalBytesToTransfer;	 Catch:{ all -> 0x002b }
        r2 = (double) r2;
        java.lang.Double.isNaN(r0);
        java.lang.Double.isNaN(r2);
        r0 = r0 / r2;
        r2 = 4636737291354636288; // 0x4059000000000000 float:0.0 double:100.0;
        r0 = r0 * r2;
    L_0x0029:
        monitor-exit(r5);
        return r0;
    L_0x002b:
        r0 = move-exception;
        monitor-exit(r5);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress.getPercentTransferred():double");
    }

    public synchronized void updateProgress(long j) {
        this.bytesTransferred += j;
        if (this.totalBytesToTransfer > -1 && this.bytesTransferred > this.totalBytesToTransfer) {
            this.bytesTransferred = this.totalBytesToTransfer;
            if (log.isDebugEnabled()) {
                Log log = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Number of bytes transfered is more than the actual total bytes to transfer. Total number of bytes to Transfer : ");
                stringBuilder.append(this.totalBytesToTransfer);
                stringBuilder.append(". Bytes Transferred : ");
                stringBuilder.append(this.bytesTransferred + j);
                log.debug(stringBuilder.toString());
            }
        }
    }

    public void setTotalBytesToTransfer(long j) {
        this.totalBytesToTransfer = j;
    }
}
