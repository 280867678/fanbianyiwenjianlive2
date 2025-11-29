package com.google.android.exoplayer2.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.Downloader;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsReaderView;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import p013c.p017b.p018a.p019a.p038h.C0909c;

/* loaded from: classes.dex */
public final class DownloadManager {

    /* renamed from: a */
    public static final Requirements f16371a = new Requirements(1);

    /* renamed from: b */
    public final Context f16372b;

    /* renamed from: c */
    public final InternalHandler f16373c;

    /* renamed from: d */
    public final RequirementsWatcher.Listener f16374d;

    /* renamed from: e */
    public final CopyOnWriteArraySet<Listener> f16375e;

    /* renamed from: f */
    public int f16376f;

    /* renamed from: g */
    public int f16377g;

    /* renamed from: h */
    public boolean f16378h;

    /* renamed from: i */
    public boolean f16379i;

    /* renamed from: j */
    public int f16380j;

    /* renamed from: k */
    public boolean f16381k;

    /* renamed from: l */
    public List<Download> f16382l;

    /* renamed from: m */
    public RequirementsWatcher f16383m;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class DownloadUpdate {

        /* renamed from: a */
        public final Download f16384a;

        /* renamed from: b */
        public final boolean f16385b;

        /* renamed from: c */
        public final List<Download> f16386c;
        @Nullable

        /* renamed from: d */
        public final Exception f16387d;

        public DownloadUpdate(Download download, boolean z, List<Download> list, @Nullable Exception exc) {
            this.f16384a = download;
            this.f16385b = z;
            this.f16386c = list;
            this.f16387d = exc;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class InternalHandler extends Handler {

        /* renamed from: a */
        public boolean f16388a;

        /* renamed from: b */
        public final HandlerThread f16389b;

        /* renamed from: c */
        public final WritableDownloadIndex f16390c;

        /* renamed from: d */
        public final DownloaderFactory f16391d;

        /* renamed from: e */
        public final Handler f16392e;

        /* renamed from: f */
        public final ArrayList<Download> f16393f;

        /* renamed from: g */
        public final HashMap<String, Task> f16394g;

        /* renamed from: h */
        public int f16395h;

        /* renamed from: i */
        public boolean f16396i;

        /* renamed from: j */
        public int f16397j;

        /* renamed from: k */
        public int f16398k;

        /* renamed from: l */
        public int f16399l;

        /* JADX WARN: Finally extract failed */
        /* renamed from: a */
        public final void m28396a(int i) {
            this.f16395h = i;
            DownloadCursor downloadCursor = null;
            try {
                try {
                    this.f16390c.mo28307b();
                    downloadCursor = this.f16390c.mo28418a(0, 1, 2, 5, 7);
                    while (downloadCursor.moveToNext()) {
                        this.f16393f.add(downloadCursor.mo28420R());
                    }
                } catch (IOException e) {
                    Log.m25599a("DownloadManager", "Failed to load index.", e);
                    this.f16393f.clear();
                }
                Util.m25338a((Closeable) downloadCursor);
                this.f16392e.obtainMessage(0, new ArrayList(this.f16393f)).sendToTarget();
                m28372d();
            } catch (Throwable th) {
                Util.m25338a((Closeable) downloadCursor);
                throw th;
            }
        }

        /* renamed from: b */
        public final void m28380b(int i) {
            this.f16397j = i;
            m28372d();
        }

        /* renamed from: c */
        public final void m28373c(int i) {
            this.f16398k = i;
        }

        /* renamed from: d */
        public final void m28371d(int i) {
            this.f16395h = i;
            m28372d();
        }

        /* renamed from: e */
        public final void m28370e() {
            for (int i = 0; i < this.f16393f.size(); i++) {
                Download download = this.f16393f.get(i);
                if (download.f16353b == 2) {
                    try {
                        this.f16390c.mo28310a(download);
                    } catch (IOException e) {
                        Log.m25599a("DownloadManager", "Failed to update index.", e);
                    }
                }
            }
            sendEmptyMessageDelayed(11, 5000L);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z = false;
            int i = 0;
            switch (message.what) {
                case 0:
                    m28396a(message.arg1);
                    i = 1;
                    break;
                case 1:
                    if (message.arg1 != 0) {
                        z = true;
                    }
                    m28382a(z);
                    i = 1;
                    break;
                case 2:
                    m28371d(message.arg1);
                    i = 1;
                    break;
                case 3:
                    m28384a((String) message.obj, message.arg1);
                    i = 1;
                    break;
                case 4:
                    m28380b(message.arg1);
                    i = 1;
                    break;
                case 5:
                    m28373c(message.arg1);
                    i = 1;
                    break;
                case 6:
                    m28386a((DownloadRequest) message.obj, message.arg1);
                    i = 1;
                    break;
                case 7:
                    m28375b((String) message.obj);
                    i = 1;
                    break;
                case 8:
                    m28374c();
                    i = 1;
                    break;
                case 9:
                    m28390a((Task) message.obj);
                    break;
                case 10:
                    m28389a((Task) message.obj, Util.m25283c(message.arg1, message.arg2));
                    return;
                case 11:
                    m28370e();
                    return;
                case 12:
                    m28381b();
                    return;
                default:
                    throw new IllegalStateException();
            }
            this.f16392e.obtainMessage(1, i, this.f16394g.size()).sendToTarget();
        }

        /* renamed from: c */
        public final void m28374c() {
            ArrayList arrayList = new ArrayList();
            try {
                DownloadCursor a = this.f16390c.mo28418a(3, 4);
                while (a.moveToNext()) {
                    arrayList.add(a.mo28420R());
                }
                if (a != null) {
                    a.close();
                }
            } catch (IOException unused) {
                Log.m25596b("DownloadManager", "Failed to load downloads.");
            }
            for (int i = 0; i < this.f16393f.size(); i++) {
                ArrayList<Download> arrayList2 = this.f16393f;
                arrayList2.set(i, m28393a(arrayList2.get(i), 5, 0));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.f16393f.add(m28393a((Download) arrayList.get(i2), 5, 0));
            }
            Collections.sort(this.f16393f, C0909c.f6798a);
            try {
                this.f16390c.mo28312a();
            } catch (IOException e) {
                Log.m25599a("DownloadManager", "Failed to update index.", e);
            }
            ArrayList arrayList3 = new ArrayList(this.f16393f);
            for (int i3 = 0; i3 < this.f16393f.size(); i3++) {
                this.f16392e.obtainMessage(2, new DownloadUpdate(this.f16393f.get(i3), false, arrayList3, null)).sendToTarget();
            }
            m28372d();
        }

        /* renamed from: b */
        public final void m28375b(String str) {
            Download a = m28383a(str, true);
            if (a == null) {
                String valueOf = String.valueOf(str);
                Log.m25596b("DownloadManager", valueOf.length() != 0 ? "Failed to remove nonexistent download: ".concat(valueOf) : new String("Failed to remove nonexistent download: "));
                return;
            }
            m28378b(a, 5, 0);
            m28372d();
        }

        /* renamed from: d */
        public final void m28372d() {
            int i = 0;
            for (int i2 = 0; i2 < this.f16393f.size(); i2++) {
                Download download = this.f16393f.get(i2);
                Task task = this.f16394g.get(download.f16352a.f16411a);
                int i3 = download.f16353b;
                if (i3 == 0) {
                    task = m28388a(task, download);
                } else if (i3 == 1) {
                    m28377b(task);
                } else if (i3 == 2) {
                    Assertions.m25717a(task);
                    m28387a(task, download, i);
                } else if (i3 == 5 || i3 == 7) {
                    m28376b(task, download);
                } else {
                    throw new IllegalStateException();
                }
                if (task != null && !task.f16403d) {
                    i++;
                }
            }
        }

        /* renamed from: b */
        public final void m28381b() {
            for (Task task : this.f16394g.values()) {
                task.m28367a(true);
            }
            try {
                this.f16390c.mo28307b();
            } catch (IOException e) {
                Log.m25599a("DownloadManager", "Failed to update index.", e);
            }
            this.f16393f.clear();
            this.f16389b.quit();
            synchronized (this) {
                this.f16388a = true;
                notifyAll();
            }
        }

        /* renamed from: a */
        public final void m28382a(boolean z) {
            this.f16396i = z;
            m28372d();
        }

        /* renamed from: a */
        public final void m28384a(@Nullable String str, int i) {
            if (str == null) {
                for (int i2 = 0; i2 < this.f16393f.size(); i2++) {
                    m28394a(this.f16393f.get(i2), i);
                }
                try {
                    this.f16390c.mo28311a(i);
                } catch (IOException e) {
                    Log.m25599a("DownloadManager", "Failed to set manual stop reason", e);
                }
            } else {
                Download a = m28383a(str, false);
                if (a != null) {
                    m28394a(a, i);
                } else {
                    try {
                        this.f16390c.mo28308a(str, i);
                    } catch (IOException e2) {
                        String valueOf = String.valueOf(str);
                        Log.m25599a("DownloadManager", valueOf.length() != 0 ? "Failed to set manual stop reason: ".concat(valueOf) : new String("Failed to set manual stop reason: "), e2);
                    }
                }
            }
            m28372d();
        }

        /* renamed from: b */
        public final void m28377b(@Nullable Task task) {
            if (task != null) {
                Assertions.m25710b(!task.f16403d);
                task.m28367a(false);
            }
        }

        /* renamed from: b */
        public final void m28376b(@Nullable Task task, Download download) {
            if (task == null) {
                Task task2 = new Task(download.f16352a, this.f16391d.mo28329a(download.f16352a), download.f16359h, true, this.f16398k, this);
                this.f16394g.put(download.f16352a.f16411a, task2);
                task2.start();
            } else if (!task.f16403d) {
                task.m28367a(false);
            }
        }

        /* renamed from: b */
        public final Download m28378b(Download download, int i, int i2) {
            Assertions.m25710b((i == 3 || i == 4) ? false : true);
            Download a = m28393a(download, i, i2);
            m28379b(a);
            return a;
        }

        /* renamed from: a */
        public final void m28394a(Download download, int i) {
            if (i == 0) {
                if (download.f16353b == 1) {
                    m28378b(download, 0, 0);
                }
            } else if (i != download.f16357f) {
                int i2 = download.f16353b;
                if (i2 == 0 || i2 == 2) {
                    i2 = 1;
                }
                m28379b(new Download(download.f16352a, i2, download.f16354c, System.currentTimeMillis(), download.f16356e, i, 0, download.f16359h));
            }
        }

        /* renamed from: b */
        public final Download m28379b(Download download) {
            int i = download.f16353b;
            boolean z = true;
            Assertions.m25710b((i == 3 || i == 4) ? false : true);
            int a = m28385a(download.f16352a.f16411a);
            if (a == -1) {
                this.f16393f.add(download);
                Collections.sort(this.f16393f, C0909c.f6798a);
            } else {
                if (download.f16354c == this.f16393f.get(a).f16354c) {
                    z = false;
                }
                this.f16393f.set(a, download);
                if (z) {
                    Collections.sort(this.f16393f, C0909c.f6798a);
                }
            }
            try {
                this.f16390c.mo28310a(download);
            } catch (IOException e) {
                Log.m25599a("DownloadManager", "Failed to update index.", e);
            }
            this.f16392e.obtainMessage(2, new DownloadUpdate(download, false, new ArrayList(this.f16393f), null)).sendToTarget();
            return download;
        }

        /* renamed from: a */
        public final void m28386a(DownloadRequest downloadRequest, int i) {
            Download a = m28383a(downloadRequest.f16411a, true);
            long currentTimeMillis = System.currentTimeMillis();
            if (a != null) {
                m28379b(DownloadManager.m28415a(a, downloadRequest, i, currentTimeMillis));
            } else {
                m28379b(new Download(downloadRequest, i != 0 ? 1 : 0, currentTimeMillis, currentTimeMillis, -1L, i, 0));
            }
            m28372d();
        }

        @Nullable
        @CheckResult
        /* renamed from: a */
        public final Task m28388a(@Nullable Task task, Download download) {
            if (task != null) {
                Assertions.m25710b(!task.f16403d);
                task.m28367a(false);
                return task;
            } else if (!m28397a() || this.f16399l >= this.f16397j) {
                return null;
            } else {
                Download b = m28378b(download, 2, 0);
                Task task2 = new Task(b.f16352a, this.f16391d.mo28329a(b.f16352a), b.f16359h, false, this.f16398k, this);
                this.f16394g.put(b.f16352a.f16411a, task2);
                int i = this.f16399l;
                this.f16399l = i + 1;
                if (i == 0) {
                    sendEmptyMessageDelayed(11, 5000L);
                }
                task2.start();
                return task2;
            }
        }

        /* renamed from: a */
        public final void m28387a(Task task, Download download, int i) {
            Assertions.m25710b(!task.f16403d);
            if (!m28397a() || i >= this.f16397j) {
                m28378b(download, 0, 0);
                task.m28367a(false);
            }
        }

        /* renamed from: a */
        public final void m28389a(Task task, long j) {
            Download a = m28383a(task.f16400a.f16411a, false);
            Assertions.m25717a(a);
            Download download = a;
            if (j != download.f16356e && j != -1) {
                m28379b(new Download(download.f16352a, download.f16353b, download.f16354c, System.currentTimeMillis(), j, download.f16357f, download.f16358g, download.f16359h));
            }
        }

        /* renamed from: a */
        public final void m28390a(Task task) {
            String str = task.f16400a.f16411a;
            this.f16394g.remove(str);
            boolean z = task.f16403d;
            if (!z) {
                int i = this.f16399l - 1;
                this.f16399l = i;
                if (i == 0) {
                    removeMessages(11);
                }
            }
            if (task.f16406g) {
                m28372d();
                return;
            }
            Exception exc = task.f16407h;
            if (exc != null) {
                String valueOf = String.valueOf(task.f16400a);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
                sb.append("Task failed: ");
                sb.append(valueOf);
                sb.append(", ");
                sb.append(z);
                Log.m25599a("DownloadManager", sb.toString(), exc);
            }
            Download a = m28383a(str, false);
            Assertions.m25717a(a);
            Download download = a;
            int i2 = download.f16353b;
            if (i2 == 2) {
                Assertions.m25710b(!z);
                m28391a(download, exc);
            } else if (i2 == 5 || i2 == 7) {
                Assertions.m25710b(z);
                m28395a(download);
            } else {
                throw new IllegalStateException();
            }
            m28372d();
        }

        /* renamed from: a */
        public final void m28391a(Download download, @Nullable Exception exc) {
            Download download2 = new Download(download.f16352a, exc == null ? 3 : 4, download.f16354c, System.currentTimeMillis(), download.f16356e, download.f16357f, exc == null ? 0 : 1, download.f16359h);
            this.f16393f.remove(m28385a(download2.f16352a.f16411a));
            try {
                this.f16390c.mo28310a(download2);
            } catch (IOException e) {
                Log.m25599a("DownloadManager", "Failed to update index.", e);
            }
            this.f16392e.obtainMessage(2, new DownloadUpdate(download2, false, new ArrayList(this.f16393f), exc)).sendToTarget();
        }

        /* renamed from: a */
        public final void m28395a(Download download) {
            int i = 1;
            if (download.f16353b == 7) {
                if (download.f16357f == 0) {
                    i = 0;
                }
                m28378b(download, i, download.f16357f);
                m28372d();
                return;
            }
            this.f16393f.remove(m28385a(download.f16352a.f16411a));
            try {
                this.f16390c.mo28309a(download.f16352a.f16411a);
            } catch (IOException unused) {
                Log.m25596b("DownloadManager", "Failed to remove from database");
            }
            this.f16392e.obtainMessage(2, new DownloadUpdate(download, true, new ArrayList(this.f16393f), null)).sendToTarget();
        }

        /* renamed from: a */
        public final boolean m28397a() {
            return !this.f16396i && this.f16395h == 0;
        }

        @Nullable
        /* renamed from: a */
        public final Download m28383a(String str, boolean z) {
            int a = m28385a(str);
            if (a != -1) {
                return this.f16393f.get(a);
            }
            if (!z) {
                return null;
            }
            try {
                return this.f16390c.mo28417b(str);
            } catch (IOException e) {
                String valueOf = String.valueOf(str);
                Log.m25599a("DownloadManager", valueOf.length() != 0 ? "Failed to load download: ".concat(valueOf) : new String("Failed to load download: "), e);
                return null;
            }
        }

        /* renamed from: a */
        public final int m28385a(String str) {
            for (int i = 0; i < this.f16393f.size(); i++) {
                if (this.f16393f.get(i).f16352a.f16411a.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        /* renamed from: a */
        public static Download m28393a(Download download, int i, int i2) {
            return new Download(download.f16352a, i, download.f16354c, System.currentTimeMillis(), download.f16356e, i2, 0, download.f16359h);
        }

        /* renamed from: a */
        public static int m28392a(Download download, Download download2) {
            return Util.m25303b(download.f16354c, download2.f16354c);
        }
    }

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo28343a(DownloadManager downloadManager, Requirements requirements, int i);

        /* renamed from: a */
        void mo28342a(DownloadManager downloadManager, boolean z);

        /* renamed from: b */
        void mo28338b(DownloadManager downloadManager, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Task extends Thread implements Downloader.ProgressListener {

        /* renamed from: a */
        public final DownloadRequest f16400a;

        /* renamed from: b */
        public final Downloader f16401b;

        /* renamed from: c */
        public final DownloadProgress f16402c;

        /* renamed from: d */
        public final boolean f16403d;

        /* renamed from: e */
        public final int f16404e;
        @Nullable

        /* renamed from: f */
        public volatile InternalHandler f16405f;

        /* renamed from: g */
        public volatile boolean f16406g;
        @Nullable

        /* renamed from: h */
        public Exception f16407h;

        /* renamed from: i */
        public long f16408i;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.f16403d) {
                    this.f16401b.remove();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!this.f16406g) {
                        try {
                            this.f16401b.mo28324a(this);
                            break;
                        } catch (IOException e) {
                            if (!this.f16406g) {
                                long j2 = this.f16402c.f16409a;
                                if (j2 != j) {
                                    j = j2;
                                    i = 0;
                                }
                                i++;
                                if (i <= this.f16404e) {
                                    Thread.sleep(m28369a(i));
                                } else {
                                    throw e;
                                }
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e2) {
                this.f16407h = e2;
            }
            InternalHandler internalHandler = this.f16405f;
            if (internalHandler != null) {
                internalHandler.obtainMessage(9, this).sendToTarget();
            }
        }

        public Task(DownloadRequest downloadRequest, Downloader downloader, DownloadProgress downloadProgress, boolean z, int i, InternalHandler internalHandler) {
            this.f16400a = downloadRequest;
            this.f16401b = downloader;
            this.f16402c = downloadProgress;
            this.f16403d = z;
            this.f16404e = i;
            this.f16405f = internalHandler;
            this.f16408i = -1L;
        }

        /* renamed from: a */
        public void m28367a(boolean z) {
            if (z) {
                this.f16405f = null;
            }
            if (!this.f16406g) {
                this.f16406g = true;
                this.f16401b.cancel();
                interrupt();
            }
        }

        @Override // com.google.android.exoplayer2.offline.Downloader.ProgressListener
        /* renamed from: a */
        public void mo28330a(long j, long j2, float f) {
            DownloadProgress downloadProgress = this.f16402c;
            downloadProgress.f16409a = j2;
            downloadProgress.f16410b = f;
            if (j != this.f16408i) {
                this.f16408i = j;
                InternalHandler internalHandler = this.f16405f;
                if (internalHandler != null) {
                    internalHandler.obtainMessage(10, (int) (j >> 32), (int) j, this).sendToTarget();
                }
            }
        }

        /* renamed from: a */
        public static int m28369a(int i) {
            return Math.min((i - 1) * 1000, (int) TbsReaderView.ReaderCallback.GET_BAR_ANIMATING);
        }
    }

    /* renamed from: a */
    public void m28414a(Listener listener) {
        Assertions.m25717a(listener);
        this.f16375e.add(listener);
    }

    /* renamed from: b */
    public boolean m28407b() {
        return this.f16379i;
    }

    /* renamed from: c */
    public Requirements m28406c() {
        return this.f16383m.m28290b();
    }

    /* renamed from: d */
    public boolean m28405d() {
        return this.f16377g == 0 && this.f16376f == 0;
    }

    /* renamed from: e */
    public boolean m28404e() {
        return this.f16378h;
    }

    /* renamed from: f */
    public boolean m28403f() {
        return this.f16381k;
    }

    /* renamed from: g */
    public final void m28402g() {
        Iterator<Listener> it = this.f16375e.iterator();
        while (it.hasNext()) {
            it.next().mo28342a(this, this.f16381k);
        }
    }

    /* renamed from: h */
    public void m28401h() {
        m28408a(true);
    }

    /* renamed from: i */
    public void m28400i() {
        this.f16376f++;
        this.f16373c.obtainMessage(8).sendToTarget();
    }

    /* renamed from: j */
    public void m28399j() {
        m28408a(false);
    }

    /* renamed from: k */
    public final boolean m28398k() {
        boolean z;
        boolean z2 = true;
        if (!this.f16379i && this.f16380j != 0) {
            for (int i = 0; i < this.f16382l.size(); i++) {
                if (this.f16382l.get(i).f16353b == 0) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (this.f16381k == z) {
            z2 = false;
        }
        this.f16381k = z;
        return z2;
    }

    /* renamed from: a */
    public void m28412a(Requirements requirements) {
        if (!requirements.equals(this.f16383m.m28290b())) {
            this.f16383m.m28283f();
            this.f16383m = new RequirementsWatcher(this.f16372b, this.f16374d, requirements);
            m28411a(this.f16383m, this.f16383m.m28284e());
        }
    }

    /* renamed from: a */
    public List<Download> m28416a() {
        return this.f16382l;
    }

    /* renamed from: a */
    public void m28409a(@Nullable String str, int i) {
        this.f16376f++;
        this.f16373c.obtainMessage(3, i, 0, str).sendToTarget();
    }

    /* renamed from: a */
    public void m28413a(DownloadRequest downloadRequest, int i) {
        this.f16376f++;
        this.f16373c.obtainMessage(6, i, 0, downloadRequest).sendToTarget();
    }

    /* renamed from: a */
    public void m28410a(String str) {
        this.f16376f++;
        this.f16373c.obtainMessage(7, str).sendToTarget();
    }

    /* renamed from: a */
    public final void m28408a(boolean z) {
        if (this.f16379i != z) {
            this.f16379i = z;
            this.f16376f++;
            this.f16373c.obtainMessage(1, z ? 1 : 0, 0).sendToTarget();
            boolean k = m28398k();
            Iterator<Listener> it = this.f16375e.iterator();
            while (it.hasNext()) {
                it.next().mo28338b(this, z);
            }
            if (k) {
                m28402g();
            }
        }
    }

    /* renamed from: a */
    public final void m28411a(RequirementsWatcher requirementsWatcher, int i) {
        Requirements b = requirementsWatcher.m28290b();
        if (this.f16380j != i) {
            this.f16380j = i;
            this.f16376f++;
            this.f16373c.obtainMessage(2, i, 0).sendToTarget();
        }
        boolean k = m28398k();
        Iterator<Listener> it = this.f16375e.iterator();
        while (it.hasNext()) {
            it.next().mo28343a(this, b, i);
        }
        if (k) {
            m28402g();
        }
    }

    /* renamed from: a */
    public static Download m28415a(Download download, DownloadRequest downloadRequest, int i, long j) {
        int i2 = download.f16353b;
        return new Download(download.f16352a.m28363a(downloadRequest), (i2 == 5 || i2 == 7) ? 7 : i != 0 ? 1 : 0, (i2 == 5 || download.m28421c()) ? j : download.f16354c, j, -1L, i, 0);
    }
}
