package com.amazonaws.mobileconnectors.p091s3.transferutility;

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

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater */
/* loaded from: classes2.dex */
public class TransferStatusUpdater {

    /* renamed from: e */
    private static TransferDBUtil f7620e;

    /* renamed from: g */
    private static TransferStatusUpdater f7621g;

    /* renamed from: b */
    private static final Log f7618b = LogFactory.m65837a(TransferStatusUpdater.class);

    /* renamed from: c */
    private static final HashSet<TransferState> f7619c = new HashSet<>(Arrays.asList(TransferState.PART_COMPLETED, TransferState.PENDING_CANCEL, TransferState.PENDING_PAUSE, TransferState.PENDING_NETWORK_DISCONNECT));

    /* renamed from: a */
    static final Map<Integer, List<TransferListener>> f7617a = new ConcurrentHashMap<Integer, List<TransferListener>>() { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.1
    };

    /* renamed from: f */
    private final Handler f7623f = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    private final Map<Integer, TransferRecord> f7622d = new ConcurrentHashMap();

    TransferStatusUpdater(TransferDBUtil transferDBUtil) {
        f7620e = transferDBUtil;
    }

    /* renamed from: a */
    public static synchronized TransferStatusUpdater m64678a(Context context) {
        TransferStatusUpdater transferStatusUpdater;
        synchronized (TransferStatusUpdater.class) {
            if (f7621g == null) {
                f7620e = new TransferDBUtil(context);
                f7621g = new TransferStatusUpdater(f7620e);
            }
            transferStatusUpdater = f7621g;
        }
        return transferStatusUpdater;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized Map<Integer, TransferRecord> m64684a() {
        return Collections.unmodifiableMap(this.f7622d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m64677a(TransferRecord transferRecord) {
        this.f7622d.put(Integer.valueOf(transferRecord.f7577a), transferRecord);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized TransferRecord m64683a(int i) {
        return this.f7622d.get(Integer.valueOf(i));
    }

    /* renamed from: b */
    synchronized void m64675b(int i) {
        synchronized (f7617a) {
            f7617a.remove(Integer.valueOf(i));
        }
        this.f7622d.remove(Integer.valueOf(i));
    }

    /* renamed from: c */
    synchronized void m64672c(int i) {
        S3ClientReference.m64768b(Integer.valueOf(i));
        f7620e.m64730c(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m64680a(final int i, final TransferState transferState) {
        boolean contains = f7619c.contains(transferState);
        TransferRecord transferRecord = this.f7622d.get(Integer.valueOf(i));
        if (transferRecord != null) {
            contains |= transferState.equals(transferRecord.f7591o);
            transferRecord.f7591o = transferState;
            if (f7620e.m64750a(transferRecord) == 0) {
                Log log = f7618b;
                log.mo65844d("Failed to update the status of transfer " + i);
            }
        } else if (f7620e.m64753a(i, transferState) == 0) {
            Log log2 = f7618b;
            log2.mo65844d("Failed to update the status of transfer " + i);
        }
        if (!contains) {
            if (TransferState.COMPLETED.equals(transferState)) {
                m64672c(i);
            }
            synchronized (f7617a) {
                List<TransferListener> list = f7617a.get(Integer.valueOf(i));
                if (list != null && !list.isEmpty()) {
                    for (final TransferListener transferListener : list) {
                        this.f7623f.post(new Runnable() { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.2
                            @Override // java.lang.Runnable
                            public void run() {
                                transferListener.mo64697a(i, transferState);
                            }
                        });
                    }
                    if (TransferState.COMPLETED.equals(transferState) || TransferState.FAILED.equals(transferState) || TransferState.CANCELED.equals(transferState)) {
                        list.clear();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m64682a(final int i, final long j, final long j2, boolean z) {
        TransferRecord transferRecord = this.f7622d.get(Integer.valueOf(i));
        if (transferRecord != null) {
            transferRecord.f7585i = j;
            transferRecord.f7584h = j2;
        }
        f7620e.m64754a(i, j);
        if (z) {
            synchronized (f7617a) {
                List<TransferListener> list = f7617a.get(Integer.valueOf(i));
                if (list != null && !list.isEmpty()) {
                    Iterator<TransferListener> it2 = list.iterator();
                    while (it2.hasNext()) {
                        final TransferListener next = it2.next();
                        it2 = it2;
                        this.f7623f.post(new Runnable() { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.3
                            @Override // java.lang.Runnable
                            public void run() {
                                next.mo64698a(i, j, j2);
                            }
                        });
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m64679a(final int i, final Exception exc) {
        synchronized (f7617a) {
            List<TransferListener> list = f7617a.get(Integer.valueOf(i));
            if (list != null && !list.isEmpty()) {
                for (final TransferListener transferListener : list) {
                    this.f7623f.post(new Runnable() { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.4
                        @Override // java.lang.Runnable
                        public void run() {
                            transferListener.mo64696a(i, exc);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: b */
    synchronized void m64676b() {
        synchronized (f7617a) {
            f7617a.clear();
        }
        this.f7622d.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m64681a(int i, TransferListener transferListener) {
        if (transferListener != null) {
            synchronized (f7617a) {
                List<TransferListener> list = f7617a.get(Integer.valueOf(i));
                if (list == null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(transferListener);
                    f7617a.put(Integer.valueOf(i), copyOnWriteArrayList);
                } else if (!list.contains(transferListener)) {
                    list.add(transferListener);
                }
            }
            return;
        }
        throw new IllegalArgumentException("Listener can't be null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m64674b(int i, TransferListener transferListener) {
        if (transferListener != null) {
            synchronized (f7617a) {
                List<TransferListener> list = f7617a.get(Integer.valueOf(i));
                if (list != null && !list.isEmpty()) {
                    list.remove(transferListener);
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException("Listener can't be null");
    }

    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater$TransferProgressListener */
    /* loaded from: classes2.dex */
    private class TransferProgressListener implements ProgressListener {

        /* renamed from: b */
        private final TransferRecord f7638b;

        /* renamed from: c */
        private long f7639c;

        public TransferProgressListener(TransferRecord transferRecord) {
            this.f7638b = transferRecord;
        }

        @Override // com.amazonaws.event.ProgressListener
        public synchronized void progressChanged(ProgressEvent progressEvent) {
            if (32 == progressEvent.m66036b()) {
                TransferStatusUpdater.f7618b.mo65847c("Reset Event triggered. Resetting the bytesCurrent to 0.");
                this.f7639c = 0L;
            } else {
                this.f7639c += progressEvent.m66039a();
                if (this.f7639c > this.f7638b.f7585i) {
                    this.f7638b.f7585i = this.f7639c;
                    TransferStatusUpdater.this.m64682a(this.f7638b.f7577a, this.f7638b.f7585i, this.f7638b.f7584h, true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public synchronized ProgressListener m64671d(int i) {
        TransferRecord a;
        a = m64683a(i);
        if (a != null) {
            Log log = f7618b;
            log.mo65847c("Creating a new progress listener for transfer: " + i);
        } else {
            Log log2 = f7618b;
            log2.mo65847c("TransferStatusUpdater doesn't track the transfer: " + i);
            throw new IllegalArgumentException("transfer " + i + " doesn't exist");
        }
        return new TransferProgressListener(a);
    }
}
