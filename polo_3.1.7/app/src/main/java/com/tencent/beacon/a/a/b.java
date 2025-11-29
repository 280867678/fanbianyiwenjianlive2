package com.tencent.beacon.a.a;

import android.support.annotation.NonNull;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: BeaconBus.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static volatile b f5894a;

    /* renamed from: c  reason: collision with root package name */
    public final Object f5896c = new Object();

    /* renamed from: f  reason: collision with root package name */
    public AtomicBoolean f5899f = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    public final SparseArray<List<d>> f5895b = new SparseArray<>();

    /* renamed from: d  reason: collision with root package name */
    public final SparseArray<List<c>> f5897d = new SparseArray<>();

    /* renamed from: e  reason: collision with root package name */
    public final SparseArray<Object> f5898e = new SparseArray<>();

    /* compiled from: BeaconBus.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c f5900b;

        public a(c cVar) {
            this.f5900b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.b(this.f5900b);
        }
    }

    public static b a() {
        if (f5894a == null) {
            synchronized (b.class) {
                if (f5894a == null) {
                    f5894a = new b();
                }
            }
        }
        return f5894a;
    }

    private void c(c cVar) {
        d(cVar);
        synchronized (a(cVar.f5902a)) {
            List<d> b2 = b(cVar.f5902a);
            if (b2 != null) {
                for (d dVar : b2) {
                    dVar.onEvent(cVar);
                }
            }
        }
    }

    private void d(c cVar) {
    }

    public void b(@NonNull c cVar) {
        synchronized (a(cVar.f5902a)) {
            c cVar2 = new c(cVar.f5902a, cVar.f5903b);
            List<c> list = this.f5897d.get(cVar2.f5902a);
            if (list == null) {
                list = new ArrayList<>();
                this.f5897d.put(cVar2.f5902a, list);
            }
            list.add(cVar2);
            c(cVar);
        }
    }

    public void a(int i2, d dVar) {
        synchronized (a(i2)) {
            List<d> list = this.f5895b.get(i2);
            if (list == null) {
                list = new ArrayList<>();
                this.f5895b.put(i2, list);
            }
            list.add(dVar);
            List<c> list2 = this.f5897d.get(i2);
            if (list2 != null) {
                for (c cVar : list2) {
                    dVar.onEvent(cVar);
                }
            }
        }
    }

    private List<d> b(int i2) {
        List<d> list = this.f5895b.get(i2);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list;
    }

    public void a(@NonNull c cVar) {
        com.tencent.beacon.a.b.a.a().a(new a(cVar));
    }

    private Object a(int i2) {
        Object obj;
        synchronized (this.f5896c) {
            obj = this.f5898e.get(i2);
            if (obj == null) {
                obj = new Object();
                this.f5898e.put(i2, obj);
            }
        }
        return obj;
    }
}
