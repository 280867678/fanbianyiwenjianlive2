package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.liulishuo.filedownloader.p250g.FileDownloadExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.liulishuo.filedownloader.m */
/* loaded from: classes2.dex */
public class FileDownloadMessageStation {

    /* renamed from: a */
    static final int f25303a = 1;

    /* renamed from: b */
    static final int f25304b = 2;

    /* renamed from: c */
    public static final int f25305c = 10;

    /* renamed from: d */
    public static final int f25306d = 5;

    /* renamed from: e */
    static int f25307e = 10;

    /* renamed from: f */
    static int f25308f = 5;

    /* renamed from: g */
    private final Executor f25309g;

    /* renamed from: h */
    private final Handler f25310h;

    /* renamed from: i */
    private final LinkedBlockingQueue<IFileDownloadMessenger> f25311i;

    /* renamed from: j */
    private final Object f25312j;

    /* renamed from: k */
    private final ArrayList<IFileDownloadMessenger> f25313k;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadMessageStation.java */
    /* renamed from: com.liulishuo.filedownloader.m$a */
    /* loaded from: classes2.dex */
    public static final class C4446a {

        /* renamed from: a */
        private static final FileDownloadMessageStation f25316a = new FileDownloadMessageStation();

        private C4446a() {
        }
    }

    /* renamed from: a */
    public static FileDownloadMessageStation m11236a() {
        return C4446a.f25316a;
    }

    private FileDownloadMessageStation() {
        this.f25309g = FileDownloadExecutors.m11353a(5, "BlockCompleted");
        this.f25312j = new Object();
        this.f25313k = new ArrayList<>();
        this.f25310h = new Handler(Looper.getMainLooper(), new C4447b());
        this.f25311i = new LinkedBlockingQueue<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11234a(IFileDownloadMessenger yVar) {
        m11233a(yVar, false);
    }

    /* renamed from: a */
    void m11233a(final IFileDownloadMessenger yVar, boolean z) {
        if (yVar.mo10928c()) {
            yVar.mo10930b();
        } else if (yVar.mo10926d()) {
            this.f25309g.execute(new Runnable() { // from class: com.liulishuo.filedownloader.m.1
                @Override // java.lang.Runnable
                public void run() {
                    yVar.mo10930b();
                }
            });
        } else {
            if (!m11232b() && !this.f25311i.isEmpty()) {
                synchronized (this.f25312j) {
                    if (!this.f25311i.isEmpty()) {
                        Iterator<IFileDownloadMessenger> it = this.f25311i.iterator();
                        while (it.hasNext()) {
                            m11231b(it.next());
                        }
                    }
                    this.f25311i.clear();
                }
            }
            if (!m11232b() || z) {
                m11231b(yVar);
            } else {
                m11229c(yVar);
            }
        }
    }

    /* renamed from: b */
    private void m11231b(IFileDownloadMessenger yVar) {
        Handler handler = this.f25310h;
        handler.sendMessage(handler.obtainMessage(1, yVar));
    }

    /* renamed from: c */
    private void m11229c(IFileDownloadMessenger yVar) {
        synchronized (this.f25312j) {
            this.f25311i.offer(yVar);
        }
        m11230c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m11230c() {
        int i;
        synchronized (this.f25312j) {
            if (this.f25313k.isEmpty()) {
                if (!this.f25311i.isEmpty()) {
                    if (!m11232b()) {
                        this.f25311i.drainTo(this.f25313k);
                        i = 0;
                    } else {
                        i = f25307e;
                        int min = Math.min(this.f25311i.size(), f25308f);
                        for (int i2 = 0; i2 < min; i2++) {
                            this.f25313k.add(this.f25311i.remove());
                        }
                    }
                    Handler handler = this.f25310h;
                    handler.sendMessageDelayed(handler.obtainMessage(2, this.f25313k), i);
                }
            }
        }
    }

    /* compiled from: FileDownloadMessageStation.java */
    /* renamed from: com.liulishuo.filedownloader.m$b */
    /* loaded from: classes2.dex */
    private static class C4447b implements Handler.Callback {
        private C4447b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((IFileDownloadMessenger) message.obj).mo10930b();
            } else if (message.what == 2) {
                m11227a((ArrayList) message.obj);
                FileDownloadMessageStation.m11236a().m11230c();
            }
            return true;
        }

        /* renamed from: a */
        private void m11227a(ArrayList<IFileDownloadMessenger> arrayList) {
            Iterator<IFileDownloadMessenger> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo10930b();
            }
            arrayList.clear();
        }
    }

    /* renamed from: b */
    public static boolean m11232b() {
        return f25307e > 0;
    }
}
