package com.kwai.filedownloader.services;

import android.util.SparseArray;
import com.kwai.filedownloader.download.DownloadLaunchRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes6.dex */
final class h {

    /* renamed from: b  reason: collision with root package name */
    private ThreadPoolExecutor f3961b;
    private int d;

    /* renamed from: a  reason: collision with root package name */
    private SparseArray<DownloadLaunchRunnable> f3960a = new SparseArray<>();
    private final String c = "Network";
    private int e = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(int i) {
        this.f3961b = com.kwai.filedownloader.e.b.a(i, "Network");
        this.d = i;
    }

    private synchronized void c() {
        SparseArray<DownloadLaunchRunnable> sparseArray = new SparseArray<>();
        int size = this.f3960a.size();
        for (int i = 0; i < size; i++) {
            int keyAt = this.f3960a.keyAt(i);
            DownloadLaunchRunnable downloadLaunchRunnable = this.f3960a.get(keyAt);
            if (downloadLaunchRunnable.e()) {
                sparseArray.put(keyAt, downloadLaunchRunnable);
            }
        }
        this.f3960a = sparseArray;
    }

    public final synchronized int a() {
        c();
        return this.f3960a.size();
    }

    public final int a(String str, int i) {
        if (str == null) {
            return 0;
        }
        int size = this.f3960a.size();
        for (int i2 = 0; i2 < size; i2++) {
            DownloadLaunchRunnable valueAt = this.f3960a.valueAt(i2);
            if (valueAt != null && valueAt.e() && valueAt.d() != i && str.equals(valueAt.f())) {
                return valueAt.d();
            }
        }
        return 0;
    }

    public final void a(DownloadLaunchRunnable downloadLaunchRunnable) {
        int i;
        downloadLaunchRunnable.b();
        synchronized (this) {
            this.f3960a.put(downloadLaunchRunnable.d(), downloadLaunchRunnable);
        }
        this.f3961b.execute(downloadLaunchRunnable);
        int i2 = this.e;
        if (i2 >= 600) {
            c();
            i = 0;
        } else {
            i = i2 + 1;
        }
        this.e = i;
    }

    public final synchronized boolean a(int i) {
        if (a() > 0) {
            com.kwai.filedownloader.e.d.d(this, "Can't change the max network thread count, because the  network thread pool isn't in IDLE, please try again after all running tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
            return false;
        }
        int a2 = com.kwai.filedownloader.e.e.a(i);
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "change the max network thread count, from %d to %d", Integer.valueOf(this.d), Integer.valueOf(a2));
        }
        List<Runnable> shutdownNow = this.f3961b.shutdownNow();
        this.f3961b = com.kwai.filedownloader.e.b.a(a2, "Network");
        if (shutdownNow.size() > 0) {
            com.kwai.filedownloader.e.d.d(this, "recreate the network thread pool and discard %d tasks", Integer.valueOf(shutdownNow.size()));
        }
        this.d = a2;
        return true;
    }

    public final synchronized List<Integer> b() {
        ArrayList arrayList;
        c();
        arrayList = new ArrayList();
        for (int i = 0; i < this.f3960a.size(); i++) {
            SparseArray<DownloadLaunchRunnable> sparseArray = this.f3960a;
            arrayList.add(Integer.valueOf(sparseArray.get(sparseArray.keyAt(i)).d()));
        }
        return arrayList;
    }

    public final void b(int i) {
        c();
        synchronized (this) {
            DownloadLaunchRunnable downloadLaunchRunnable = this.f3960a.get(i);
            if (downloadLaunchRunnable != null) {
                downloadLaunchRunnable.a();
                boolean remove = this.f3961b.remove(downloadLaunchRunnable);
                if (com.kwai.filedownloader.e.d.f3885a) {
                    com.kwai.filedownloader.e.d.c(this, "successful cancel %d %B", Integer.valueOf(i), Boolean.valueOf(remove));
                }
            }
            this.f3960a.remove(i);
        }
    }

    public final boolean c(int i) {
        DownloadLaunchRunnable downloadLaunchRunnable = this.f3960a.get(i);
        return downloadLaunchRunnable != null && downloadLaunchRunnable.e();
    }
}
