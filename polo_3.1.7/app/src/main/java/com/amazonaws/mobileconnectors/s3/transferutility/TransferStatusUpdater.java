package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.amazonaws.logging.LogFactory;
import e.a.r.a.a.f;
import e.a.r.a.a.h;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class TransferStatusUpdater {

    /* renamed from: c  reason: collision with root package name */
    public static final e.a.o.c f126c = LogFactory.a(TransferStatusUpdater.class);

    /* renamed from: d  reason: collision with root package name */
    public static final HashSet<TransferState> f127d = new HashSet<>(Arrays.asList(TransferState.PART_COMPLETED, TransferState.PENDING_CANCEL, TransferState.PENDING_PAUSE, TransferState.PENDING_NETWORK_DISCONNECT));

    /* renamed from: e  reason: collision with root package name */
    public static final Map<Integer, List<f>> f128e = new ConcurrentHashMap<Integer, List<f>>() { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.1
    };

    /* renamed from: f  reason: collision with root package name */
    public static e.a.r.a.a.d f129f;

    /* renamed from: g  reason: collision with root package name */
    public static TransferStatusUpdater f130g;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f132b = new Handler(Looper.getMainLooper());

    /* renamed from: a  reason: collision with root package name */
    public final Map<Integer, h> f131a = new ConcurrentHashMap();

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ f f133b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f134c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ TransferState f135d;

        public a(TransferStatusUpdater transferStatusUpdater, f fVar, int i2, TransferState transferState) {
            this.f133b = fVar;
            this.f134c = i2;
            this.f135d = transferState;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f133b.a(this.f134c, this.f135d);
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ f f136b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f137c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ long f138d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ long f139e;

        public b(TransferStatusUpdater transferStatusUpdater, f fVar, int i2, long j, long j2) {
            this.f136b = fVar;
            this.f137c = i2;
            this.f138d = j;
            this.f139e = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f136b.a(this.f137c, this.f138d, this.f139e);
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ f f140b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f141c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Exception f142d;

        public c(TransferStatusUpdater transferStatusUpdater, f fVar, int i2, Exception exc) {
            this.f140b = fVar;
            this.f141c = i2;
            this.f142d = exc;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f140b.a(this.f141c, this.f142d);
        }
    }

    /* loaded from: classes.dex */
    public class d implements e.a.k.b {

        /* renamed from: a  reason: collision with root package name */
        public final h f143a;

        /* renamed from: b  reason: collision with root package name */
        public long f144b;

        public d(h hVar) {
            this.f143a = hVar;
        }

        @Override // e.a.k.b
        public synchronized void a(e.a.k.a aVar) {
            if (32 == aVar.b()) {
                TransferStatusUpdater.f126c.b("Reset Event triggered. Resetting the bytesCurrent to 0.");
                this.f144b = 0L;
            } else {
                this.f144b += aVar.a();
                if (this.f144b > this.f143a.f7691g) {
                    this.f143a.f7691g = this.f144b;
                    TransferStatusUpdater.this.a(this.f143a.f7685a, this.f143a.f7691g, this.f143a.f7690f, true);
                }
            }
        }
    }

    public TransferStatusUpdater(e.a.r.a.a.d dVar) {
        f129f = dVar;
    }

    public static synchronized TransferStatusUpdater a(Context context) {
        TransferStatusUpdater transferStatusUpdater;
        synchronized (TransferStatusUpdater.class) {
            if (f130g == null) {
                f129f = new e.a.r.a.a.d(context);
                f130g = new TransferStatusUpdater(f129f);
            }
            transferStatusUpdater = f130g;
        }
        return transferStatusUpdater;
    }

    public synchronized void c(int i2) {
        e.a.r.a.a.b.b(Integer.valueOf(i2));
        f129f.b(i2);
    }

    public static void b(int i2, f fVar) {
        if (fVar != null) {
            synchronized (f128e) {
                List<f> list = f128e.get(Integer.valueOf(i2));
                if (list != null && !list.isEmpty()) {
                    list.remove(fVar);
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException("Listener can't be null");
    }

    public synchronized Map<Integer, h> a() {
        return Collections.unmodifiableMap(this.f131a);
    }

    public synchronized void a(h hVar) {
        this.f131a.put(Integer.valueOf(hVar.f7685a), hVar);
    }

    public synchronized h a(int i2) {
        return this.f131a.get(Integer.valueOf(i2));
    }

    public synchronized void a(int i2, TransferState transferState) {
        boolean contains = f127d.contains(transferState);
        h hVar = this.f131a.get(Integer.valueOf(i2));
        if (hVar != null) {
            contains |= transferState.equals(hVar.j);
            hVar.j = transferState;
            if (f129f.a(hVar) == 0) {
                e.a.o.c cVar = f126c;
                cVar.c("Failed to update the status of transfer " + i2);
            }
        } else if (f129f.a(i2, transferState) == 0) {
            e.a.o.c cVar2 = f126c;
            cVar2.c("Failed to update the status of transfer " + i2);
        }
        if (!contains) {
            if (TransferState.COMPLETED.equals(transferState)) {
                c(i2);
            }
            synchronized (f128e) {
                List<f> list = f128e.get(Integer.valueOf(i2));
                if (list != null && !list.isEmpty()) {
                    for (f fVar : list) {
                        this.f132b.post(new a(this, fVar, i2, transferState));
                    }
                    if (TransferState.COMPLETED.equals(transferState) || TransferState.FAILED.equals(transferState) || TransferState.CANCELED.equals(transferState)) {
                        list.clear();
                    }
                }
            }
        }
    }

    public synchronized e.a.k.b b(int i2) {
        h a2;
        a2 = a(i2);
        if (a2 != null) {
            e.a.o.c cVar = f126c;
            cVar.b("Creating a new progress listener for transfer: " + i2);
        } else {
            e.a.o.c cVar2 = f126c;
            cVar2.b("TransferStatusUpdater doesn't track the transfer: " + i2);
            throw new IllegalArgumentException("transfer " + i2 + " doesn't exist");
        }
        return new d(a2);
    }

    public synchronized void a(int i2, long j, long j2, boolean z) {
        h hVar = this.f131a.get(Integer.valueOf(i2));
        if (hVar != null) {
            hVar.f7691g = j;
            hVar.f7690f = j2;
        }
        f129f.a(i2, j);
        if (z) {
            synchronized (f128e) {
                List<f> list = f128e.get(Integer.valueOf(i2));
                if (list != null && !list.isEmpty()) {
                    for (Iterator<f> it = list.iterator(); it.hasNext(); it = it) {
                        this.f132b.post(new b(this, it.next(), i2, j, j2));
                    }
                }
            }
        }
    }

    public void a(int i2, Exception exc) {
        synchronized (f128e) {
            List<f> list = f128e.get(Integer.valueOf(i2));
            if (list != null && !list.isEmpty()) {
                for (f fVar : list) {
                    this.f132b.post(new c(this, fVar, i2, exc));
                }
            }
        }
    }

    public static void a(int i2, f fVar) {
        if (fVar != null) {
            synchronized (f128e) {
                List<f> list = f128e.get(Integer.valueOf(i2));
                if (list == null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(fVar);
                    f128e.put(Integer.valueOf(i2), copyOnWriteArrayList);
                } else if (!list.contains(fVar)) {
                    list.add(fVar);
                }
            }
            return;
        }
        throw new IllegalArgumentException("Listener can't be null");
    }
}
