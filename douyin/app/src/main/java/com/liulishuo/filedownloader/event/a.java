package com.liulishuo.filedownloader.event;

import com.liulishuo.filedownloader.n0.c;
import com.liulishuo.filedownloader.n0.e;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.Executor;

/* compiled from: DownloadEventPoolImpl.java */
/* loaded from: classes2.dex */
public class a implements d {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f7837a = c.a(10, "EventPool");

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, LinkedList<e>> f7838b = new HashMap<>();

    /* compiled from: DownloadEventPoolImpl.java */
    /* renamed from: com.liulishuo.filedownloader.event.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0259a implements Runnable {
        final /* synthetic */ c o0;

        RunnableC0259a(c cVar) {
            this.o0 = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b(this.o0);
        }
    }

    @Override // com.liulishuo.filedownloader.event.d
    public boolean a(String str, e eVar) {
        boolean add;
        if (e.f7971a) {
            e.d(this, "setListener %s", str);
        }
        if (eVar != null) {
            LinkedList<e> linkedList = this.f7838b.get(str);
            if (linkedList == null) {
                synchronized (str.intern()) {
                    linkedList = this.f7838b.get(str);
                    if (linkedList == null) {
                        HashMap<String, LinkedList<e>> hashMap = this.f7838b;
                        LinkedList<e> linkedList2 = new LinkedList<>();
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

    @Override // com.liulishuo.filedownloader.event.d
    public boolean b(String str, e eVar) {
        boolean remove;
        if (e.f7971a) {
            e.d(this, "removeListener %s", str);
        }
        LinkedList<e> linkedList = this.f7838b.get(str);
        if (linkedList == null) {
            synchronized (str.intern()) {
                linkedList = this.f7838b.get(str);
            }
        }
        if (linkedList == null || eVar == null) {
            return false;
        }
        synchronized (str.intern()) {
            remove = linkedList.remove(eVar);
            if (linkedList.size() <= 0) {
                this.f7838b.remove(str);
            }
        }
        return remove;
    }

    @Override // com.liulishuo.filedownloader.event.d
    public void a(c cVar) {
        if (e.f7971a) {
            e.d(this, "asyncPublishInNewThread %s", cVar.a());
        }
        if (cVar != null) {
            this.f7837a.execute(new RunnableC0259a(cVar));
            return;
        }
        throw new IllegalArgumentException("event must not be null!");
    }

    @Override // com.liulishuo.filedownloader.event.d
    public boolean b(c cVar) {
        if (e.f7971a) {
            e.d(this, "publish %s", cVar.a());
        }
        if (cVar != null) {
            String a2 = cVar.a();
            LinkedList<e> linkedList = this.f7838b.get(a2);
            if (linkedList == null) {
                synchronized (a2.intern()) {
                    linkedList = this.f7838b.get(a2);
                    if (linkedList == null) {
                        if (e.f7971a) {
                            e.a(this, "No listener for this event %s", a2);
                        }
                        return false;
                    }
                }
            }
            a(linkedList, cVar);
            return true;
        }
        throw new IllegalArgumentException("event must not be null!");
    }

    private void a(LinkedList<e> linkedList, c cVar) {
        Object[] array;
        for (Object obj : linkedList.toArray()) {
            if (obj != null && ((e) obj).a(cVar)) {
                break;
            }
        }
        Runnable runnable = cVar.f7840a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
