package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

class TransferStatusUpdater {
    static final Map<Integer, List<TransferListener>> LISTENERS = new ConcurrentHashMap<Integer, List<TransferListener>>() {
    };
    private static final Log LOGGER = LogFactory.getLog(TransferStatusUpdater.class);
    private static final HashSet<TransferState> STATES_NOT_TO_NOTIFY = new HashSet(Arrays.asList(new TransferState[]{TransferState.PART_COMPLETED, TransferState.PENDING_CANCEL, TransferState.PENDING_PAUSE, TransferState.PENDING_NETWORK_DISCONNECT}));
    private static TransferDBUtil dbUtil;
    private static TransferStatusUpdater transferStatusUpdater;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final Map<Integer, TransferRecord> transfers = new ConcurrentHashMap();

    private class TransferProgressListener implements ProgressListener {
        private long bytesTransferredSoFar;
        private final TransferRecord transfer;

        public TransferProgressListener(TransferRecord transferRecord) {
            this.transfer = transferRecord;
        }

        public synchronized void progressChanged(ProgressEvent progressEvent) {
            if (32 == progressEvent.getEventCode()) {
                TransferStatusUpdater.LOGGER.info("Reset Event triggered. Resetting the bytesCurrent to 0.");
                this.bytesTransferredSoFar = 0;
            } else {
                this.bytesTransferredSoFar += progressEvent.getBytesTransferred();
                if (this.bytesTransferredSoFar > this.transfer.bytesCurrent) {
                    this.transfer.bytesCurrent = this.bytesTransferredSoFar;
                    TransferStatusUpdater.this.updateProgress(this.transfer.id, this.transfer.bytesCurrent, this.transfer.bytesTotal, true);
                }
            }
        }
    }

    TransferStatusUpdater(TransferDBUtil transferDBUtil) {
        dbUtil = transferDBUtil;
    }

    public static synchronized TransferStatusUpdater getInstance(Context context) {
        synchronized (TransferStatusUpdater.class) {
            if (transferStatusUpdater == null) {
                dbUtil = new TransferDBUtil(context);
                transferStatusUpdater = new TransferStatusUpdater(dbUtil);
            }
            context = transferStatusUpdater;
        }
        return context;
    }

    synchronized Map<Integer, TransferRecord> getTransfers() {
        return Collections.unmodifiableMap(this.transfers);
    }

    synchronized void addTransfer(TransferRecord transferRecord) {
        this.transfers.put(Integer.valueOf(transferRecord.id), transferRecord);
    }

    synchronized TransferRecord getTransfer(int i) {
        return (TransferRecord) this.transfers.get(Integer.valueOf(i));
    }

    synchronized void removeTransfer(int i) {
        synchronized (LISTENERS) {
            LISTENERS.remove(Integer.valueOf(i));
        }
        this.transfers.remove(Integer.valueOf(i));
    }

    synchronized void removeTransferRecordFromDB(int i) {
        S3ClientReference.remove(Integer.valueOf(i));
        dbUtil.deleteTransferRecords(i);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    synchronized void updateState(final int r7, final com.amazonaws.mobileconnectors.s3.transferutility.TransferState r8) {
        /*
        r6 = this;
        monitor-enter(r6);
        r0 = STATES_NOT_TO_NOTIFY;	 Catch:{ all -> 0x00c1 }
        r0 = r0.contains(r8);	 Catch:{ all -> 0x00c1 }
        r1 = r6.transfers;	 Catch:{ all -> 0x00c1 }
        r2 = java.lang.Integer.valueOf(r7);	 Catch:{ all -> 0x00c1 }
        r1 = r1.get(r2);	 Catch:{ all -> 0x00c1 }
        r1 = (com.amazonaws.mobileconnectors.s3.transferutility.TransferRecord) r1;	 Catch:{ all -> 0x00c1 }
        if (r1 != 0) goto L_0x0034;
    L_0x0015:
        r1 = dbUtil;	 Catch:{ all -> 0x00c1 }
        r1 = r1.updateState(r7, r8);	 Catch:{ all -> 0x00c1 }
        if (r1 != 0) goto L_0x005b;
    L_0x001d:
        r1 = LOGGER;	 Catch:{ all -> 0x00c1 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00c1 }
        r2.<init>();	 Catch:{ all -> 0x00c1 }
        r3 = "Failed to update the status of transfer ";
        r2.append(r3);	 Catch:{ all -> 0x00c1 }
        r2.append(r7);	 Catch:{ all -> 0x00c1 }
        r2 = r2.toString();	 Catch:{ all -> 0x00c1 }
        r1.warn(r2);	 Catch:{ all -> 0x00c1 }
        goto L_0x005b;
    L_0x0034:
        r2 = r1.state;	 Catch:{ all -> 0x00c1 }
        r2 = r8.equals(r2);	 Catch:{ all -> 0x00c1 }
        r0 = r0 | r2;
        r1.state = r8;	 Catch:{ all -> 0x00c1 }
        r2 = dbUtil;	 Catch:{ all -> 0x00c1 }
        r1 = r2.updateTransferRecord(r1);	 Catch:{ all -> 0x00c1 }
        if (r1 != 0) goto L_0x005b;
    L_0x0045:
        r1 = LOGGER;	 Catch:{ all -> 0x00c1 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00c1 }
        r2.<init>();	 Catch:{ all -> 0x00c1 }
        r3 = "Failed to update the status of transfer ";
        r2.append(r3);	 Catch:{ all -> 0x00c1 }
        r2.append(r7);	 Catch:{ all -> 0x00c1 }
        r2 = r2.toString();	 Catch:{ all -> 0x00c1 }
        r1.warn(r2);	 Catch:{ all -> 0x00c1 }
    L_0x005b:
        if (r0 == 0) goto L_0x005f;
    L_0x005d:
        monitor-exit(r6);
        return;
    L_0x005f:
        r0 = com.amazonaws.mobileconnectors.s3.transferutility.TransferState.COMPLETED;	 Catch:{ all -> 0x00c1 }
        r0 = r0.equals(r8);	 Catch:{ all -> 0x00c1 }
        if (r0 == 0) goto L_0x006a;
    L_0x0067:
        r6.removeTransferRecordFromDB(r7);	 Catch:{ all -> 0x00c1 }
    L_0x006a:
        r0 = LISTENERS;	 Catch:{ all -> 0x00c1 }
        monitor-enter(r0);	 Catch:{ all -> 0x00c1 }
        r1 = LISTENERS;	 Catch:{ all -> 0x00be }
        r2 = java.lang.Integer.valueOf(r7);	 Catch:{ all -> 0x00be }
        r1 = r1.get(r2);	 Catch:{ all -> 0x00be }
        r1 = (java.util.List) r1;	 Catch:{ all -> 0x00be }
        if (r1 == 0) goto L_0x00bb;
    L_0x007b:
        r2 = r1.isEmpty();	 Catch:{ all -> 0x00be }
        if (r2 == 0) goto L_0x0082;
    L_0x0081:
        goto L_0x00bb;
    L_0x0082:
        r2 = r1.iterator();	 Catch:{ all -> 0x00be }
    L_0x0086:
        r3 = r2.hasNext();	 Catch:{ all -> 0x00be }
        if (r3 == 0) goto L_0x009d;
    L_0x008c:
        r3 = r2.next();	 Catch:{ all -> 0x00be }
        r3 = (com.amazonaws.mobileconnectors.s3.transferutility.TransferListener) r3;	 Catch:{ all -> 0x00be }
        r4 = r6.mainHandler;	 Catch:{ all -> 0x00be }
        r5 = new com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater$2;	 Catch:{ all -> 0x00be }
        r5.<init>(r3, r7, r8);	 Catch:{ all -> 0x00be }
        r4.post(r5);	 Catch:{ all -> 0x00be }
        goto L_0x0086;
    L_0x009d:
        r7 = com.amazonaws.mobileconnectors.s3.transferutility.TransferState.COMPLETED;	 Catch:{ all -> 0x00be }
        r7 = r7.equals(r8);	 Catch:{ all -> 0x00be }
        if (r7 != 0) goto L_0x00b5;
    L_0x00a5:
        r7 = com.amazonaws.mobileconnectors.s3.transferutility.TransferState.FAILED;	 Catch:{ all -> 0x00be }
        r7 = r7.equals(r8);	 Catch:{ all -> 0x00be }
        if (r7 != 0) goto L_0x00b5;
    L_0x00ad:
        r7 = com.amazonaws.mobileconnectors.s3.transferutility.TransferState.CANCELED;	 Catch:{ all -> 0x00be }
        r7 = r7.equals(r8);	 Catch:{ all -> 0x00be }
        if (r7 == 0) goto L_0x00b8;
    L_0x00b5:
        r1.clear();	 Catch:{ all -> 0x00be }
    L_0x00b8:
        monitor-exit(r0);	 Catch:{ all -> 0x00be }
        monitor-exit(r6);
        return;
    L_0x00bb:
        monitor-exit(r0);	 Catch:{ all -> 0x00be }
        monitor-exit(r6);
        return;
    L_0x00be:
        r7 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x00be }
        throw r7;	 Catch:{ all -> 0x00c1 }
    L_0x00c1:
        r7 = move-exception;
        monitor-exit(r6);
        goto L_0x00c5;
    L_0x00c4:
        throw r7;
    L_0x00c5:
        goto L_0x00c4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.updateState(int, com.amazonaws.mobileconnectors.s3.transferutility.TransferState):void");
    }

    synchronized void updateProgress(int i, long j, long j2, boolean z) {
        TransferStatusUpdater transferStatusUpdater = this;
        long j3 = j;
        synchronized (this) {
            TransferRecord transferRecord = (TransferRecord) transferStatusUpdater.transfers.get(Integer.valueOf(i));
            if (transferRecord != null) {
                transferRecord.bytesCurrent = j3;
                transferRecord.bytesTotal = j2;
            } else {
                long j4 = j2;
            }
            dbUtil.updateBytesTransferred(i, j3);
            if (z) {
                synchronized (LISTENERS) {
                    List list = (List) LISTENERS.get(Integer.valueOf(i));
                    if (list != null) {
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                final TransferListener transferListener = (TransferListener) it.next();
                                final int i2 = i;
                                final long j5 = j;
                                z = it;
                                Handler handler = transferStatusUpdater.mainHandler;
                                AnonymousClass3 anonymousClass3 = r1;
                                final long j6 = j2;
                                AnonymousClass3 anonymousClass32 = new Runnable() {
                                    public void run() {
                                        transferListener.onProgressChanged(i2, j5, j6);
                                    }
                                };
                                handler.post(anonymousClass3);
                                j3 = j;
                                it = z;
                            }
                            return;
                        }
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    void throwError(final int r6, final java.lang.Exception r7) {
        /*
        r5 = this;
        r0 = LISTENERS;
        monitor-enter(r0);
        r1 = LISTENERS;	 Catch:{ all -> 0x0037 }
        r2 = java.lang.Integer.valueOf(r6);	 Catch:{ all -> 0x0037 }
        r1 = r1.get(r2);	 Catch:{ all -> 0x0037 }
        r1 = (java.util.List) r1;	 Catch:{ all -> 0x0037 }
        if (r1 == 0) goto L_0x0035;
    L_0x0011:
        r2 = r1.isEmpty();	 Catch:{ all -> 0x0037 }
        if (r2 == 0) goto L_0x0018;
    L_0x0017:
        goto L_0x0035;
    L_0x0018:
        r1 = r1.iterator();	 Catch:{ all -> 0x0037 }
    L_0x001c:
        r2 = r1.hasNext();	 Catch:{ all -> 0x0037 }
        if (r2 == 0) goto L_0x0033;
    L_0x0022:
        r2 = r1.next();	 Catch:{ all -> 0x0037 }
        r2 = (com.amazonaws.mobileconnectors.s3.transferutility.TransferListener) r2;	 Catch:{ all -> 0x0037 }
        r3 = r5.mainHandler;	 Catch:{ all -> 0x0037 }
        r4 = new com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater$4;	 Catch:{ all -> 0x0037 }
        r4.<init>(r2, r6, r7);	 Catch:{ all -> 0x0037 }
        r3.post(r4);	 Catch:{ all -> 0x0037 }
        goto L_0x001c;
    L_0x0033:
        monitor-exit(r0);	 Catch:{ all -> 0x0037 }
        return;
    L_0x0035:
        monitor-exit(r0);	 Catch:{ all -> 0x0037 }
        return;
    L_0x0037:
        r6 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0037 }
        goto L_0x003b;
    L_0x003a:
        throw r6;
    L_0x003b:
        goto L_0x003a;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.throwError(int, java.lang.Exception):void");
    }

    synchronized void clear() {
        synchronized (LISTENERS) {
            LISTENERS.clear();
        }
        this.transfers.clear();
    }

    static void registerListener(int i, TransferListener transferListener) {
        if (transferListener != null) {
            synchronized (LISTENERS) {
                List list = (List) LISTENERS.get(Integer.valueOf(i));
                if (list == null) {
                    list = new CopyOnWriteArrayList();
                    list.add(transferListener);
                    LISTENERS.put(Integer.valueOf(i), list);
                } else if (list.contains(transferListener) == 0) {
                    list.add(transferListener);
                }
            }
            return;
        }
        throw new IllegalArgumentException("Listener can't be null");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void unregisterListener(int r2, com.amazonaws.mobileconnectors.s3.transferutility.TransferListener r3) {
        /*
        if (r3 == 0) goto L_0x0024;
    L_0x0002:
        r0 = LISTENERS;
        monitor-enter(r0);
        r1 = LISTENERS;	 Catch:{ all -> 0x0021 }
        r2 = java.lang.Integer.valueOf(r2);	 Catch:{ all -> 0x0021 }
        r2 = r1.get(r2);	 Catch:{ all -> 0x0021 }
        r2 = (java.util.List) r2;	 Catch:{ all -> 0x0021 }
        if (r2 == 0) goto L_0x001f;
    L_0x0013:
        r1 = r2.isEmpty();	 Catch:{ all -> 0x0021 }
        if (r1 == 0) goto L_0x001a;
    L_0x0019:
        goto L_0x001f;
    L_0x001a:
        r2.remove(r3);	 Catch:{ all -> 0x0021 }
        monitor-exit(r0);	 Catch:{ all -> 0x0021 }
        return;
    L_0x001f:
        monitor-exit(r0);	 Catch:{ all -> 0x0021 }
        return;
    L_0x0021:
        r2 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0021 }
        throw r2;
    L_0x0024:
        r2 = new java.lang.IllegalArgumentException;
        r3 = "Listener can't be null";
        r2.<init>(r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.unregisterListener(int, com.amazonaws.mobileconnectors.s3.transferutility.TransferListener):void");
    }

    synchronized ProgressListener newProgressListener(int i) {
        TransferRecord transfer;
        transfer = getTransfer(i);
        if (transfer != null) {
            Log log = LOGGER;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Creating a new progress listener for transfer: ");
            stringBuilder.append(i);
            log.info(stringBuilder.toString());
        } else {
            Log log2 = LOGGER;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TransferStatusUpdater doesn't track the transfer: ");
            stringBuilder2.append(i);
            log2.info(stringBuilder2.toString());
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("transfer ");
            stringBuilder2.append(i);
            stringBuilder2.append(" doesn't exist");
            throw new IllegalArgumentException(stringBuilder2.toString());
        }
        return new TransferProgressListener(transfer);
    }
}
