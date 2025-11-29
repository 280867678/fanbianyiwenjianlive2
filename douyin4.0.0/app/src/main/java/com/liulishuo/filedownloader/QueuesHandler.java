package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseArray;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.liulishuo.filedownloader.ah */
/* loaded from: classes2.dex */
public class QueuesHandler implements IQueuesHandler {

    /* renamed from: a */
    static final int f27153a = 1;

    /* renamed from: b */
    static final int f27154b = 2;

    /* renamed from: c */
    static final int f27155c = 3;

    /* renamed from: d */
    private final SparseArray<Handler> f27156d = new SparseArray<>();

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: a */
    public boolean mo14125a(FileDownloadListener lVar) {
        int hashCode = lVar.hashCode();
        List<BaseDownloadTask.AbstractC4767b> a = FileDownloadList.m13655a().m13653a(hashCode, lVar);
        if (m14128a(hashCode, a, lVar, false)) {
            return false;
        }
        for (BaseDownloadTask.AbstractC4767b bVar : a) {
            bVar.mo13919X();
        }
        return true;
    }

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: b */
    public boolean mo14121b(FileDownloadListener lVar) {
        C4776b bVar = new C4776b();
        int hashCode = bVar.hashCode();
        List<BaseDownloadTask.AbstractC4767b> a = FileDownloadList.m13655a().m13653a(hashCode, lVar);
        if (m14128a(hashCode, a, lVar, true)) {
            return false;
        }
        HandlerThread handlerThread = new HandlerThread(FileDownloadUtils.m13706a("filedownloader serial thread %s-%d", lVar, Integer.valueOf(hashCode)));
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), bVar);
        bVar.m14117a(handler);
        bVar.m14115a(a);
        bVar.m14118a(0);
        synchronized (this.f27156d) {
            this.f27156d.put(hashCode, handler);
        }
        return true;
    }

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: a */
    public void mo14130a() {
        for (int i = 0; i < this.f27156d.size(); i++) {
            m14127a(this.f27156d.get(this.f27156d.keyAt(i)));
        }
    }

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: a */
    public void mo14124a(List<Integer> list) {
        for (Integer num : list) {
            m14122b(this.f27156d.get(num.intValue()));
        }
    }

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: b */
    public int mo14123b() {
        return this.f27156d.size();
    }

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: a */
    public boolean mo14129a(int i) {
        return this.f27156d.get(i) != null;
    }

    /* renamed from: a */
    private boolean m14128a(int i, List<BaseDownloadTask.AbstractC4767b> list, FileDownloadListener lVar, boolean z) {
        if (FileDownloadMonitor.m13524c()) {
            FileDownloadMonitor.m13525b().m13523a(list.size(), true, lVar);
        }
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13735e(FileDownloader.class, "start list attachKey[%d] size[%d] listener[%s] isSerial[%B]", Integer.valueOf(i), Integer.valueOf(list.size()), lVar, Boolean.valueOf(z));
        }
        if (list != null && !list.isEmpty()) {
            return false;
        }
        FileDownloadLog.m13736d(FileDownloader.class, "Tasks with the listener can't start, because can't find any task with the provided listener, maybe tasks instance has been started in the past, so they are all are inUsing, if in this case, you can use [BaseDownloadTask#reuse] to reuse theme first then start again: [%s, %B]", lVar, Boolean.valueOf(z));
        return true;
    }

    /* compiled from: QueuesHandler.java */
    /* renamed from: com.liulishuo.filedownloader.ah$b */
    /* loaded from: classes2.dex */
    private class C4776b implements Handler.Callback {

        /* renamed from: b */
        private Handler f27160b;

        /* renamed from: c */
        private List<BaseDownloadTask.AbstractC4767b> f27161c;

        /* renamed from: d */
        private int f27162d = 0;

        /* renamed from: e */
        private C4775a f27163e = new C4775a(new WeakReference(this));

        C4776b() {
        }

        /* renamed from: a */
        public void m14117a(Handler handler) {
            this.f27160b = handler;
        }

        /* renamed from: a */
        public void m14115a(List<BaseDownloadTask.AbstractC4767b> list) {
            this.f27161c = list;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                if (message.arg1 >= this.f27161c.size()) {
                    synchronized (QueuesHandler.this.f27156d) {
                        QueuesHandler.this.f27156d.remove(this.f27161c.get(0).mo13924S());
                    }
                    Handler handler = this.f27160b;
                    FileDownloadListener lVar = null;
                    if (!(handler == null || handler.getLooper() == null)) {
                        this.f27160b.getLooper().quit();
                        this.f27160b = null;
                        this.f27161c = null;
                        this.f27163e = null;
                    }
                    if (FileDownloadLog.f27424a) {
                        Object[] objArr = new Object[2];
                        List<BaseDownloadTask.AbstractC4767b> list = this.f27161c;
                        if (!(list == null || list.get(0) == null)) {
                            lVar = this.f27161c.get(0).mo13927P().mo13871t();
                        }
                        objArr[0] = lVar;
                        objArr[1] = Integer.valueOf(message.arg1);
                        FileDownloadLog.m13737c(C4776b.class, "final serial %s %d", objArr);
                    }
                    return true;
                }
                this.f27162d = message.arg1;
                BaseDownloadTask.AbstractC4767b bVar = this.f27161c.get(this.f27162d);
                synchronized (bVar.mo13917Z()) {
                    if (bVar.mo13927P().mo13941B() == 0 && !FileDownloadList.m13655a().m13652a(bVar)) {
                        bVar.mo13927P().mo13900b(this.f27163e.m14120a(this.f27162d + 1));
                        bVar.mo13919X();
                    }
                    if (FileDownloadLog.f27424a) {
                        FileDownloadLog.m13737c(C4776b.class, "direct go next by not contains %s %d", bVar, Integer.valueOf(message.arg1));
                    }
                    m14118a(message.arg1 + 1);
                    return true;
                }
            } else if (message.what == 2) {
                m14119a();
            } else if (message.what == 3) {
                m14114b();
            }
            return true;
        }

        /* renamed from: a */
        public void m14119a() {
            this.f27161c.get(this.f27162d).mo13927P().mo13894c(this.f27163e);
            this.f27160b.removeCallbacksAndMessages(null);
        }

        /* renamed from: b */
        public void m14114b() {
            m14118a(this.f27162d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14118a(int i) {
            Handler handler = this.f27160b;
            if (handler == null || this.f27161c == null) {
                FileDownloadLog.m13736d(this, "need go next %d, but params is not ready %s %s", Integer.valueOf(i), this.f27160b, this.f27161c);
                return;
            }
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = 1;
            obtainMessage.arg1 = i;
            if (FileDownloadLog.f27424a) {
                Object[] objArr = new Object[2];
                List<BaseDownloadTask.AbstractC4767b> list = this.f27161c;
                FileDownloadListener lVar = null;
                if (!(list == null || list.get(0) == null)) {
                    lVar = this.f27161c.get(0).mo13927P().mo13871t();
                }
                objArr[0] = lVar;
                objArr[1] = Integer.valueOf(obtainMessage.arg1);
                FileDownloadLog.m13737c(C4776b.class, "start next %s %s", objArr);
            }
            this.f27160b.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: QueuesHandler.java */
    /* renamed from: com.liulishuo.filedownloader.ah$a */
    /* loaded from: classes2.dex */
    public static class C4775a implements BaseDownloadTask.AbstractC4766a {

        /* renamed from: a */
        private final WeakReference<C4776b> f27157a;

        /* renamed from: b */
        private int f27158b;

        private C4775a(WeakReference<C4776b> weakReference) {
            this.f27157a = weakReference;
        }

        /* renamed from: a */
        public BaseDownloadTask.AbstractC4766a m14120a(int i) {
            this.f27158b = i;
            return this;
        }

        @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4766a
        /* renamed from: a */
        public void mo13722a(BaseDownloadTask aVar) {
            WeakReference<C4776b> weakReference = this.f27157a;
            if (weakReference != null && weakReference.get() != null) {
                this.f27157a.get().m14118a(this.f27158b);
            }
        }
    }

    /* renamed from: a */
    private void m14127a(Handler handler) {
        handler.sendEmptyMessage(2);
    }

    /* renamed from: b */
    private void m14122b(Handler handler) {
        handler.sendEmptyMessage(3);
    }
}
