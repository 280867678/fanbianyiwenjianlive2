package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.p250g.FileDownloadExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.liulishuo.filedownloader.message.e */
/* loaded from: classes2.dex */
public class MessageSnapshotThreadPool {

    /* renamed from: a */
    private final List<C4452a> f25347a = new ArrayList();

    /* renamed from: b */
    private final MessageSnapshotFlow.AbstractC4451b f25348b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessageSnapshotThreadPool(int i, MessageSnapshotFlow.AbstractC4451b bVar) {
        this.f25348b = bVar;
        for (int i2 = 0; i2 < i; i2++) {
            this.f25347a.add(new C4452a(i2));
        }
    }

    /* renamed from: a */
    public void m11198a(MessageSnapshot messageSnapshot) {
        C4452a aVar = null;
        try {
            synchronized (this.f25347a) {
                int c = messageSnapshot.mo11221c();
                Iterator<C4452a> it = this.f25347a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C4452a next = it.next();
                    if (next.f25350b.contains(Integer.valueOf(c))) {
                        aVar = next;
                        break;
                    }
                }
                if (aVar == null) {
                    int i = 0;
                    Iterator<C4452a> it2 = this.f25347a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        C4452a next2 = it2.next();
                        if (next2.f25350b.size() <= 0) {
                            aVar = next2;
                            break;
                        } else if (i == 0 || next2.f25350b.size() < i) {
                            i = next2.f25350b.size();
                            aVar = next2;
                        }
                    }
                }
                aVar.m11196a(c);
            }
        } finally {
            aVar.m11195a(messageSnapshot);
        }
    }

    /* compiled from: MessageSnapshotThreadPool.java */
    /* renamed from: com.liulishuo.filedownloader.message.e$a */
    /* loaded from: classes2.dex */
    public class C4452a {

        /* renamed from: b */
        private final List<Integer> f25350b = new ArrayList();

        /* renamed from: c */
        private final Executor f25351c;

        public C4452a(int i) {
            this.f25351c = FileDownloadExecutors.m11353a(1, "Flow-" + i);
        }

        /* renamed from: a */
        public void m11196a(int i) {
            this.f25350b.add(Integer.valueOf(i));
        }

        /* renamed from: a */
        public void m11195a(final MessageSnapshot messageSnapshot) {
            this.f25351c.execute(new Runnable() { // from class: com.liulishuo.filedownloader.message.e.a.1
                @Override // java.lang.Runnable
                public void run() {
                    MessageSnapshotThreadPool.this.f25348b.mo11066a(messageSnapshot);
                    C4452a.this.f25350b.remove(Integer.valueOf(messageSnapshot.mo11221c()));
                }
            });
        }
    }
}
