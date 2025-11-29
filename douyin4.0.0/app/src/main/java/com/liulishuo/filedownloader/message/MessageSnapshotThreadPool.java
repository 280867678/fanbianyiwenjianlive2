package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.p274g.FileDownloadExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.liulishuo.filedownloader.message.e */
/* loaded from: classes2.dex */
public class MessageSnapshotThreadPool {

    /* renamed from: a */
    private final List<C4841a> f27531a = new ArrayList();

    /* renamed from: b */
    private final MessageSnapshotFlow.AbstractC4840b f27532b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessageSnapshotThreadPool(int i, MessageSnapshotFlow.AbstractC4840b bVar) {
        this.f27532b = bVar;
        for (int i2 = 0; i2 < i; i2++) {
            this.f27531a.add(new C4841a(i2));
        }
    }

    /* renamed from: a */
    public void m13600a(MessageSnapshot messageSnapshot) {
        C4841a aVar = null;
        try {
            synchronized (this.f27531a) {
                int c = messageSnapshot.mo13623c();
                Iterator<C4841a> it = this.f27531a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C4841a next = it.next();
                    if (next.f27534b.contains(Integer.valueOf(c))) {
                        aVar = next;
                        break;
                    }
                }
                if (aVar == null) {
                    int i = 0;
                    Iterator<C4841a> it2 = this.f27531a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        C4841a next2 = it2.next();
                        if (next2.f27534b.size() <= 0) {
                            aVar = next2;
                            break;
                        } else if (i == 0 || next2.f27534b.size() < i) {
                            i = next2.f27534b.size();
                            aVar = next2;
                        }
                    }
                }
                aVar.m13598a(c);
            }
        } finally {
            aVar.m13597a(messageSnapshot);
        }
    }

    /* compiled from: MessageSnapshotThreadPool.java */
    /* renamed from: com.liulishuo.filedownloader.message.e$a */
    /* loaded from: classes2.dex */
    public class C4841a {

        /* renamed from: b */
        private final List<Integer> f27534b = new ArrayList();

        /* renamed from: c */
        private final Executor f27535c;

        public C4841a(int i) {
            this.f27535c = FileDownloadExecutors.m13755a(1, "Flow-" + i);
        }

        /* renamed from: a */
        public void m13598a(int i) {
            this.f27534b.add(Integer.valueOf(i));
        }

        /* renamed from: a */
        public void m13597a(final MessageSnapshot messageSnapshot) {
            this.f27535c.execute(new Runnable() { // from class: com.liulishuo.filedownloader.message.e.a.1
                @Override // java.lang.Runnable
                public void run() {
                    MessageSnapshotThreadPool.this.f27532b.mo13468a(messageSnapshot);
                    C4841a.this.f27534b.remove(Integer.valueOf(messageSnapshot.mo13623c()));
                }
            });
        }
    }
}
