package com.liulishuo.filedownloader.services;

import android.util.SparseArray;
import com.liulishuo.filedownloader.j0.d;
import com.liulishuo.filedownloader.n0.c;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.f;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: FileDownloadThreadPool.java */
/* loaded from: classes2.dex */
class h {

    /* renamed from: b  reason: collision with root package name */
    private ThreadPoolExecutor f8003b;

    /* renamed from: d  reason: collision with root package name */
    private int f8005d;

    /* renamed from: a  reason: collision with root package name */
    private SparseArray<d> f8002a = new SparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    private final String f8004c = "Network";
    private int e = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(int i) {
        this.f8003b = c.a(i, "Network");
        this.f8005d = i;
    }

    public void a(d dVar) {
        dVar.f();
        synchronized (this) {
            this.f8002a.put(dVar.b(), dVar);
        }
        this.f8003b.execute(dVar);
        int i = this.e;
        if (i >= 600) {
            c();
            this.e = 0;
            return;
        }
        this.e = i + 1;
    }

    public boolean b(int i) {
        d dVar = this.f8002a.get(i);
        return dVar != null && dVar.d();
    }

    public synchronized boolean c(int i) {
        if (a() > 0) {
            e.e(this, "Can't change the max network thread count, because the  network thread pool isn't in IDLE, please try again after all running tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
            return false;
        }
        int a2 = f.a(i);
        if (e.f7971a) {
            e.a(this, "change the max network thread count, from %d to %d", Integer.valueOf(this.f8005d), Integer.valueOf(a2));
        }
        List<Runnable> shutdownNow = this.f8003b.shutdownNow();
        this.f8003b = c.a(a2, "Network");
        if (shutdownNow.size() > 0) {
            e.e(this, "recreate the network thread pool and discard %d tasks", Integer.valueOf(shutdownNow.size()));
        }
        this.f8005d = a2;
        return true;
    }

    public synchronized List<Integer> b() {
        ArrayList arrayList;
        c();
        arrayList = new ArrayList();
        for (int i = 0; i < this.f8002a.size(); i++) {
            arrayList.add(Integer.valueOf(this.f8002a.get(this.f8002a.keyAt(i)).b()));
        }
        return arrayList;
    }

    public void a(int i) {
        c();
        synchronized (this) {
            d dVar = this.f8002a.get(i);
            if (dVar != null) {
                dVar.e();
                boolean remove = this.f8003b.remove(dVar);
                if (e.f7971a) {
                    e.a(this, "successful cancel %d %B", Integer.valueOf(i), Boolean.valueOf(remove));
                }
            }
            this.f8002a.remove(i);
        }
    }

    private synchronized void c() {
        SparseArray<d> sparseArray = new SparseArray<>();
        int size = this.f8002a.size();
        for (int i = 0; i < size; i++) {
            int keyAt = this.f8002a.keyAt(i);
            d dVar = this.f8002a.get(keyAt);
            if (dVar != null && dVar.d()) {
                sparseArray.put(keyAt, dVar);
            }
        }
        this.f8002a = sparseArray;
    }

    public int a(String str, int i) {
        if (str == null) {
            return 0;
        }
        int size = this.f8002a.size();
        for (int i2 = 0; i2 < size; i2++) {
            d valueAt = this.f8002a.valueAt(i2);
            if (valueAt != null && valueAt.d() && valueAt.b() != i && str.equals(valueAt.c())) {
                return valueAt.b();
            }
        }
        return 0;
    }

    public synchronized int a() {
        c();
        return this.f8002a.size();
    }
}
