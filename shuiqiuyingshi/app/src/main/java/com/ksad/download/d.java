package com.ksad.download;

import android.content.Context;
import com.ksad.download.DownloadTask;
import com.ksad.download.h;
import com.kwai.filedownloader.r;
import com.kwai.filedownloader.services.c;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class d {
    private c c;

    /* renamed from: a */
    private final Map<Integer, DownloadTask> f1338a = new ConcurrentHashMap();

    /* renamed from: b */
    private final Map<String, Integer> f1339b = new ConcurrentHashMap();
    private boolean d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a */
        private static final d f1340a = new d();
    }

    public static d a() {
        return a.f1340a;
    }

    private void a(int i, DownloadTask.DownloadRequest downloadRequest) {
        DownloadTask downloadTask = this.f1338a.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.resume(downloadRequest);
        }
    }

    private void a(int i, c... cVarArr) {
        DownloadTask downloadTask = this.f1338a.get(Integer.valueOf(i));
        if (downloadTask != null) {
            for (int i2 = 0; i2 < 2; i2++) {
                c cVar = cVarArr[i2];
                if (cVar != null) {
                    cVar.a(i);
                    downloadTask.addListener(cVar);
                }
            }
        }
    }

    public static void a(Context context, File file, f fVar) {
        h.a aVar;
        b.a(context);
        b.a(file);
        e.a().a(fVar);
        c.a a2 = new c.a().a(Integer.MAX_VALUE);
        try {
            aVar = new h.a(false);
            try {
                aVar.a("");
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            aVar = null;
        }
        if (aVar != null) {
            a2.a(aVar);
        }
        r.a(context, a2);
    }

    private void a(DownloadTask downloadTask) {
        this.f1338a.remove(Integer.valueOf(downloadTask.getId()));
        this.f1339b.remove(downloadTask.getUrl());
    }

    private void c() {
        h.a aVar;
        try {
            aVar = new h.a(true);
        } catch (Throwable th) {
            th.printStackTrace();
            aVar = null;
        }
        if (aVar != null) {
            com.kwai.filedownloader.download.b.a().b(new c.a().a(Integer.MAX_VALUE).a(aVar));
            this.d = true;
        }
    }

    private static void d() {
        h.a aVar;
        try {
            aVar = new h.a(false);
        } catch (Throwable th) {
            th.printStackTrace();
            aVar = null;
        }
        if (aVar != null) {
            com.kwai.filedownloader.download.b.a().b(new c.a().a(Integer.MAX_VALUE).a(aVar));
        }
    }

    private void f(int i) {
        DownloadTask downloadTask = this.f1338a.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.clearListener();
        }
    }

    public final int a(DownloadTask.DownloadRequest downloadRequest, c cVar) {
        DownloadTask downloadTask = new DownloadTask(downloadRequest);
        if (downloadRequest.getDownloadUrl().contains("downali.game.uc.cn")) {
            c();
        } else if (this.d) {
            d();
        }
        if (this.f1338a.get(Integer.valueOf(downloadTask.getId())) != null) {
            a(downloadTask.getId(), downloadRequest);
            f(downloadTask.getId());
        } else {
            this.f1338a.put(Integer.valueOf(downloadTask.getId()), downloadTask);
            this.f1339b.put(downloadTask.getUrl(), Integer.valueOf(downloadTask.getId()));
            downloadTask.submit();
        }
        a(downloadTask.getId(), null, this.c);
        return downloadTask.getId();
    }

    public final DownloadTask a(int i) {
        return this.f1338a.get(Integer.valueOf(i));
    }

    public final void a(c cVar) {
        this.c = cVar;
    }

    public final void b(int i) {
        DownloadTask downloadTask = this.f1338a.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.cancel();
            a(downloadTask);
        }
    }

    public final boolean b() {
        while (true) {
            boolean z = false;
            for (Map.Entry<Integer, DownloadTask> entry : this.f1338a.entrySet()) {
                DownloadTask value = entry.getValue();
                if (value != null) {
                    int status = value.getStatus();
                    if (status != -2 && status != 1 && status != 2 && status != 3 && status != 5 && status != 6 && status != 10 && status != 11 && Math.abs(value.getStatusUpdateTime() - System.currentTimeMillis()) > 120000) {
                        z = true;
                    }
                }
            }
            return z;
        }
    }

    public final void c(int i) {
        DownloadTask downloadTask = this.f1338a.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.userPause();
        }
    }

    public final void d(int i) {
        a(i, (DownloadTask.DownloadRequest) null);
    }

    public final void e(int i) {
        DownloadTask a2 = a(i);
        if (a2 == null) {
            return;
        }
        if (a2.isUserPause()) {
            d(i);
        } else {
            c(i);
        }
    }
}
