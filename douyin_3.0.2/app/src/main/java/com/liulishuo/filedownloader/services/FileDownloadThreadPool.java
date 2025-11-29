package com.liulishuo.filedownloader.services;

import android.util.SparseArray;
import com.liulishuo.filedownloader.p246c.DownloadLaunchRunnable;
import com.liulishuo.filedownloader.p250g.FileDownloadExecutors;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadProperties;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.liulishuo.filedownloader.services.h */
/* loaded from: classes2.dex */
class FileDownloadThreadPool {

    /* renamed from: b */
    private ThreadPoolExecutor f25453b;

    /* renamed from: d */
    private int f25455d;

    /* renamed from: a */
    private SparseArray<DownloadLaunchRunnable> f25452a = new SparseArray<>();

    /* renamed from: c */
    private final String f25454c = "Network";

    /* renamed from: e */
    private int f25456e = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileDownloadThreadPool(int i) {
        this.f25453b = FileDownloadExecutors.m11353a(i, "Network");
        this.f25455d = i;
    }

    /* renamed from: a */
    public synchronized boolean m11032a(int i) {
        if (m11033a() > 0) {
            FileDownloadLog.m11334d(this, "Can't change the max network thread count, because the  network thread pool isn't in IDLE, please try again after all running tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
            return false;
        }
        int a = FileDownloadProperties.m11331a(i);
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "change the max network thread count, from %d to %d", Integer.valueOf(this.f25455d), Integer.valueOf(a));
        }
        List<Runnable> shutdownNow = this.f25453b.shutdownNow();
        this.f25453b = FileDownloadExecutors.m11353a(a, "Network");
        if (shutdownNow.size() > 0) {
            FileDownloadLog.m11334d(this, "recreate the network thread pool and discard %d tasks", Integer.valueOf(shutdownNow.size()));
        }
        this.f25455d = a;
        return true;
    }

    /* renamed from: a */
    public void m11031a(DownloadLaunchRunnable dVar) {
        dVar.m11623b();
        synchronized (this) {
            this.f25452a.put(dVar.m11620d(), dVar);
        }
        this.f25453b.execute(dVar);
        int i = this.f25456e;
        if (i >= 600) {
            m11027c();
            this.f25456e = 0;
            return;
        }
        this.f25456e = i + 1;
    }

    /* renamed from: b */
    public void m11028b(int i) {
        m11027c();
        synchronized (this) {
            DownloadLaunchRunnable dVar = this.f25452a.get(i);
            if (dVar != null) {
                dVar.m11631a();
                boolean remove = this.f25453b.remove(dVar);
                if (FileDownloadLog.f25240a) {
                    FileDownloadLog.m11335c(this, "successful cancel %d %B", Integer.valueOf(i), Boolean.valueOf(remove));
                }
            }
            this.f25452a.remove(i);
        }
    }

    /* renamed from: c */
    private synchronized void m11027c() {
        SparseArray<DownloadLaunchRunnable> sparseArray = new SparseArray<>();
        int size = this.f25452a.size();
        for (int i = 0; i < size; i++) {
            int keyAt = this.f25452a.keyAt(i);
            DownloadLaunchRunnable dVar = this.f25452a.get(keyAt);
            if (dVar != null && dVar.m11619e()) {
                sparseArray.put(keyAt, dVar);
            }
        }
        this.f25452a = sparseArray;
    }

    /* renamed from: c */
    public boolean m11026c(int i) {
        DownloadLaunchRunnable dVar = this.f25452a.get(i);
        return dVar != null && dVar.m11619e();
    }

    /* renamed from: a */
    public int m11030a(String str, int i) {
        if (str == null) {
            return 0;
        }
        int size = this.f25452a.size();
        for (int i2 = 0; i2 < size; i2++) {
            DownloadLaunchRunnable valueAt = this.f25452a.valueAt(i2);
            if (valueAt != null && valueAt.m11619e() && valueAt.m11620d() != i && str.equals(valueAt.m11618f())) {
                return valueAt.m11620d();
            }
        }
        return 0;
    }

    /* renamed from: a */
    public synchronized int m11033a() {
        m11027c();
        return this.f25452a.size();
    }

    /* renamed from: b */
    public synchronized List<Integer> m11029b() {
        ArrayList arrayList;
        m11027c();
        arrayList = new ArrayList();
        for (int i = 0; i < this.f25452a.size(); i++) {
            arrayList.add(Integer.valueOf(this.f25452a.get(this.f25452a.keyAt(i)).m11620d()));
        }
        return arrayList;
    }
}
