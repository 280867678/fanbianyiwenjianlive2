package com.liulishuo.filedownloader.event;

import com.liulishuo.filedownloader.p250g.FileDownloadExecutors;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.Executor;

/* renamed from: com.liulishuo.filedownloader.event.a */
/* loaded from: classes2.dex */
public class DownloadEventPoolImpl implements IDownloadEventPool {

    /* renamed from: a */
    private final Executor f25219a = FileDownloadExecutors.m11353a(10, "EventPool");

    /* renamed from: b */
    private final HashMap<String, LinkedList<IDownloadListener>> f25220b = new HashMap<>();

    @Override // com.liulishuo.filedownloader.event.IDownloadEventPool
    /* renamed from: a */
    public boolean mo11383a(String str, IDownloadListener eVar) {
        boolean add;
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11333e(this, "setListener %s", str);
        }
        if (eVar != null) {
            LinkedList<IDownloadListener> linkedList = this.f25220b.get(str);
            if (linkedList == null) {
                synchronized (str.intern()) {
                    linkedList = this.f25220b.get(str);
                    if (linkedList == null) {
                        HashMap<String, LinkedList<IDownloadListener>> hashMap = this.f25220b;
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
    public boolean mo11381b(String str, IDownloadListener eVar) {
        boolean remove;
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11333e(this, "removeListener %s", str);
        }
        LinkedList<IDownloadListener> linkedList = this.f25220b.get(str);
        if (linkedList == null) {
            synchronized (str.intern()) {
                linkedList = this.f25220b.get(str);
            }
        }
        if (linkedList == null || eVar == null) {
            return false;
        }
        synchronized (str.intern()) {
            remove = linkedList.remove(eVar);
            if (linkedList.size() <= 0) {
                this.f25220b.remove(str);
            }
        }
        return remove;
    }

    @Override // com.liulishuo.filedownloader.event.IDownloadEventPool
    /* renamed from: a */
    public boolean mo11384a(IDownloadEvent cVar) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11333e(this, "publish %s", cVar.m11385b());
        }
        if (cVar != null) {
            String b = cVar.m11385b();
            LinkedList<IDownloadListener> linkedList = this.f25220b.get(b);
            if (linkedList == null) {
                synchronized (b.intern()) {
                    linkedList = this.f25220b.get(b);
                    if (linkedList == null) {
                        if (FileDownloadLog.f25240a) {
                            FileDownloadLog.m11335c(this, "No listener for this event %s", b);
                        }
                        return false;
                    }
                }
            }
            m11387a(linkedList, cVar);
            return true;
        }
        throw new IllegalArgumentException("event must not be null!");
    }

    @Override // com.liulishuo.filedownloader.event.IDownloadEventPool
    /* renamed from: b */
    public void mo11382b(final IDownloadEvent cVar) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11333e(this, "asyncPublishInNewThread %s", cVar.m11385b());
        }
        if (cVar != null) {
            this.f25219a.execute(new Runnable() { // from class: com.liulishuo.filedownloader.event.a.1
                @Override // java.lang.Runnable
                public void run() {
                    DownloadEventPoolImpl.this.mo11384a(cVar);
                }
            });
            return;
        }
        throw new IllegalArgumentException("event must not be null!");
    }

    /* renamed from: a */
    private void m11387a(LinkedList<IDownloadListener> linkedList, IDownloadEvent cVar) {
        Object[] array;
        for (Object obj : linkedList.toArray()) {
            if (obj != null && ((IDownloadListener) obj).mo11377a(cVar)) {
                break;
            }
        }
        if (cVar.f25224b != null) {
            cVar.f25224b.run();
        }
    }
}
