package com.tencent.beacon.p023a.p024a;

import android.support.annotation.NonNull;
import android.util.SparseArray;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.tencent.beacon.a.a.b */
/* loaded from: classes2.dex */
public final class BeaconBus {

    /* renamed from: a */
    public static volatile BeaconBus f9795a;

    /* renamed from: c */
    public final Object f9797c = new Object();

    /* renamed from: f */
    public AtomicBoolean f9800f = new AtomicBoolean(false);

    /* renamed from: b */
    public final SparseArray<List<EventObserver>> f9796b = new SparseArray<>();

    /* renamed from: d */
    public final SparseArray<List<BusEvent>> f9798d = new SparseArray<>();

    /* renamed from: e */
    public final SparseArray<Object> f9799e = new SparseArray<>();

    /* compiled from: BeaconBus.java */
    /* renamed from: com.tencent.beacon.a.a.b$a */
    /* loaded from: classes2.dex */
    public class RunnableC3263a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ BusEvent f9801b;

        public RunnableC3263a(BusEvent cVar) {
            this.f9801b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            BeaconBus.this.m13066b(this.f9801b);
        }
    }

    /* renamed from: a */
    public static BeaconBus m13071a() {
        if (f9795a == null) {
            synchronized (BeaconBus.class) {
                if (f9795a == null) {
                    f9795a = new BeaconBus();
                }
            }
        }
        return f9795a;
    }

    /* renamed from: c */
    private void m13065c(BusEvent cVar) {
        m13064d(cVar);
        synchronized (m13070a(cVar.f9803a)) {
            List<EventObserver> b = m13067b(cVar.f9803a);
            if (b != null) {
                for (EventObserver dVar : b) {
                    dVar.onEvent(cVar);
                }
            }
        }
    }

    /* renamed from: d */
    private void m13064d(BusEvent cVar) {
    }

    /* renamed from: b */
    public void m13066b(@NonNull BusEvent cVar) {
        synchronized (m13070a(cVar.f9803a)) {
            BusEvent cVar2 = new BusEvent(cVar.f9803a, cVar.f9804b);
            List<BusEvent> list = this.f9798d.get(cVar2.f9803a);
            if (list == null) {
                list = new ArrayList<>();
                this.f9798d.put(cVar2.f9803a, list);
            }
            list.add(cVar2);
            m13065c(cVar);
        }
    }

    /* renamed from: a */
    public void m13069a(int i, EventObserver dVar) {
        synchronized (m13070a(i)) {
            List<EventObserver> list = this.f9796b.get(i);
            if (list == null) {
                list = new ArrayList<>();
                this.f9796b.put(i, list);
            }
            list.add(dVar);
            List<BusEvent> list2 = this.f9798d.get(i);
            if (list2 != null) {
                for (BusEvent cVar : list2) {
                    dVar.onEvent(cVar);
                }
            }
        }
    }

    /* renamed from: b */
    private List<EventObserver> m13067b(int i) {
        List<EventObserver> list = this.f9796b.get(i);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list;
    }

    /* renamed from: a */
    public void m13068a(@NonNull BusEvent cVar) {
        AbsAsyncTask.m13063a().mo13048a(new RunnableC3263a(cVar));
    }

    /* renamed from: a */
    private Object m13070a(int i) {
        Object obj;
        synchronized (this.f9797c) {
            obj = this.f9799e.get(i);
            if (obj == null) {
                obj = new Object();
                this.f9799e.put(i, obj);
            }
        }
        return obj;
    }
}
