package com.liulishuo.filedownloader.event;

import com.liulishuo.filedownloader.p274g.FileDownloadExecutors;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.Executor;

/* renamed from: com.liulishuo.filedownloader.event.a */
/* loaded from: classes2.dex */
public class DownloadEventPoolImpl implements IDownloadEventPool {

    /* renamed from: a */
    private final Executor f27403a = FileDownloadExecutors.m13755a(10, "EventPool");

    /* renamed from: b */
    private final HashMap<String, LinkedList<IDownloadListener>> f27404b = new HashMap<>();

    @Override // com.liulishuo.filedownloader.event.IDownloadEventPool
    /* renamed from: a */
    public boolean mo13785a(String str, IDownloadListener eVar) {
        boolean add;
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13735e(this, "setListener %s", str);
        }
        if (eVar != null) {
            LinkedList<IDownloadListener> linkedList = this.f27404b.get(str);
            if (linkedList == null) {
                synchronized (str.intern()) {
                    linkedList = this.f27404b.get(str);
                    if (linkedList == null) {
                        HashMap<String, LinkedList<IDownloadListener>> hashMap = this.f27404b;
                        LinkedList<IDownloadListener> linkedList2 = new LinkedList<>();
                        hashMap.put(str, linkedList2);
                        linkedList = linkedList2;
                    }
                }
            }
            synchronized (str.intern()) {
                add = linkedList.add(eVar);
            }
            return add;
        }
        throw new IllegalArgumentException("listener must not be null!");
    }

    @Override // com.liulishuo.filedownloader.event.IDownloadEventPool
    /* renamed from: b */
    public boolean mo13783b(String str, IDownloadListener eVar) {
        boolean remove;
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13735e(this, "removeListener %s", str);
        }
        LinkedList<IDownloadListener> linkedList = this.f27404b.get(str);
        if (linkedList == null) {
            synchronized (str.intern()) {
                linkedList = this.f27404b.get(str);
            }
        }
        if (linkedList == null || eVar == null) {
            return false;
        }
        synchronized (str.intern()) {
            remove = linkedList.remove(eVar);
            if (linkedList.size() <= 0) {
                this.f27404b.remove(str);
            }
        }
        return remove;
    }

    @Override // com.liulishuo.filedownloader.event.IDownloadEventPool
    /* renamed from: a */
    public boolean mo13786a(IDownloadEvent cVar) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13735e(this, "publish %s", cVar.m13787b());
        }
        if (cVar != null) {
            String b = cVar.m13787b();
            LinkedList<IDownloadListener> linkedList = this.f27404b.get(b);
            if (linkedList == null) {
                synchronized (b.intern()) {
                    linkedList = this.f27404b.get(b);
                    if (linkedList == null) {
                        if (FileDownloadLog.f27424a) {
                            FileDownloadLog.m13737c(this, "No listener for this event %s", b);
                        }
                        return false;
                    }
                }
            }
            m13789a(linkedList, cVar);
            return true;
        }
        throw new IllegalArgumentException("event must not be null!");
    }

    @Override // com.liulishuo.filedownloader.event.IDownloadEventPool
    /* renamed from: b */
    public void mo13784b(final IDownloadEvent cVar) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13735e(this, "asyncPublishInNewThread %s", cVar.m13787b());
        }
        if (cVar != null) {
            this.f27403a.execute(new Runnable() { // from class: com.liulishuo.filedownloader.event.a.1
                @Override // java.lang.Runnable
                public void run() {
                    DownloadEventPoolImpl.this.mo13786a(cVar);
                }
            });
            return;
        }
        throw new IllegalArgumentException("event must not be null!");
    }

    /* renamed from: a */
    private void m13789a(LinkedList<IDownloadListener> linkedList, IDownloadEvent cVar) {
        Object[] array;
        for (Object obj : linkedList.toArray()) {
            if (obj != null && ((IDownloadListener) obj).mo13779a(cVar)) {
                break;
            }
        }
        if (cVar.f27408b != null) {
            cVar.f27408b.run();
        }
    }
}
