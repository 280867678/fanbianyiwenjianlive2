package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseArray;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.liulishuo.filedownloader.ah */
/* loaded from: classes2.dex */
public class QueuesHandler implements IQueuesHandler {

    /* renamed from: a */
    static final int f24969a = 1;

    /* renamed from: b */
    static final int f24970b = 2;

    /* renamed from: c */
    static final int f24971c = 3;

    /* renamed from: d */
    private final SparseArray<Handler> f24972d = new SparseArray<>();

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: a */
    public boolean mo11723a(FileDownloadListener lVar) {
        int hashCode = lVar.hashCode();
        List<BaseDownloadTask.AbstractC4378b> a = FileDownloadList.m11253a().m11251a(hashCode, lVar);
        if (m11726a(hashCode, a, lVar, false)) {
            return false;
        }
        for (BaseDownloadTask.AbstractC4378b bVar : a) {
            bVar.mo11517X();
        }
        return true;
    }

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: b */
    public boolean mo11719b(FileDownloadListener lVar) {
        C4387b bVar = new C4387b();
        int hashCode = bVar.hashCode();
        List<BaseDownloadTask.AbstractC4378b> a = FileDownloadList.m11253a().m11251a(hashCode, lVar);
        if (m11726a(hashCode, a, lVar, true)) {
            return false;
        }
        HandlerThread handlerThread = new HandlerThread(FileDownloadUtils.m11304a("filedownloader serial thread %s-%d", lVar, Integer.valueOf(hashCode)));
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), bVar);
        bVar.m11715a(handler);
        bVar.m11713a(a);
        bVar.m11716a(0);
        synchronized (this.f24972d) {
            this.f24972d.put(hashCode, handler);
        }
        return true;
    }

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: a */
    public void mo11728a() {
        for (int i = 0; i < this.f24972d.size(); i++) {
            m11725a(this.f24972d.get(this.f24972d.keyAt(i)));
        }
    }

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: a */
    public void mo11722a(List<Integer> list) {
        for (Integer num : list) {
            m11720b(this.f24972d.get(num.intValue()));
        }
    }

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: b */
    public int mo11721b() {
        return this.f24972d.size();
    }

    @Override // com.liulishuo.filedownloader.IQueuesHandler
    /* renamed from: a */
    public boolean mo11727a(int i) {
        return this.f24972d.get(i) != null;
    }

    /* renamed from: a */
    private boolean m11726a(int i, List<BaseDownloadTask.AbstractC4378b> list, FileDownloadListener lVar, boolean z) {
        if (FileDownloadMonitor.m11122c()) {
            FileDownloadMonitor.m11123b().m11121a(list.size(), true, lVar);
        }
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11333e(FileDownloader.class, "start list attachKey[%d] size[%d] listener[%s] isSerial[%B]", Integer.valueOf(i), Integer.valueOf(list.size()), lVar, Boolean.valueOf(z));
        }
        if (list != null && !list.isEmpty()) {
            return false;
        }
        FileDownloadLog.m11334d(FileDownloader.class, "Tasks with the listener can't start, because can't find any task with the provided listener, maybe tasks instance has been started in the past, so they are all are inUsing, if in this case, you can use [BaseDownloadTask#reuse] to reuse theme first then start again: [%s, %B]", lVar, Boolean.valueOf(z));
        return true;
    }

    /* compiled from: QueuesHandler.java */
    /* renamed from: com.liulishuo.filedownloader.ah$b */
    /* loaded from: classes2.dex */
    private class C4387b implements Handler.Callback {

        /* renamed from: b */
        private Handler f24976b;

        /* renamed from: c */
        private List<BaseDownloadTask.AbstractC4378b> f24977c;

        /* renamed from: d */
        private int f24978d = 0;

        /* renamed from: e */
        private C4386a f24979e = new C4386a(new WeakReference(this));

        C4387b() {
        }

        /* renamed from: a */
        public void m11715a(Handler handler) {
            this.f24976b = handler;
        }

        /* renamed from: a */
        public void m11713a(List<BaseDownloadTask.AbstractC4378b> list) {
            this.f24977c = list;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                if (message.arg1 >= this.f24977c.size()) {
                    synchronized (QueuesHandler.this.f24972d) {
                        QueuesHandler.this.f24972d.remove(this.f24977c.get(0).mo11522S());
                    }
                    Handler handler = this.f24976b;
                    FileDownloadListener lVar = null;
                    if (!(handler == null || handler.getLooper() == null)) {
                        this.f24976b.getLooper().quit();
                        this.f24976b = null;
                        this.f24977c = null;
                        this.f24979e = null;
                    }
                    if (FileDownloadLog.f25240a) {
                        Object[] objArr = new Object[2];
                        List<BaseDownloadTask.AbstractC4378b> list = this.f24977c;
                        if (!(list == null || list.get(0) == null)) {
                            lVar = this.f24977c.get(0).mo11525P().mo11469t();
                        }
                        objArr[0] = lVar;
                        objArr[1] = Integer.valueOf(message.arg1);
                        FileDownloadLog.m11335c(C4387b.class, "final serial %s %d", objArr);
                    }
                    return true;
                }
                this.f24978d = message.arg1;
                BaseDownloadTask.AbstractC4378b bVar = this.f24977c.get(this.f24978d);
                synchronized (bVar.mo11515Z()) {
                    if (bVar.mo11525P().mo11539B() == 0 && !FileDownloadList.m11253a().m11250a(bVar)) {
                        bVar.mo11525P().mo11498b(this.f24979e.m11718a(this.f24978d + 1));
                        bVar.mo11517X();
                    }
                    if (FileDownloadLog.f25240a) {
                        FileDownloadLog.m11335c(C4387b.class, "direct go next by not contains %s %d", bVar, Integer.valueOf(message.arg1));
                    }
                    m11716a(message.arg1 + 1);
                    return true;
                }
            } else if (message.what == 2) {
                m11717a();
            } else if (message.what == 3) {
                m11712b();
            }
            return true;
        }

        /* renamed from: a */
        public void m11717a() {
            this.f24977c.get(this.f24978d).mo11525P().mo11492c(this.f24979e);
            this.f24976b.removeCallbacksAndMessages(null);
        }

        /* renamed from: b */
        public void m11712b() {
            m11716a(this.f24978d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m11716a(int i) {
            Handler handler = this.f24976b;
            if (handler == null || this.f24977c == null) {
                FileDownloadLog.m11334d(this, "need go next %d, but params is not ready %s %s", Integer.valueOf(i), this.f24976b, this.f24977c);
                return;
            }
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = 1;
            obtainMessage.arg1 = i;
            if (FileDownloadLog.f25240a) {
                Object[] objArr = new Object[2];
                List<BaseDownloadTask.AbstractC4378b> list = this.f24977c;
                FileDownloadListener lVar = null;
                if (!(list == null || list.get(0) == null)) {
                    lVar = this.f24977c.get(0).mo11525P().mo11469t();
                }
                objArr[0] = lVar;
                objArr[1] = Integer.valueOf(obtainMessage.arg1);
                FileDownloadLog.m11335c(C4387b.class, "start next %s %s", objArr);
            }
            this.f24976b.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: QueuesHandler.java */
    /* renamed from: com.liulishuo.filedownloader.ah$a */
    /* loaded from: classes2.dex */
    public static class C4386a implements BaseDownloadTask.AbstractC4377a {

        /* renamed from: a */
        private final WeakReference<C4387b> f24973a;

        /* renamed from: b */
        private int f24974b;

        private C4386a(WeakReference<C4387b> weakReference) {
            this.f24973a = weakReference;
        }

        /* renamed from: a */
        public BaseDownloadTask.AbstractC4377a m11718a(int i) {
            this.f24974b = i;
            return this;
        }

        @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4377a
        /* renamed from: a */
        public void mo11320a(BaseDownloadTask aVar) {
            WeakReference<C4387b> weakReference = this.f24973a;
            if (weakReference != null && weakReference.get() != null) {
                this.f24973a.get().m11716a(this.f24974b);
            }
        }
    }

    /* renamed from: a */
    private void m11725a(Handler handler) {
        handler.sendEmptyMessage(2);
    }

    /* renamed from: b */
    private void m11720b(Handler handler) {
        handler.sendEmptyMessage(3);
    }
}
