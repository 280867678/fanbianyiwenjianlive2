package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.liulishuo.filedownloader.p274g.FileDownloadExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.liulishuo.filedownloader.m */
/* loaded from: classes2.dex */
public class FileDownloadMessageStation {

    /* renamed from: a */
    static final int f27487a = 1;

    /* renamed from: b */
    static final int f27488b = 2;

    /* renamed from: c */
    public static final int f27489c = 10;

    /* renamed from: d */
    public static final int f27490d = 5;

    /* renamed from: e */
    static int f27491e = 10;

    /* renamed from: f */
    static int f27492f = 5;

    /* renamed from: g */
    private final Executor f27493g;

    /* renamed from: h */
    private final Handler f27494h;

    /* renamed from: i */
    private final LinkedBlockingQueue<IFileDownloadMessenger> f27495i;

    /* renamed from: j */
    private final Object f27496j;

    /* renamed from: k */
    private final ArrayList<IFileDownloadMessenger> f27497k;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadMessageStation.java */
    /* renamed from: com.liulishuo.filedownloader.m$a */
    /* loaded from: classes2.dex */
    public static final class C4835a {

        /* renamed from: a */
        private static final FileDownloadMessageStation f27500a = new FileDownloadMessageStation();

        private C4835a() {
        }
    }

    /* renamed from: a */
    public static FileDownloadMessageStation m13638a() {
        return C4835a.f27500a;
    }

    private FileDownloadMessageStation() {
        this.f27493g = FileDownloadExecutors.m13755a(5, "BlockCompleted");
        this.f27496j = new Object();
        this.f27497k = new ArrayList<>();
        this.f27494h = new Handler(Looper.getMainLooper(), new C4836b());
        this.f27495i = new LinkedBlockingQueue<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13636a(IFileDownloadMessenger yVar) {
        m13635a(yVar, false);
    }

    /* renamed from: a */
    void m13635a(final IFileDownloadMessenger yVar, boolean z) {
        if (yVar.mo13330c()) {
            yVar.mo13332b();
        } else if (yVar.mo13328d()) {
            this.f27493g.execute(new Runnable() { // from class: com.liulishuo.filedownloader.m.1
                @Override // java.lang.Runnable
                public void run() {
                    yVar.mo13332b();
                }
            });
        } else {
            if (!m13634b() && !this.f27495i.isEmpty()) {
                synchronized (this.f27496j) {
                    if (!this.f27495i.isEmpty()) {
                        Iterator<IFileDownloadMessenger> it = this.f27495i.iterator();
                        while (it.hasNext()) {
                            m13633b(it.next());
                        }
                    }
                    this.f27495i.clear();
                }
            }
            if (!m13634b() || z) {
                m13633b(yVar);
            } else {
                m13631c(yVar);
            }
        }
    }

    /* renamed from: b */
    private void m13633b(IFileDownloadMessenger yVar) {
        Handler handler = this.f27494h;
        handler.sendMessage(handler.obtainMessage(1, yVar));
    }

    /* renamed from: c */
    private void m13631c(IFileDownloadMessenger yVar) {
        synchronized (this.f27496j) {
            this.f27495i.offer(yVar);
        }
        m13632c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m13632c() {
        int i;
        synchronized (this.f27496j) {
            if (this.f27497k.isEmpty()) {
                if (!this.f27495i.isEmpty()) {
                    if (!m13634b()) {
                        this.f27495i.drainTo(this.f27497k);
                        i = 0;
                    } else {
                        i = f27491e;
                        int min = Math.min(this.f27495i.size(), f27492f);
                        for (int i2 = 0; i2 < min; i2++) {
                            this.f27497k.add(this.f27495i.remove());
                        }
                    }
                    Handler handler = this.f27494h;
                    handler.sendMessageDelayed(handler.obtainMessage(2, this.f27497k), i);
                }
            }
        }
    }

    /* compiled from: FileDownloadMessageStation.java */
    /* renamed from: com.liulishuo.filedownloader.m$b */
    /* loaded from: classes2.dex */
    private static class C4836b implements Handler.Callback {
        private C4836b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((IFileDownloadMessenger) message.obj).mo13332b();
            } else if (message.what == 2) {
                m13629a((ArrayList) message.obj);
                FileDownloadMessageStation.m13638a().m13632c();
            }
            return true;
        }

        /* renamed from: a */
        private void m13629a(ArrayList<IFileDownloadMessenger> arrayList) {
            Iterator<IFileDownloadMessenger> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo13332b();
            }
            arrayList.clear();
        }
    }

    /* renamed from: b */
    public static boolean m13634b() {
        return f27491e > 0;
    }
}
