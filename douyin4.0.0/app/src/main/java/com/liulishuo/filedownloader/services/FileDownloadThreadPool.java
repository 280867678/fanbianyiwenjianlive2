package com.liulishuo.filedownloader.services;

import android.util.SparseArray;
import com.liulishuo.filedownloader.p270c.DownloadLaunchRunnable;
import com.liulishuo.filedownloader.p274g.FileDownloadExecutors;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadProperties;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.liulishuo.filedownloader.services.h */
/* loaded from: classes2.dex */
class FileDownloadThreadPool {

    /* renamed from: b */
    private ThreadPoolExecutor f27637b;

    /* renamed from: d */
    private int f27639d;

    /* renamed from: a */
    private SparseArray<DownloadLaunchRunnable> f27636a = new SparseArray<>();

    /* renamed from: c */
    private final String f27638c = "Network";

    /* renamed from: e */
    private int f27640e = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileDownloadThreadPool(int i) {
        this.f27637b = FileDownloadExecutors.m13755a(i, "Network");
        this.f27639d = i;
    }

    /* renamed from: a */
    public synchronized boolean m13434a(int i) {
        if (m13435a() > 0) {
            FileDownloadLog.m13736d(this, "Can't change the max network thread count, because the  network thread pool isn't in IDLE, please try again after all running tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
            return false;
        }
        int a = FileDownloadProperties.m13733a(i);
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "change the max network thread count, from %d to %d", Integer.valueOf(this.f27639d), Integer.valueOf(a));
        }
        List<Runnable> shutdownNow = this.f27637b.shutdownNow();
        this.f27637b = FileDownloadExecutors.m13755a(a, "Network");
        if (shutdownNow.size() > 0) {
            FileDownloadLog.m13736d(this, "recreate the network thread pool and discard %d tasks", Integer.valueOf(shutdownNow.size()));
        }
        this.f27639d = a;
        return true;
    }

    /* renamed from: a */
    public void m13433a(DownloadLaunchRunnable dVar) {
        dVar.m14025b();
        synchronized (this) {
            this.f27636a.put(dVar.m14022d(), dVar);
        }
        this.f27637b.execute(dVar);
        int i = this.f27640e;
        if (i >= 600) {
            m13429c();
            this.f27640e = 0;
            return;
        }
        this.f27640e = i + 1;
    }

    /* renamed from: b */
    public void m13430b(int i) {
        m13429c();
        synchronized (this) {
            DownloadLaunchRunnable dVar = this.f27636a.get(i);
            if (dVar != null) {
                dVar.m14033a();
                boolean remove = this.f27637b.remove(dVar);
                if (FileDownloadLog.f27424a) {
                    FileDownloadLog.m13737c(this, "successful cancel %d %B", Integer.valueOf(i), Boolean.valueOf(remove));
                }
            }
            this.f27636a.remove(i);
        }
    }

    /* renamed from: c */
    private synchronized void m13429c() {
        SparseArray<DownloadLaunchRunnable> sparseArray = new SparseArray<>();
        int size = this.f27636a.size();
        for (int i = 0; i < size; i++) {
            int keyAt = this.f27636a.keyAt(i);
            DownloadLaunchRunnable dVar = this.f27636a.get(keyAt);
            if (dVar != null && dVar.m14021e()) {
                sparseArray.put(keyAt, dVar);
            }
        }
        this.f27636a = sparseArray;
    }

    /* renamed from: c */
    public boolean m13428c(int i) {
        DownloadLaunchRunnable dVar = this.f27636a.get(i);
        return dVar != null && dVar.m14021e();
    }

    /* renamed from: a */
    public int m13432a(String str, int i) {
        if (str == null) {
            return 0;
        }
        int size = this.f27636a.size();
        for (int i2 = 0; i2 < size; i2++) {
            DownloadLaunchRunnable valueAt = this.f27636a.valueAt(i2);
            if (valueAt != null && valueAt.m14021e() && valueAt.m14022d() != i && str.equals(valueAt.m14020f())) {
                return valueAt.m14022d();
            }
        }
        return 0;
    }

    /* renamed from: a */
    public synchronized int m13435a() {
        m13429c();
        return this.f27636a.size();
    }

    /* renamed from: b */
    public synchronized List<Integer> m13431b() {
        ArrayList arrayList;
        m13429c();
        arrayList = new ArrayList();
        for (int i = 0; i < this.f27636a.size(); i++) {
            arrayList.add(Integer.valueOf(this.f27636a.get(this.f27636a.keyAt(i)).m14022d()));
        }
        return arrayList;
    }
}
