package com.amazonaws.mobileconnectors.p009s3.transferutility;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.amazonaws.logging.LogFactory;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p067e.p068a.p070k.ProgressEvent;
import p067e.p068a.p070k.ProgressListener;
import p067e.p068a.p075o.Log;
import p067e.p068a.p084r.p085a.p086a.S3ClientReference;
import p067e.p068a.p084r.p085a.p086a.TransferDBUtil;
import p067e.p068a.p084r.p085a.p086a.TransferListener;
import p067e.p068a.p084r.p085a.p086a.TransferRecord;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater */
/* loaded from: classes.dex */
public class TransferStatusUpdater {

    /* renamed from: c */
    public static final Log f274c = LogFactory.m21444a(TransferStatusUpdater.class);

    /* renamed from: d */
    public static final HashSet<TransferState> f275d = new HashSet<>(Arrays.asList(TransferState.PART_COMPLETED, TransferState.PENDING_CANCEL, TransferState.PENDING_PAUSE, TransferState.PENDING_NETWORK_DISCONNECT));

    /* renamed from: e */
    public static final Map<Integer, List<TransferListener>> f276e = new ConcurrentHashMap<Integer, List<TransferListener>>() { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.1
    };

    /* renamed from: f */
    public static TransferDBUtil f277f;

    /* renamed from: g */
    public static TransferStatusUpdater f278g;

    /* renamed from: b */
    public final Handler f280b = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public final Map<Integer, TransferRecord> f279a = new ConcurrentHashMap();

    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater$a */
    /* loaded from: classes.dex */
    public class RunnableC0570a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ TransferListener f281b;

        /* renamed from: c */
        public final /* synthetic */ int f282c;

        /* renamed from: d */
        public final /* synthetic */ TransferState f283d;

        public RunnableC0570a(TransferStatusUpdater transferStatusUpdater, TransferListener fVar, int i, TransferState transferState) {
            this.f281b = fVar;
            this.f282c = i;
            this.f283d = transferState;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f281b.mo10723a(this.f282c, this.f283d);
        }
    }

    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater$b */
    /* loaded from: classes.dex */
    public class RunnableC0571b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ TransferListener f284b;

        /* renamed from: c */
        public final /* synthetic */ int f285c;

        /* renamed from: d */
        public final /* synthetic */ long f286d;

        /* renamed from: e */
        public final /* synthetic */ long f287e;

        public RunnableC0571b(TransferStatusUpdater transferStatusUpdater, TransferListener fVar, int i, long j, long j2) {
            this.f284b = fVar;
            this.f285c = i;
            this.f286d = j;
            this.f287e = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f284b.mo10724a(this.f285c, this.f286d, this.f287e);
        }
    }

    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater$c */
    /* loaded from: classes.dex */
    public class RunnableC0572c implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ TransferListener f288b;

        /* renamed from: c */
        public final /* synthetic */ int f289c;

        /* renamed from: d */
        public final /* synthetic */ Exception f290d;

        public RunnableC0572c(TransferStatusUpdater transferStatusUpdater, TransferListener fVar, int i, Exception exc) {
            this.f288b = fVar;
            this.f289c = i;
            this.f290d = exc;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f288b.mo10722a(this.f289c, this.f290d);
        }
    }

    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater$d */
    /* loaded from: classes.dex */
    public class C0573d implements ProgressListener {

        /* renamed from: a */
        public final TransferRecord f291a;

        /* renamed from: b */
        public long f292b;

        public C0573d(TransferRecord hVar) {
            this.f291a = hVar;
        }

        @Override // p067e.p068a.p070k.ProgressListener
        /* renamed from: a */
        public synchronized void mo10564a(ProgressEvent aVar) {
            if (32 == aVar.m10891b()) {
                TransferStatusUpdater.f274c.mo10789b("Reset Event triggered. Resetting the bytesCurrent to 0.");
                this.f292b = 0L;
            } else {
                this.f292b += aVar.m10893a();
                if (this.f292b > this.f291a.f11916g) {
                    this.f291a.f11916g = this.f292b;
                    TransferStatusUpdater.this.m21421a(this.f291a.f11910a, this.f291a.f11916g, this.f291a.f11915f, true);
                }
            }
        }
    }

    public TransferStatusUpdater(TransferDBUtil dVar) {
        f277f = dVar;
    }

    /* renamed from: a */
    public static synchronized TransferStatusUpdater m21417a(Context context) {
        TransferStatusUpdater transferStatusUpdater;
        synchronized (TransferStatusUpdater.class) {
            if (f278g == null) {
                f277f = new TransferDBUtil(context);
                f278g = new TransferStatusUpdater(f277f);
            }
            transferStatusUpdater = f278g;
        }
        return transferStatusUpdater;
    }

    /* renamed from: c */
    public synchronized void m21412c(int i) {
        S3ClientReference.m10759b(Integer.valueOf(i));
        f277f.m10741b(i);
    }

    /* renamed from: b */
    public static void m21413b(int i, TransferListener fVar) {
        if (fVar != null) {
            synchronized (f276e) {
                List<TransferListener> list = f276e.get(Integer.valueOf(i));
                if (list != null && !list.isEmpty()) {
                    list.remove(fVar);
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException("Listener can't be null");
    }

    /* renamed from: a */
    public synchronized Map<Integer, TransferRecord> m21423a() {
        return Collections.unmodifiableMap(this.f279a);
    }

    /* renamed from: a */
    public synchronized void m21416a(TransferRecord hVar) {
        this.f279a.put(Integer.valueOf(hVar.f11910a), hVar);
    }

    /* renamed from: a */
    public synchronized TransferRecord m21422a(int i) {
        return this.f279a.get(Integer.valueOf(i));
    }

    /* renamed from: a */
    public synchronized void m21420a(int i, TransferState transferState) {
        boolean contains = f275d.contains(transferState);
        TransferRecord hVar = this.f279a.get(Integer.valueOf(i));
        if (hVar != null) {
            contains |= transferState.equals(hVar.f11919j);
            hVar.f11919j = transferState;
            if (f277f.m10744a(hVar) == 0) {
                Log cVar = f274c;
                cVar.mo10786c("Failed to update the status of transfer " + i);
            }
        } else if (f277f.m10749a(i, transferState) == 0) {
            Log cVar2 = f274c;
            cVar2.mo10786c("Failed to update the status of transfer " + i);
        }
        if (!contains) {
            if (TransferState.COMPLETED.equals(transferState)) {
                m21412c(i);
            }
            synchronized (f276e) {
                List<TransferListener> list = f276e.get(Integer.valueOf(i));
                if (list != null && !list.isEmpty()) {
                    for (TransferListener fVar : list) {
                        this.f280b.post(new RunnableC0570a(this, fVar, i, transferState));
                    }
                    if (TransferState.COMPLETED.equals(transferState) || TransferState.FAILED.equals(transferState) || TransferState.CANCELED.equals(transferState)) {
                        list.clear();
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public synchronized ProgressListener m21414b(int i) {
        TransferRecord a;
        a = m21422a(i);
        if (a != null) {
            Log cVar = f274c;
            cVar.mo10789b("Creating a new progress listener for transfer: " + i);
        } else {
            Log cVar2 = f274c;
            cVar2.mo10789b("TransferStatusUpdater doesn't track the transfer: " + i);
            throw new IllegalArgumentException("transfer " + i + " doesn't exist");
        }
        return new C0573d(a);
    }

    /* renamed from: a */
    public synchronized void m21421a(int i, long j, long j2, boolean z) {
        TransferRecord hVar = this.f279a.get(Integer.valueOf(i));
        if (hVar != null) {
            hVar.f11916g = j;
            hVar.f11915f = j2;
        }
        f277f.m10750a(i, j);
        if (z) {
            synchronized (f276e) {
                List<TransferListener> list = f276e.get(Integer.valueOf(i));
                if (list != null && !list.isEmpty()) {
                    for (Iterator<TransferListener> it = list.iterator(); it.hasNext(); it = it) {
                        this.f280b.post(new RunnableC0571b(this, it.next(), i, j, j2));
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m21418a(int i, Exception exc) {
        synchronized (f276e) {
            List<TransferListener> list = f276e.get(Integer.valueOf(i));
            if (list != null && !list.isEmpty()) {
                for (TransferListener fVar : list) {
                    this.f280b.post(new RunnableC0572c(this, fVar, i, exc));
                }
            }
        }
    }

    /* renamed from: a */
    public static void m21419a(int i, TransferListener fVar) {
        if (fVar != null) {
            synchronized (f276e) {
                List<TransferListener> list = f276e.get(Integer.valueOf(i));
                if (list == null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(fVar);
                    f276e.put(Integer.valueOf(i), copyOnWriteArrayList);
                } else if (!list.contains(fVar)) {
                    list.add(fVar);
                }
            }
            return;
        }
        throw new IllegalArgumentException("Listener can't be null");
    }
}
